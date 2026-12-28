package moonfather.magicalmusic.options;

import moonfather.magicalmusic.ModMusicalRelics;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ModMusicalRelics.MODID)
public class EventHandlerForLiveConfigChange
{
	/**
	 * Inject the new values and save to the config file when the config has been changed from the GUI.
	 *
	 * @param event The event
	 */
	@SubscribeEvent
	public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event)
	{
		if (event.getModID().equals(ModMusicalRelics.MODID))
		{
			ConfigManager.sync(ModMusicalRelics.MODID, Config.Type.INSTANCE);
		}
	}
}
