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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Vanilla jukebox sends JUKEBOX_PLAY game event once per second while playing. That is the only clock we need.
 */
@EventBusSubscriber(modid = MagicalMusicMod.MOD_ID)
public class JukeboxEvents
{
    // vanilla "now playing" text stays for 3 seconds in the same place where our message goes
    private static final int COOLDOWN_MESSAGE_SECOND = 3;

    // who inserted the disc by hand. only kept until it is time for the message
    private static final Map<GlobalPos, UUID> INSERTED_BY = new HashMap<>();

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
        INSERTED_BY.clear();
    }

    /** Fires for any insertion or removal, and then once more, with the player, if the disc was inserted by hand. */
    private static void onDiscChanged(ServerLevel level, BlockPos pos, VanillaGameEvent event)
    {
        GlobalPos key = GlobalPos.of(level.dimension(), pos);
        if (event.getCause() instanceof Player player)
        {
            INSERTED_BY.put(key, player.getUUID());
        }
        else
        {
            INSERTED_BY.remove(key);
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

        int secondsPlayed = (int) (ticks / 20);
        if (secondsPlayed == 0)
        {
            DiscState.beginPlayback(disc, entry.cooldownSeconds(), level.getGameTime());
        }
        jukebox.setChanged(); // vanilla doesn't save the progress of the song otherwise

        boolean active = DiscState.isActive(disc);
        if (secondsPlayed == COOLDOWN_MESSAGE_SECOND)
        {
            UUID playerId = INSERTED_BY.remove(GlobalPos.of(level.dimension(), pos));
            Player player = playerId == null ? null : level.getPlayerByUUID(playerId);
            if (player != null && !active)
            {
                player.displayClientMessage(Component.translatable("magicalmusic.message.cooldown"), true);
            }
        }
        if (active)
        {
            entry.effect().tick(new DiscContext(level, pos, disc, secondsPlayed, Mth.ceil(song.lengthInSeconds())));
        }
    }
}
