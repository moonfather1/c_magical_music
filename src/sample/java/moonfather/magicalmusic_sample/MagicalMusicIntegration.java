package moonfather.magicalmusic_sample;

import moonfather.magicalmusic.api.DiscContext;
import moonfather.magicalmusic.api.MagicalMusicApi;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/**
 * The only class that uses Magical Music. Java loads it on first use, and that only happens after we checked that the mod is there.
 */
class MagicalMusicIntegration
{
    private static final int COOLDOWN_SECONDS = 10 * 60;

    static void register()
    {
        // text for the tooltip has the translation key jukebox_song.magicalmusic_sample.sample.effect
        MagicalMusicApi.register(SampleAddonMod.SONG, COOLDOWN_SECONDS, MagicalMusicIntegration::giveSpeed);
    }

    /** Called once per second while the disc plays. */
    private static void giveSpeed(DiscContext context)
    {
        AABB area = new AABB(context.pos()).inflate(10);
        for (Player player : context.level().getEntitiesOfClass(Player.class, area))
        {
            // short, so that it ends soon after the music does
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3 * 20));
        }
    }
}
