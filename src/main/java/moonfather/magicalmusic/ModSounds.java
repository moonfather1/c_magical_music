package moonfather.magicalmusic;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Referenced by name from data/magicalmusic/jukebox_song and assets/magicalmusic/sounds.json. */
public class ModSounds
{
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MagicalMusicMod.MOD_ID);

    static
    {
        register("music_disc.raindrop");
        register("music_disc.valse_triste");
        register("music_disc.durand_valse_1");
        register("music_disc.ballade3");
    }

    private static void register(String name)
    {
        SOUNDS.register(name, SoundEvent::createVariableRangeEvent);
    }
}
