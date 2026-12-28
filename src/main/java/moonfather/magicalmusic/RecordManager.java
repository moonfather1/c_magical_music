package moonfather.magicalmusic;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

import net.minecraft.block.BlockJukebox.TileEntityJukebox;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class RecordManager
{
	private World world;
	private MagicalWorldSavedData saveData;
	private static HashMap<World, RecordManager> managers = new HashMap<World, RecordManager>();
	
	public static RecordManager Instance(World world)
	{
		if (!managers.containsKey(world))
		{
			RecordManager manager = new RecordManager(world);
			managers.put(world, manager);
			manager.saveData = (MagicalWorldSavedData) world.getPerWorldStorage().getOrLoadData(MagicalWorldSavedData.class, MagicalWorldSavedData.DATA_NAME);
			if (manager.saveData != null)
			{
				manager.saveData.SetDimension(world.provider.getDimension());
			}
			else
			{
				manager.saveData = new MagicalWorldSavedData();
				manager.saveData.SetDimension(world.provider.getDimension());
				world.getPerWorldStorage().setData(MagicalWorldSavedData.DATA_NAME, manager.saveData);
			}
			return manager;
		}
		
		return managers.get(world);
	}
	
	
	
	public static RecordManager Instance(int dimensionId)
	{
		for (World world : managers.keySet())
		{
			if (world.provider.getDimension() == dimensionId)
			{
				return managers.get(world);
			}
		}
		
		PDA.println("Error (magicalmusic mod):  dimension " + dimensionId + "not found on load.");
		return null;
	}
	
	
	
	private RecordManager(World world)
	{
		this.world = world;
	}
	
	
	
	LinkedList<RecordInfo> recordsActive = new LinkedList<RecordInfo>();
	LinkedList<RecordInfo> recordsFinished = new LinkedList<RecordInfo>();
	private int numberOfListingRequests = 0;
			
	
	//////////////////////////////////////////////////////////
	
	
	public void RecordInserted(BlockPos pos, ItemDiskBase item, long time)
	{
		RecordInfo record = new RecordInfo();
		record.recordClass = item;
		record.jukeboxPos = pos;
		record.playbackStart = time;
		this.recordsActive.add(record);
		this.saveData.markDirty();
	}
	
	
	
	public void JukeboxBroken(BlockPos pos)//......................................................................................
	{
		// ? ma ne treba mi
		//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!WorldSavedData.markDirty()
	}

	public boolean CheckRecordTakenOut()
	{
		boolean expectDiskOutside = false;
		LinkedList<RecordInfo> recordsToDelete = new LinkedList<RecordInfo>();

		for (RecordInfo item : this.recordsActive)
		{
			boolean hasDisk = true;
			hasDisk = this.world.getBlockState(item.jukeboxPos).getBlock() == Blocks.JUKEBOX;
			if (hasDisk)
			{
				TileEntity te = this.world.getTileEntity(item.jukeboxPos);
				hasDisk = te != null && te instanceof TileEntityJukebox && ((TileEntityJukebox)te).getRecord() != null && !((TileEntityJukebox)te).getRecord().isEmpty();
			}
			if (!hasDisk)
			{
				expectDiskOutside = true;
				recordsToDelete.add(item);
			}
		}
		if (recordsToDelete.size() > 0)
		{
			for (RecordInfo recordInfo : recordsToDelete)
			{
				this.recordsActive.remove(recordInfo);
				PDA.println(" ");
				PDA.println("*******************************************");
				PDA.println("**  found active at " + recordInfo.jukeboxPos.getX() + "," + recordInfo.jukeboxPos.getZ() + "   **");
				PDA.println("*******************************************");
			}
			this.saveData.markDirty();
		}
		recordsToDelete.clear();
		
		for (RecordInfo item : this.recordsFinished)
		{
			boolean hasDisk = true;
			hasDisk = this.world.getBlockState(item.jukeboxPos).getBlock() == Blocks.JUKEBOX;
			if (hasDisk)
			{
				TileEntity te = this.world.getTileEntity(item.jukeboxPos);
				hasDisk = te != null && te instanceof TileEntityJukebox && ((TileEntityJukebox)te).getRecord() != null && !((TileEntityJukebox)te).getRecord().isEmpty();
			}
			if (!hasDisk)
			{
				expectDiskOutside = true;
				recordsToDelete.add(item);
			}
		}
		if (recordsToDelete.size() > 0)
		{
			for (RecordInfo recordInfo : recordsToDelete)
			{
				this.recordsFinished.remove(recordInfo);
				PDA.println(" ");
				PDA.println("*******************************************");
				PDA.println("**  found finished at " + recordInfo.jukeboxPos.getX() + "," + recordInfo.jukeboxPos.getZ() + "   **");
				PDA.println("*******************************************");
			}
			this.saveData.markDirty();
		}
		recordsToDelete.clear();

		return expectDiskOutside;
	}
	
	public List<RecordInfo> GetActiveSongs()
	{
		numberOfListingRequests++;
		if (numberOfListingRequests % 5 == 0)
		{
			numberOfListingRequests = 0;
			boolean anyFinished = false;
			for (RecordInfo record : recordsActive)
			{
				if (record.playbackStart + record.recordClass.GetDuration() * 20 < this.world.getTotalWorldTime())
				{
					anyFinished = true;
					recordsFinished.add(record);
					this.saveData.markDirty();
				}					
			}
			
			if (anyFinished)
			{
				for (RecordInfo record : recordsFinished)
				{
					recordsActive.remove(record);
				}
				this.saveData.markDirty();
			}
		}
		
		return recordsActive;
	}


	//-------------------------
	
	
	public static class RecordInfo
	{
		ItemDiskBase recordClass;
		BlockPos jukeboxPos;
		long playbackStart;
		//TileEntity tileEntity; carryon support
		
		public static RecordInfo FromTag(NBTTagCompound nbt)
		{
			RecordInfo result = new RecordInfo();
			String domain = nbt.getString("domain");
			String path = nbt.getString("path");
			result.recordClass = (ItemDiskBase) ForgeRegistries.ITEMS.getValue(new ResourceLocation(domain, path));
			result.jukeboxPos = BlockPos.fromLong(nbt.getLong("jukeboxPos"));
			result.playbackStart = nbt.getLong("playbackStart");
			return result;
		}
		
		public NBTTagCompound ToTag()
		{
			NBTTagCompound result = new NBTTagCompound();
			result.setString("domain", this.recordClass.getRegistryName().getResourceDomain());
			result.setString("path", this.recordClass.getRegistryName().getResourcePath());
			result.setLong("jukeboxPos", this.jukeboxPos.toLong());
			result.setLong("playbackStart", this.playbackStart);
			return result;
		}
	}
	
	//-----------------------

}
