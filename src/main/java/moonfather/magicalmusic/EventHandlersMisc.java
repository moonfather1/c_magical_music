package moonfather.magicalmusic;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class EventHandlersMisc
{
	@SubscribeEvent
	public static void OnEntityJoinWorldEvent(EntityJoinWorldEvent event)
	{
		if (!event.getWorld().isRemote && event.getEntity() instanceof EntityItem)
		{
			ItemStack stack = ((EntityItem)event.getEntity()).getItem();
			if (stack != null && !stack.isEmpty() && stack.getItem() instanceof ItemDiskBase)
			{
				PDA.println("*******************************************");
				PDA.println("**  dropped a disk                       **");
				PDA.println("*******************************************");
				if (RecordManager.Instance(event.getWorld()).CheckRecordTakenOut())
				{
					((ItemDiskBase)stack.getItem()).OnDiskRemoved(event.getWorld(), stack, null);
				}
			}
		}
	}
}
