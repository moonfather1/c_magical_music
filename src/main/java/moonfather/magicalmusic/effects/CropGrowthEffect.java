package moonfather.magicalmusic.effects;

import moonfather.magicalmusic.api.DiscContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

/** Every 5 seconds, bonemeals one random crop that isn't fully grown. */
public class CropGrowthEffect
{
    private static final int INTERVAL_SECONDS = 5;
    private static final int RANGE = 12;

    public static void tick(DiscContext context)
    {
        if (context.secondsPlayed() % INTERVAL_SECONDS != 0)
        {
            return;
        }
        ServerLevel level = context.level();
        List<BlockPos> crops = new ArrayList<>();
        for (BlockPos pos : BlockPos.betweenClosed(context.pos().offset(-RANGE, -RANGE, -RANGE), context.pos().offset(RANGE, RANGE, RANGE)))
        {
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() instanceof CropBlock crop && crop.isValidBonemealTarget(level, pos, state))
            {
                crops.add(pos.immutable());
            }
        }
        if (crops.isEmpty())
        {
            return;
        }
        BlockPos selected = crops.get(level.random.nextInt(crops.size()));
        BlockState state = level.getBlockState(selected);
        ((CropBlock) state.getBlock()).performBonemeal(level, level.random, selected, state);
        level.levelEvent(LevelEvent.PARTICLES_AND_SOUND_PLANT_GROWTH, selected, 15);
    }
}
