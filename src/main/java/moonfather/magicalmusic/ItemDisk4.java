package moonfather.magicalmusic;

import java.util.List;

import javax.annotation.Nullable;

import moonfather.magicalmusic.options.Options112;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

import com.google.common.base.Predicate;

public class ItemDisk4 extends ItemDiskBase
{
	protected ItemDisk4(String internalName, SoundEvent soundIn, int duration, int cooldownDuration)
	{
		super(internalName, soundIn, duration, cooldownDuration);
        this.predicate = new Predicate<EntityLivingBase>()
        {
            public boolean apply(@Nullable EntityLivingBase e)
            {
            	return e instanceof EntityLivingBase && ((EntityLivingBase)e).getCreatureAttribute() == EnumCreatureAttribute.UNDEAD && ((EntityLivingBase)e).attackable();
            }
        };
	}



	@Override
	public EnumRarity getRarity(ItemStack stack)
	{
		return EnumRarity.RARE;
	}
	
	
	
	private Predicate<EntityLivingBase> predicate;
	
	
	
	/*
	 * hit undead
	 */
	@Override
	public void DoDiskEffect(World world, BlockPos jukeboxPos)
	{
		float damage;
		List<EntityLivingBase> list = world.getEntitiesWithinAABB(EntityLivingBase.class, new AxisAlignedBB(jukeboxPos).grow(32), this.predicate);
		for (EntityLivingBase entity : list)
		{
			if (entity.getMaxHealth() <= 40)
			{
				damage = 44; // not a boss
			}
			else if (Options112.DiscBallade3LeaveUndeadBossAt1HP && entity.getHealth() <= 20)
			{
				damage = Math.max(entity.getHealth() - 1, 0); // boss, don't kill
			}
			else
			{
				damage = 20; // boss
			}
			
			for (int i=1; i<=10; i++)
			{
				((WorldServer)world).spawnParticle(EnumParticleTypes.END_ROD, false, 
						entity.getPosition().getX() + random.nextDouble() * 3 - 1.5, 
						entity.getPosition().getY() + random.nextDouble() * 3 - 1.0, 
						entity.getPosition().getZ() + random.nextDouble() * 3 - 1.5, 
						2,
						random.nextDouble() - 0.5, 
						0.5, 
						random.nextDouble() - 0.5,
						0.1);
			}
			entity.attackEntityFrom(DamageSource.MAGIC, damage);
		}
	}

	
	
	@Override
	public int GetDiskEffectChanceEachSecond(World world, BlockPos jukeboxPos)
	{
		switch (world.getDifficulty())
		{
			case EASY : return 50; // every 2 seconds.
			case NORMAL : return 33; // every 3 seconds.
			default : return 25; // every 4 seconds.
		}
	}
}
