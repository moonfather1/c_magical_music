package moonfather.magicalmusic.effects;

import moonfather.magicalmusic.api.DiscContext;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/** Gives short Resistance II to players and animals near the jukebox, and keeps renewing it. */
public class ResistanceEffect
{
    private static final int RANGE = 8;
    private static final int DURATION_TICKS = 5 * 20;
    private static final int LEVEL_TWO = 1;

    public static void tick(DiscContext context)
    {
        AABB area = new AABB(context.pos()).inflate(RANGE);
        for (LivingEntity entity : context.level().getEntitiesOfClass(LivingEntity.class, area, e -> e instanceof Player || e instanceof Animal))
        {
            // ambient, no particles, with icon
            entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, DURATION_TICKS, LEVEL_TWO, true, false, true));
        }
    }
}
