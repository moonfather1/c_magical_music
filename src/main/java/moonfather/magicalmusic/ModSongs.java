package moonfather.magicalmusic;

import moonfather.magicalmusic.api.MagicalMusicApi;
import moonfather.magicalmusic.effects.CropGrowthEffect;
import moonfather.magicalmusic.effects.ResistanceEffect;
import moonfather.magicalmusic.effects.SmiteUndeadEffect;
import moonfather.magicalmusic.effects.WeatherEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.JukeboxSong;

/** Songs themselves are in data/magicalmusic/jukebox_song. */
public class ModSongs
{
    public static final ResourceKey<JukeboxSong> RAINDROP = key("raindrop");
    public static final ResourceKey<JukeboxSong> VALSE_TRISTE = key("valse_triste");
    public static final ResourceKey<JukeboxSong> DURAND_VALSE_1 = key("durand_valse_1");
    public static final ResourceKey<JukeboxSong> BALLADE3 = key("ballade3");

    private static final int MINUTE = 60;

    static void registerEffects()
    {
        MagicalMusicApi.register(RAINDROP, 30 * MINUTE, CropGrowthEffect::tick);
        MagicalMusicApi.register(VALSE_TRISTE, 42 * MINUTE, WeatherEffect::tick);
        MagicalMusicApi.register(DURAND_VALSE_1, 19 * MINUTE, ResistanceEffect::tick);
        MagicalMusicApi.register(BALLADE3, 50 * MINUTE, SmiteUndeadEffect::tick);
    }

    private static ResourceKey<JukeboxSong> key(String name)
    {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(MagicalMusicMod.MOD_ID, name));
    }
}
