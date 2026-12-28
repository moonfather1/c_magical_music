package moonfather.magicalmusic.proxies;

import moonfather.magicalmusic.ModMusicalRelics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientOnlyProxy implements IProxy
{
	private final int DEFAULT_ITEM_SUBTYPE = 0;
	
	public void registerModel(Item item, String path)
	{
	  	//required in order for the renderer to know how to render your item.
		this.registerModel(item, DEFAULT_ITEM_SUBTYPE, path);
	}

	public void registerModel(Item item, int metadata, String path)
	{
	  	//required in order for the renderer to know how to render your item.
		ModelLoader.setCustomModelResourceLocation(item, metadata, new ModelResourceLocation(ModMusicalRelics.MODID + ":" + path, "inventory"));
	}
	
	public boolean playerIsInCreativeMode(EntityPlayer player)
	{
		if (player instanceof EntityPlayerMP)
		{
			EntityPlayerMP entityPlayerMP = (EntityPlayerMP)player;
			return entityPlayerMP.interactionManager.isCreative();
		}
		else if (player instanceof EntityPlayerSP)
		{
			return Minecraft.getMinecraft().playerController.isInCreativeMode();
		}
		return false;
	}

	public boolean isDedicatedServer()
	{
		return false;
	}
	
	public String getTranslatedText(String key, Object... parameters) 
	{
		return I18n.format(key, parameters);
	}
}
