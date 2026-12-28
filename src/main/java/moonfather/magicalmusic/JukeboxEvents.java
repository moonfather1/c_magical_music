package moonfather.magicalmusic;

import moonfather.magicalmusic.api.DiscContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.VanillaGameEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Vanilla jukebox sends JUKEBOX_PLAY game event once per second while playing. That is the only clock we need.
 */
@EventBusSubscriber(modid = MagicalMusicMod.MOD_ID)
public class JukeboxEvents
{
    // vanilla "now playing" text stays for 3 seconds in the same place where our message goes
    private static final int MESSAGE_SECOND = 3;

    // only one disc can have an effect in this range. nobody should have to listen to several songs at once to collect effects
    private static final int EXCLUSIVE_RANGE = 32;

    // discs that were inserted by hand. only kept until it is time for the message
    private static final Map<GlobalPos, Insertion> INSERTIONS = new HashMap<>();

    // jukeboxes that had an effect recently. might not be playing anymore, so check before use
    private static final Set<GlobalPos> ACTIVE_JUKEBOXES = new HashSet<>();

    /** @param message why there is no effect, or null if there is one (or if we don't know yet) */
    private record Insertion(UUID player, @Nullable String message) {}

    @SubscribeEvent
    private static void onGameEvent(VanillaGameEvent event)
    {
        if (!(event.getLevel() instanceof ServerLevel level))
        {
            return;
        }
        if (event.getVanillaEvent().is(GameEvent.JUKEBOX_PLAY.key()))
        {
            onSecondPlayed(level, BlockPos.containing(event.getEventPosition()));
        }
        else if (event.getVanillaEvent().is(GameEvent.BLOCK_CHANGE.key()))
        {
            BlockState state = event.getContext().affectedState();
            if (state != null && state.getBlock() instanceof JukeboxBlock)
            {
                onDiscChanged(level, BlockPos.containing(event.getEventPosition()), event);
            }
        }
    }

    @SubscribeEvent
    private static void onServerStopped(ServerStoppedEvent event)
    {
        INSERTIONS.clear();
        ACTIVE_JUKEBOXES.clear();
    }

    /** Fires for any insertion or removal, and then once more, with the player, if the disc was inserted by hand. */
    private static void onDiscChanged(ServerLevel level, BlockPos pos, VanillaGameEvent event)
    {
        GlobalPos key = GlobalPos.of(level.dimension(), pos);
        if (event.getCause() instanceof Player player)
        {
            INSERTIONS.put(key, new Insertion(player.getUUID(), null));
        }
        else
        {
            INSERTIONS.remove(key);
        }
    }

    private static void onSecondPlayed(ServerLevel level, BlockPos pos)
    {
        if (!(level.getBlockEntity(pos) instanceof JukeboxBlockEntity jukebox))
        {
            return;
        }
        ItemStack disc = jukebox.getTheItem();
        DiscEffectRegistry.Entry entry = DiscEffectRegistry.get(disc);
        JukeboxSong song = jukebox.getSongPlayer().getSong();
        long ticks = jukebox.getSongPlayer().getTicksSinceSongStarted();
        if (entry == null || song == null || ticks >= song.lengthInTicks()) // vanilla waits one more second after the end
        {
            return;
        }

        GlobalPos key = GlobalPos.of(level.dimension(), pos);
        int secondsPlayed = (int) (ticks / 20);
        if (secondsPlayed == 0)
        {
            String reasonForNoEffect = getReasonForNoEffect(level, pos, disc, entry);
            DiscState.beginPlayback(disc, reasonForNoEffect == null, level.getGameTime());
            INSERTIONS.computeIfPresent(key, (k, insertion) -> new Insertion(insertion.player(), reasonForNoEffect));
        }
        jukebox.setChanged(); // vanilla doesn't save the progress of the song otherwise

        if (secondsPlayed == MESSAGE_SECOND)
        {
            sendMessage(level, INSERTIONS.remove(key));
        }
        if (DiscState.isActive(disc))
        {
            ACTIVE_JUKEBOXES.add(key); // every time, because this is empty after the world is reloaded
            entry.effect().tick(new DiscContext(level, pos, disc, secondsPlayed, Mth.ceil(song.lengthInSeconds())));
        }
    }

    /** @return translation key of the message for the player, or null if the disc should have an effect */
    @Nullable
    private static String getReasonForNoEffect(ServerLevel level, BlockPos pos, ItemStack disc, DiscEffectRegistry.Entry entry)
    {
        if (DiscState.getRemainingCooldownSeconds(disc, entry.cooldownSeconds(), level.getGameTime()) > 0)
        {
            return "magicalmusic.message.cooldown";
        }
        if (isAnotherDiscActiveNearby(level, pos))
        {
            return "magicalmusic.message.another_disc_nearby";
        }
        return null;
    }

    private static boolean isAnotherDiscActiveNearby(ServerLevel level, BlockPos pos)
    {
        ACTIVE_JUKEBOXES.removeIf(other -> other.dimension() == level.dimension() && !hasActiveDisc(level, other.pos()));
        return ACTIVE_JUKEBOXES.stream().anyMatch(other -> other.dimension() == level.dimension()
                && !other.pos().equals(pos)
                && other.pos().closerThan(pos, EXCLUSIVE_RANGE));
    }

    private static boolean hasActiveDisc(ServerLevel level, BlockPos pos)
    {
        return level.isLoaded(pos)
                && level.getBlockEntity(pos) instanceof JukeboxBlockEntity jukebox
                && jukebox.getSongPlayer().isPlaying()
                && DiscState.isActive(jukebox.getTheItem());
    }

    private static void sendMessage(ServerLevel level, @Nullable Insertion insertion)
    {
        if (insertion == null || insertion.message() == null)
        {
            return;
        }
        Player player = level.getPlayerByUUID(insertion.player());
        if (player != null)
        {
            player.displayClientMessage(Component.translatable(insertion.message()), true);
        }
    }
}
