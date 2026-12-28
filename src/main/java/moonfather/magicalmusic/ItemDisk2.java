package moonfather.magicalmusic;

import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldInfo;

public class ItemDisk2 extends ItemDiskBase
{
	protected ItemDisk2(String internalName, SoundEvent soundIn, int duration, int cooldownDuration)
	{
		super(internalName, soundIn, duration, cooldownDuration);
	}
	
	
	/*
	 * Clear weather
	 * todo: should be only done once, because of the +12k part. consider adding support.
	 */
	@Override
	public void DoDiskEffect(World world, BlockPos jukeboxPos)
	{
		WorldInfo worldInfo = world.getWorldInfo();
		PDA.println("worldInfo.getCleanWeatherTime()==" + worldInfo.getCleanWeatherTime() + "   part2==" + (worldInfo.getCleanWeatherTime() == 0 && (worldInfo.isRaining() || worldInfo.isThundering())));
		if ((worldInfo.getCleanWeatherTime() > 10*20)
				|| (worldInfo.getCleanWeatherTime() == 0 && (worldInfo.isRaining() || worldInfo.isThundering())))   // 0 > 10*20
		{
			world.getWorldInfo().setThundering(false);
			world.getWorldInfo().setRaining(false);
			worldInfo.setCleanWeatherTime((this.random.nextInt(7) + 4) * 20);	
			PDA.println("worldInfo.setCleanWeatherTime(" + ((this.random.nextInt(7) + 4) * 20) + ")");
		}
		
		PDA.println("worldInfo.isThundering()==" + worldInfo.isThundering() + "   worldInfo.getThunderTime()==" + worldInfo.getThunderTime());
		if (!worldInfo.isThundering() && worldInfo.getThunderTime() < 12000) // !true && 828<12k
		{
			PDA.println("worldInfo.setThunderTime(" + (worldInfo.getThunderTime() + 12000) + ")");
			worldInfo.setThunderTime(worldInfo.getThunderTime() + 12000);
		}

		PDA.println("worldInfo.isRaining()==" + worldInfo.isRaining() + "   worldInfo.getRainTime()==" + worldInfo.getRainTime());
		if (!worldInfo.isRaining() && worldInfo.getRainTime() < 12000) // !true && 12080 < 12000
		{
			PDA.println("worldInfo.setRainTime(" + (worldInfo.getRainTime() + 12000) + ")");
			worldInfo.setRainTime(worldInfo.getRainTime() + 12000);
		}

		
/*		world.getWorldInfo().setThundering(false);
		world.getWorldInfo().setRaining(false);
		world.getWorldInfo().setCleanWeatherTime(0);
		world.getWorldInfo().setThunderTime(this.random.nextInt(168000) + 24000);
		world.getWorldInfo().setRainTime(this.random.nextInt(168000) + 24000);/**/
		//no need for world.updateWeatherBody(); here as a reference (f3)
	}

	
	
	@Override
	public int GetDiskEffectChanceEachSecond(World world, BlockPos jukeboxPos)
	{
		return 25; // every 4 seconds.
	}
}
