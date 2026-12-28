package moonfather.magicalmusic;

import java.util.List;
import java.util.Random;

import org.lwjgl.input.Keyboard;

import net.minecraft.block.BlockJukebox;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public abstract class ItemDiskBase extends ItemRecord
{
	protected Random random;
	private String internalName;
	private int duration;
	private int cooldownDuration;
	
	public ItemDiskBase(String internalName, SoundEvent soundIn, int duration, int cooldownDuration)
	{
		super(internalName, soundIn);
		this.random = new Random();
		this.internalName = internalName;
		this.duration = duration;
		this.cooldownDuration = cooldownDuration;
	}

	// todo: rename things.
	// todo: consider actions/delegates?
	
	// todo: recheck jukebox broken (?)
	// todo: ogg4 broken
	// todo: what about carryon?
	// todo: options: disk1rollchance, disk1blacklist
	
	// todo: carryon support - keep tileentity in structure, ask it for blockpos
	// todo: keep chunnks lpaded. load when needed.
	public abstract void DoDiskEffect(World world, BlockPos jukeboxPos);
	public abstract int GetDiskEffectChanceEachSecond(World world, BlockPos jukeboxPos);
	

	
	public void OnDiskRemoved(World world, ItemStack record, BlockPos jukeboxPos)
	{
		boolean shouldResetTimer = jukeboxPos != null;
		NBTTagCompound tag = record.getTagCompound();
		if (tag == null)
		{
			tag = new NBTTagCompound();
			record.setTagCompound(tag);
		}
		if (!tag.hasKey("CooldownStart") || shouldResetTimer)
		{
			tag.setLong("CooldownStart", world.getTotalWorldTime()); // maybe for debug
		}
	}


	
	@Override
    public EnumActionResult onItemUse(EntityPlayer player, World worldIn, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
		if (!(worldIn.getBlockState(pos).getBlock() instanceof BlockJukebox))
		{
			return super.onItemUse(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
		}

		PDA.println("ItemDiskBase.onItemUse() //" + (worldIn.isRemote ? "client" : "server"));
		ItemStack stack = player.getHeldItem(hand);
		long time = worldIn.getTotalWorldTime();
		if (stack != null && !stack.isEmpty())
		{
			NBTTagCompound tag = stack.getTagCompound();
			if (tag != null && tag.hasKey("PlaybackStart"))
			{
				long timeSincePlayed = (time - tag.getLong("PlaybackStart")) / 20;
				if (timeSincePlayed < this.GetCooldownDuration())
				{
					long timeToWait = this.GetCooldownDuration() - timeSincePlayed;
					if (timeToWait > 300)
					{
						timeToWait = timeToWait / 10 * 10;
					}
					if (timeToWait <= 1200)
					{
						player.sendStatusMessage(new TextComponentTranslation("musicalrelics.cooldown", new Object[] {timeToWait}), true);
					}
					else
					{
						player.sendStatusMessage(new TextComponentTranslation("musicalrelics.cooldown_days", new Object[] {timeToWait / 1200}), true);
					}
					PDA.println("---- cooldown message " + timeToWait);//!!!!!!!!!!!samo!!skloni!!!!!!!!!!!!!!!!!!!
					return EnumActionResult.FAIL;
				}
			}
			else 
			{
				///PDA.println("---ItemDiskBase.onItemUse() - no tag (" + (tag==null?"null)":"nokey)"));//!!!!!!!!!!!samo!!skloni!!!!!!!!!!!!!!!!!!!
				if (tag == null)
				{
					tag = new NBTTagCompound();
					stack.setTagCompound(tag);
				}
			}
			tag.setLong("PlaybackStart", time);
		}

		EnumActionResult result = super.onItemUse(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
		if (result == EnumActionResult.SUCCESS && !worldIn.isRemote)
		{
			RecordManager.Instance(worldIn).RecordInserted(pos, this, time);
			PDA.println("*******************************************");
			PDA.println("**  inserted a disk manually             **");
			PDA.println("*******************************************");
			// onItemUseFinish doesn't fire
		}
		return result;
    }

	
	
	@Override
	public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn)
	{
		super.addInformation(stack, worldIn, tooltip, flagIn);
		if (worldIn != null)
		{
			NBTTagCompound tag = stack.getTagCompound();
			if (tag != null && tag.hasKey("PlaybackStart"))
			{
				long timeSincePlayed = (worldIn.getTotalWorldTime() - tag.getLong("PlaybackStart")) / 20;
				if (timeSincePlayed < this.GetCooldownDuration())
				{
					long timeToWait = this.GetCooldownDuration() - timeSincePlayed;
					if (timeToWait > 300)
					{
						timeToWait = timeToWait / 10 * 10;
					}
					if (timeToWait <= 1200)
					{
						tooltip.add(ModMusicalRelics.proxy.getTranslatedText("musicalrelics.cooldown", timeToWait));
					}
					else
					{
						tooltip.add(ModMusicalRelics.proxy.getTranslatedText("musicalrelics.cooldown_days", timeToWait / 1200));
					}
				}
				//else tooltip.add("DEBUG:: time since played:" + timeSincePlayed + "  cooldown:" + this.GetCooldownDuration() + "  duration:" + this.GetDuration());//!!!!!!!!!!!samo!!skloni!!!!!!!!!!!!!!!!!!!
			}
			//else PDA.println("---ItemDiskBase.addInformation() - no tag (" + (tag==null?"null)":"nokey)"));//!!!!!!!!!!!samo!!skloni!!!!!!!!!!!!!!!!!!!
			
			if (flagIn.isAdvanced() || Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_RSHIFT))
			{
				tooltip.add(TextFormatting.GOLD + ModMusicalRelics.proxy.getTranslatedText(this.GetEffectTextKey()));
				tooltip.add(" ");
				tooltip.add(TextFormatting.DARK_GRAY + ModMusicalRelics.proxy.getTranslatedText(this.GetSourceTextKey()) + TextFormatting.RESET);
			}
			else
			{
				tooltip.add(TextFormatting.DARK_GRAY + ModMusicalRelics.proxy.getTranslatedText("shiftformoreinfo") + TextFormatting.RESET);
			}
		}
	}
	
	
	
    public EnumRarity getRarity(ItemStack stack)
    {
        return EnumRarity.UNCOMMON;
    }
	
    
    
	protected String GetEffectTextKey()
	{
		return "item.record." + this.internalName + ".effect";
	}
	
	
	
	protected String GetSourceTextKey()
	{
		return "item.record." + this.internalName + ".source";
	}
	
	
	
	public int GetDuration()
	{
		return this.duration;
	}	
	
	
	
	public int GetCooldownDuration()
	{
		return this.cooldownDuration;
	}
}
