package moonfather.magicalmusic;

import java.util.List;
import java.util.Random;

import javax.annotation.Nullable;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import com.google.common.base.Predicate;

public class ItemDisk3 extends ItemDiskBase
{
	protected ItemDisk3(String internalName, SoundEvent soundIn, int duration, int cooldownDuration)
	{
		super(internalName, soundIn, duration, cooldownDuration);
        this.predicate = new Predicate<EntityLivingBase>()
        {
            public boolean apply(@Nullable EntityLivingBase e)
            {
            	// maybe just player, horse and llama? 
            	return (e instanceof EntityPlayer) || (e instanceof EntityAnimal);
            }
        };
	}



	private Predicate<EntityLivingBase> predicate;
	private int[] heartsToGive = {2,4,4,4,6,6,6,6,6,8,8,10};	
	private Random random = new Random();
	
	
	
	/*
	 * temporary yellow heart buff
	 */
	@Override
	public void DoDiskEffect(World world, BlockPos jukeboxPos)
	{
		List<EntityLivingBase> list = world.getEntitiesWithinAABB(EntityLivingBase.class, new AxisAlignedBB(jukeboxPos).grow(8), this.predicate);
		for (EntityLivingBase entity : list)
		{
			PotionEffect effect = entity.getActivePotionEffect(MobEffects.ABSORPTION); 
			if (effect == null)
			{
				int level = heartsToGive[random.nextInt(heartsToGive.length)]; 
				entity.addPotionEffect(new PotionEffect(MobEffects.ABSORPTION, 12040, level / 2 - 1, true, false));//MobEffects.HEALTH_BOOST are red
			}
		}
	}

	
	
	@Override
	public int GetDiskEffectChanceEachSecond(World world, BlockPos jukeboxPos)
	{
		return 12; // every 8 seconds.
	}
}
