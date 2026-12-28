package moonfather.magicalmusic;

import moonfather.magicalmusic.api.DiscEffect;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.minecraft.world.item.JukeboxSong;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class DiscEffectRegistry
{
    public record Entry(ResourceKey<JukeboxSong> song, int cooldownSeconds, DiscEffect effect) {}

    // concurrent because mods are constructed in parallel
    private static final Map<ResourceKey<JukeboxSong>, Entry> ENTRIES = new ConcurrentHashMap<>();

    public static void register(ResourceKey<JukeboxSong> song, int cooldownSeconds, DiscEffect effect)
    {
        Objects.requireNonNull(song, "song");
        Objects.requireNonNull(effect, "effect");
        if (cooldownSeconds < 0)
        {
            throw new IllegalArgumentException("Negative cooldown for " + song.location());
        }
        ENTRIES.put(song, new Entry(song, cooldownSeconds, effect));
    }

    @Nullable
    public static Entry get(ItemStack disc)
    {
        JukeboxPlayable playable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
        return playable == null ? null : ENTRIES.get(playable.song().key());
    }
}
