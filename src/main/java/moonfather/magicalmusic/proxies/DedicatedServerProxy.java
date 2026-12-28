package moonfather.magicalmusic.proxies;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;

public class DedicatedServerProxy implements IProxy 
{
	public void registerModel(Item item, String path)
	{
	}

	public void registerModel(Item item, int metadata, String path)
	{
	}

	public boolean playerIsInCreativeMode(EntityPlayer player)
	{
		if (player instanceof EntityPlayerMP)
		{
			EntityPlayerMP entityPlayerMP = (EntityPlayerMP) player;
			return entityPlayerMP.interactionManager.isCreative();
		}
		return false;
	}

	public boolean isDedicatedServer() 
	{
		return true;
	}

	public String getTranslatedText(String key, Object... parameters) 
	{
		return "TRANSLATE(" + key + ")";
	}

}
