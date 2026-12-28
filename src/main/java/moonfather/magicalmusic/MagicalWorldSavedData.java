package moonfather.magicalmusic;

import moonfather.magicalmusic.RecordManager.RecordInfo;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.storage.WorldSavedData;

public class MagicalWorldSavedData extends WorldSavedData
{
	static final String DATA_NAME = ModMusicalRelics.MODID + "_SaveData";

	private RecordManager recordManager;
	private int dimensionId = -300;
	
	
	// Required constructors
	public MagicalWorldSavedData()
	{
		super(DATA_NAME);
	}
	
	public MagicalWorldSavedData(String s)
	{
		super(s);
	}
	
	
	
	public void SetDimension(int dim)
	{
		if (this.dimensionId != -300 && this.dimensionId != dim)
		{
			PDA.println("*******************************************");
			PDA.println("**  magical music mod: serious bug!!! apparently, " + this.dimensionId +"!=" + dim + "  **");
			PDA.println("*******************************************");
		}
		this.dimensionId = dim;
	}
	

	
	// WorldSavedData methods
	@Override
	public void readFromNBT(NBTTagCompound nbt)
	{
		if (nbt.getString("version") != null && !nbt.getString("version").equals("v1"))
		{
			return;
		}
		this.dimensionId = nbt.getInteger("dimension");
		this.recordManager = RecordManager.Instance(this.dimensionId);
		if (this.recordManager == null)
		{
			PDA.println("!!!!!!! Error (magical music mod): dimension " + this.dimensionId + " doesn't match world.");
			return;
		}
		NBTTagList active = nbt.getTagList("active", 10);
		for (int i = 0; i < active.tagCount(); i++)
		{
			NBTTagCompound current = active.getCompoundTagAt(i);
			RecordInfo recordInfo = RecordInfo.FromTag(current);
			if (recordInfo != null && recordInfo.recordClass != null)
			{
				this.recordManager.recordsActive.add(recordInfo);
			}
		}
		NBTTagList finished = nbt.getTagList("finished", 10);
		for (int i = 0; i < finished.tagCount(); i++)
		{
			NBTTagCompound current = finished.getCompoundTagAt(i);
			RecordInfo recordInfo = RecordInfo.FromTag(current);
			if (recordInfo != null && recordInfo.recordClass != null)
			{
				this.recordManager.recordsFinished.add(RecordInfo.FromTag(current));
			}
		}
		PDA.println(" ");
		PDA.println("*******************************************");
		PDA.println("**  loaded " + this.recordManager.recordsActive.size() + "+" + this.recordManager.recordsFinished.size() + "   **");
		PDA.println("*******************************************");
	}
	@Override
	public NBTTagCompound writeToNBT(NBTTagCompound compound)
	{
		if (this.recordManager == null)
		{
			this.recordManager = RecordManager.Instance(this.dimensionId);
			if (this.recordManager == null)
			{
				PDA.println("!!!!! Error (magical music mod): dimension " + this.dimensionId + " no manager.");
				return compound;
			}
		}
		compound.setString("version", "v1");
		compound.setInteger("dimension", this.dimensionId);
		NBTTagList active = new NBTTagList();
		for (RecordInfo record : this.recordManager.recordsActive)
		{
			active.appendTag(record.ToTag());
		}
		NBTTagList finished = new NBTTagList();
		for (RecordInfo record : this.recordManager.recordsFinished)
		{
			finished.appendTag(record.ToTag());
		}
		compound.setTag("active", active);
		compound.setTag("finished", finished);
		PDA.println(" ");
		PDA.println("*******************************************");
		PDA.println("**  saving " + this.recordManager.recordsActive.size() + "+" + this.recordManager.recordsFinished.size() + "   **");
		PDA.println("*******************************************");
		return compound;
	}
}