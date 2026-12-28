package moonfather.magicalmusic;

import java.util.LinkedList;

import net.minecraft.block.BlockCrops;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.MutableBlockPos;
import net.minecraft.world.World;

public class ItemDisk1 extends ItemDiskBase
{
	private final int numberOfActionsCropMapIsValid = 6;
	private LinkedList<CropMap> cropMaps = new LinkedList<CropMap>(); 
	private ItemStack bonemeal = new ItemStack(Items.DYE, 60, 15);
	private EntityPlayer fakePlayer = null;
	
	protected ItemDisk1(String internalName, SoundEvent soundIn, int duration, int cooldownDuration)
	{
		super(internalName, soundIn, duration, cooldownDuration);
	}
	
	
	
	@Override
	public void DoDiskEffect(World world, BlockPos jukeboxPos)
	{
		//PDA.println("!!++!!  ItemDisk1.DoDiskEffect(), this.cropMaps.Size==" + this.cropMaps.size());
		CropMap map = null;
		for (CropMap map2 : this.cropMaps)
		{
			if (map2.jukeboxLocation.equals(jukeboxPos))
			{
				map = map2;
				break;
			}
		}
		
		if (map != null && map.numberOfActionsMapIsValid == 0)
		{
			map.map.clear();
			this.cropMaps.remove(map);
			map = null;
		}

		if (map == null)
		{
			map = new CropMap();
			map.jukeboxLocation = jukeboxPos;
			map.numberOfActionsMapIsValid = this.numberOfActionsCropMapIsValid;
			this.cropMaps.add(map);
			map.map = new LinkedList<BlockPos>();
			MutableBlockPos pos = new MutableBlockPos();
			for (int tx = -12; tx <= 12; tx++)
			{
				for (int tz = -12; tz <= 12; tz++)
				{
					for (int ty = -12; ty <= 12; ty++)
					{
						pos.setPos(jukeboxPos.getX() + tx, jukeboxPos.getY() + ty, jukeboxPos.getZ() + tz);
						if (world.getBlockState(pos).getBlock() instanceof BlockCrops)
						{
							map.map.add(new BlockPos(pos));
							break;
						}
					}
				}
			}
		}
		
		if (this.fakePlayer == null || this.fakePlayer.world != world)
		{
	        if (world instanceof net.minecraft.world.WorldServer)
	        {
	        	this.fakePlayer = net.minecraftforge.common.util.FakePlayerFactory.getMinecraft((net.minecraft.world.WorldServer)world);
	        }
	        else
	        {
	        	//PDA.println("!!++!!  ItemDisk1.DoDiskEffect(), error1");
	        	return;
	        }
		}
		
		PDA.println("!!++!!  ItemDisk1.DoDiskEffect(), map.numberOfActionsMapIsValid==" + map.numberOfActionsMapIsValid + ", map.map.size()==" + map.map.size());
		if (map.map.size() == 0)
		{
			return;
		}
		map.numberOfActionsMapIsValid--;
		int selectedIndex = this.random.nextInt(map.map.size());
		PDA.println("!!++!!  ItemDisk1.DoDiskEffect(), selectedIndex==" + selectedIndex + ", map.map.size()==" + map.map.size() + ", bonemeal.getCount()==" + bonemeal.getCount());
		BlockPos selected = map.map.get(selectedIndex);
		PDA.println("!!++!!  ItemDisk1.DoDiskEffect(), selectedX==" + selected.getX() + ", selectedXZ==" + selected.getZ() + ", block==" + world.getBlockState(selected).getBlock().getUnlocalizedName());
		if (world.getBlockState(selected).getBlock() instanceof BlockCrops)
		{
			ItemDye.applyBonemeal(this.bonemeal, world, selected, this.fakePlayer, EnumHand.MAIN_HAND);
		}
		if (this.bonemeal.getCount() < 30)
		{
			this.bonemeal.setCount(60);
		}
	}

	@Override
	public int GetDiskEffectChanceEachSecond(World world, BlockPos jukeboxPos)
	{
		return 20; // every 5 seconds.
	}
	

	@Override
	public void OnDiskRemoved(World world, ItemStack record, BlockPos jukeboxPos)
	{
		if (jukeboxPos != null)
		{
			// else just dropped by player
			CropMap toRemove = null;
			for (CropMap map : this.cropMaps)
			{
				if (map.jukeboxLocation.equals(jukeboxPos))
				{
					toRemove = map;
					break;
				}
			}
			if (toRemove != null)
			{
				this.cropMaps.remove(toRemove);
			}
		}
		super.OnDiskRemoved(world, record, jukeboxPos);
	}

	
	/////////////////////////
	
	
	private class CropMap
	{
		private int numberOfActionsMapIsValid;
		private LinkedList<BlockPos> map;
		private BlockPos jukeboxLocation;
	}
}
