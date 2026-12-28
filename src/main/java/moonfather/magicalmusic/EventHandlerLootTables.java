package moonfather.magicalmusic;

import moonfather.magicalmusic.options.Options112;
import net.minecraft.world.storage.loot.*;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class EventHandlerLootTables
{
	@SubscribeEvent
	public static void OnLootTableLoad(LootTableLoadEvent event)
	{
		String tableWeNeed = LootTableList.CHESTS_DESERT_PYRAMID.getResourcePath();
		if (Options112.DiscRaindropWeightInDesertTemple > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc1, Options112.DiscRaindropWeightInDesertTemple, -1, new LootFunction[0], new LootCondition[0], "disc_raindrop");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		tableWeNeed = LootTableList.CHESTS_JUNGLE_TEMPLE.getResourcePath();
		if (Options112.DiscValseTristeWeightInJungleTemple > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc2, Options112.DiscValseTristeWeightInJungleTemple, -1, new LootFunction[0], new LootCondition[0], "disc_valse_triste");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		tableWeNeed = LootTableList.CHESTS_SIMPLE_DUNGEON.getResourcePath();
		if (Options112.DiscValse1WeightInDungeon > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc3, Options112.DiscValse1WeightInDungeon, -1, new LootFunction[0], new LootCondition[0], "disc_durand_valse_1");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		tableWeNeed = LootTableList.CHESTS_STRONGHOLD_CORRIDOR.getResourcePath();
		if (Options112.DiscBallade3WeightInStronghold > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc4, Options112.DiscBallade3WeightInStronghold, -1, new LootFunction[0], new LootCondition[0], "disc_ballade3");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		////////////////////////////////////////////////////////////////////
		
		tableWeNeed = LootTableList.CHESTS_END_CITY_TREASURE.getResourcePath();

		if (Options112.DiscRaindropWeightInEndCity > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc1, Options112.DiscRaindropWeightInEndCity, -1, new LootFunction[0], new LootCondition[0], "disc_raindrop.2");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		if (Options112.DiscValseTristeWeightInEndCity > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc2, Options112.DiscValseTristeWeightInEndCity, -1, new LootFunction[0], new LootCondition[0], "disc_valse_triste.2");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		if (Options112.DiscValse1WeightInEndCity > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc3, Options112.DiscValse1WeightInEndCity, -1, new LootFunction[0], new LootCondition[0], "disc_durand_valse_1.2");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}

		if (Options112.DiscBallade3WeightInEndCity > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc4, Options112.DiscBallade3WeightInEndCity, -1, new LootFunction[0], new LootCondition[0], "disc_ballade3.2");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}

		////////////////////////////////////////////////////////////////////
		
		tableWeNeed = LootTableList.CHESTS_WOODLAND_MANSION.getResourcePath();

		if (Options112.DiscRaindropWeightInWoodlandMansion > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc1, Options112.DiscRaindropWeightInWoodlandMansion, -1, new LootFunction[0], new LootCondition[0], "disc_raindrop.3");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null && !pool.isFrozen())
			{
				pool.addEntry(entry);
				pool.removeEntry("minecraft:record_13");
				pool.removeEntry("minecraft:record_cat");
			}
		}
		
		if (Options112.DiscValseTristeWeightInWoodlandMansion > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc2, Options112.DiscValseTristeWeightInWoodlandMansion, -1, new LootFunction[0], new LootCondition[0], "disc_valse_triste.3");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
		
		if (Options112.DiscValse1WeightInWoodlandMansion > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc3, Options112.DiscValse1WeightInWoodlandMansion, -1, new LootFunction[0], new LootCondition[0], "disc_durand_valse_1.3");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}

		if (Options112.DiscBallade3WeightInWoodlandMansion > 0 && event.getName().getResourcePath().equals(tableWeNeed))
		{
			LootEntry entry = new LootEntryItem(ModMusicalRelics.ItemDisc4, Options112.DiscBallade3WeightInWoodlandMansion, -1, new LootFunction[0], new LootCondition[0], "disc_ballade3.3");
			LootPool pool = event.getTable().getPool("main");
			if (pool != null)
			{
				pool.addEntry(entry);
			}
		}
	}
}
