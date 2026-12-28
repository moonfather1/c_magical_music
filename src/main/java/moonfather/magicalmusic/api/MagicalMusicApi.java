package moonfather.magicalmusic.api;

import moonfather.magicalmusic.DiscEffectRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.JukeboxSong;

/**
 * Entry point for other mods. See the sample addon (src/sample) for a complete example.
 */
public final class MagicalMusicApi
{
    private MagicalMusicApi() {}

    /**
     * Makes something happen while a song plays in a jukebox. Safe to call from a mod constructor.
     * <p>
     * Item tooltip shows the text with translation key {@code jukebox_song.<namespace>.<path>.effect}.
     * If the song already has an effect, the new one replaces it.
     * <p>
     * The disc plays without its effect if it is on cooldown, or if another disc with an effect is already playing within 32 blocks.
     *
     * @param song            the song, not the disc item. every disc with that song will have the effect
     * @param cooldownSeconds after the effect starts, this many seconds must pass before the same disc can have an effect again. 0 for no cooldown
     * @param effect          called once per second, on the server
     */
    public static void register(ResourceKey<JukeboxSong> song, int cooldownSeconds, DiscEffect effect)
    {
        DiscEffectRegistry.register(song, cooldownSeconds, effect);
    }
}
