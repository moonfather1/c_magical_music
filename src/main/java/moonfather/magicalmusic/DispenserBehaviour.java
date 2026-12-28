package moonfather.magicalmusic;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockJukebox.TileEntityJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class DispenserBehaviour extends BehaviorDefaultDispenseItem
{
	static void register()
	{
		DispenserBehaviour ourDispenserBehaviour = new DispenserBehaviour();
		for (Item item : Item.REGISTRY)
		{
			if (item instanceof ItemDiskBase)
			{
				BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY. putObject(item, ourDispenserBehaviour);
			}
		}
	}
	
	
	
	@Override
	protected ItemStack dispenseStack(IBlockSource source, ItemStack stack)
	{
		EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
		BlockPos pos = source.getBlockPos().offset(facing);
		World world = source.getWorld();
		IBlockState state = world.getBlockState(pos);
		if (!(state.getBlock() instanceof BlockJukebox))
		{
			return super.dispenseStack(source, stack);
		}
		
		ItemDiskBase item = ((ItemDiskBase) stack.getItem());
		long time = world.getTotalWorldTime();
		NBTTagCompound tag = stack.getTagCompound();
		if (tag != null && tag.hasKey("PlaybackStart"))
		{
			long timeSincePlayed = (time - tag.getLong("PlaybackStart")) / 20;
			if (timeSincePlayed < item.GetCooldownDuration())
			{
				long timeToWait = item.GetCooldownDuration() - timeSincePlayed;
				if (timeToWait > 300)
				{
					timeToWait = timeToWait / 10 * 10;
				}
				return stack;
			}
		}
		else 
		{
			if (tag == null)
			{
				tag = new NBTTagCompound();
				stack.setTagCompound(tag);
			}
		}
		tag.setLong("PlaybackStart", time);

		TileEntityJukebox juke = (TileEntityJukebox) world.getTileEntity(pos);
		ItemStack currentRecord = juke.getRecord();
		((BlockJukebox) state.getBlock()).insertRecord(world, pos, state, stack);
        world.playEvent(null, 1010, pos, Item.getIdFromItem(stack.getItem()));

        if (!world.isRemote)
		{
			RecordManager.Instance(world).RecordInserted(pos, item, time);
		}
		return currentRecord;		
	}
}
