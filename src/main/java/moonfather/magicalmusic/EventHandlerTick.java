package moonfather.magicalmusic;

import java.util.List;
import java.util.Random;

import moonfather.magicalmusic.RecordManager.RecordInfo;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import net.minecraftforge.fml.common.gameevent.TickEvent.WorldTickEvent;

@Mod.EventBusSubscriber
public class EventHandlerTick
{
	private static Random random = new Random();
	
	
	@SubscribeEvent
	public static void OnWorldTickEvent(WorldTickEvent event)
	{
		if (event.world.isRemote || event.phase == Phase.START)
		{
			return;
		}
		
		if (event.world.getWorldTime() % 20 != 0)
		{
			return; // 1s
		}
		
		
		int chance;
		List<RecordInfo> activeSongs = RecordManager.Instance(event.world).GetActiveSongs();
		for (RecordInfo record : activeSongs)
		{
			chance = record.recordClass.GetDiskEffectChanceEachSecond(event.world, record.jukeboxPos); 
			if (chance <= 0) continue;
			if (chance < 100)
			{
				if (!(random.nextInt(100) < chance))
				{
					continue;
				}
			}
			
			PDA.println("* * * *   running disc effect " + record.recordClass.GetEffectTextKey() + " at " + record.jukeboxPos.getX() + ',' + record.jukeboxPos.getY());
			record.recordClass.DoDiskEffect(event.world, record.jukeboxPos);
		}		
	}
}
