package moonfather.magicalmusic.effects;

import moonfather.magicalmusic.Config;
import moonfather.magicalmusic.api.DiscContext;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

/** Hits all undead in a large area. Regular ones die, bosses get hurt. */
public class SmiteUndeadEffect
{
    private static final int RANGE = 32;
    private static final float MAX_HEALTH_OF_NON_BOSS = 40;
    private static final float DAMAGE_TO_NON_BOSS = 44;
    private static final float DAMAGE_TO_BOSS = 20;

    public static void tick(DiscContext context)
    {
        ServerLevel level = context.level();
        int interval = switch (level.getDifficulty())
        {
            case EASY -> 2;
            case NORMAL -> 3;
            default -> 4;
        };
        if (context.secondsPlayed() % interval != 0)
        {
            return;
        }
        AABB area = new AABB(context.pos()).inflate(RANGE);
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, area, e -> e.getType().is(EntityTypeTags.UNDEAD) && e.isAlive() && e.attackable()))
        {
            float damage = getDamage(entity);
            if (damage > 0)
            {
                spawnParticles(level, entity);
                entity.hurt(level.damageSources().magic(), damage);
            }
        }
    }

    private static float getDamage(LivingEntity entity)
    {
        if (entity.getMaxHealth() <= MAX_HEALTH_OF_NON_BOSS)
        {
            return DAMAGE_TO_NON_BOSS;
        }
        if (Config.LEAVE_UNDEAD_BOSSES_AT_1_HP.get())
        {
            return Math.min(DAMAGE_TO_BOSS, entity.getHealth() - 1);
        }
        return DAMAGE_TO_BOSS;
    }

    private static void spawnParticles(ServerLevel level, LivingEntity entity)
    {
        RandomSource random = level.random;
        for (int i = 0; i < 10; i++)
        {
            level.sendParticles(ParticleTypes.END_ROD,
                    entity.getX() + random.nextDouble() * 3 - 1.5,
                    entity.getY() + random.nextDouble() * 3 - 1.0,
                    entity.getZ() + random.nextDouble() * 3 - 1.5,
                    2,
                    random.nextDouble() - 0.5, 0.5, random.nextDouble() - 0.5,
                    0.1);
        }
    }
}
