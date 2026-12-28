package moonfather.magicalmusic;

import moonfather.magicalmusic.proxies.IProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;

@Mod(modid = ModMusicalRelics.MODID, version = ModMusicalRelics.VERSION, dependencies="after:quark")
public class ModMusicalRelics
{
    public static final String MODID = "magicalmusic";
    public static final String VERSION = "0.83a";
    
    @ObjectHolder("record.raindrop")
    public static final SoundEvent RECORD_RAINDROP = new SoundEvent(new ResourceLocation(MODID, "record.raindrop")).setRegistryName("record.raindrop.sound");

    @ObjectHolder("record.valse_triste")
    public static final SoundEvent RECORD_VALSE_TRISTE = new SoundEvent(new ResourceLocation(MODID, "record.valse_triste")).setRegistryName("record.valse_triste.sound");

    @ObjectHolder("record.durand_valse_1")
    public static final SoundEvent RECORD_VALSE_1 = new SoundEvent(new ResourceLocation(MODID, "record.durand_valse_1")).setRegistryName("record.durand_valse_1.sound");

    @ObjectHolder("record.ballade3")
    public static final SoundEvent RECORD_BALLADE3 = new SoundEvent(new ResourceLocation(MODID, "record.ballade3")).setRegistryName("record.ballade3.sound");

    public static Item ItemDisc1 = new ItemDisk1("raindrop", RECORD_RAINDROP, 316, 20*60+10*60/*1.5 days*/); // spams bonemeal
    public static Item ItemDisc2 = new ItemDisk2("valse_triste", RECORD_VALSE_TRISTE, 157, 2*20*60+2*60/*2.1 days*/); // clears sky
    public static Item ItemDisc3 = new ItemDisk3("durand_valse_1", RECORD_VALSE_1, 253, 19*60/*1 day*/); // gives yellow hearts
    public static Item ItemDisc4 = new ItemDisk4("ballade3", RECORD_BALLADE3, 507, 2*20*60+10*60/*2.5 days*/); // kills undead
    
    @EventHandler
    public void init(FMLInitializationEvent event)
    {
    }
    // todo: particles over jukebox? maybe only on tornado disc
    // consider upward vent disc
    //!!recheck volumes
    //!! sound 4 broken?
    
    //!!!! todo: beets don't grow, carrots and wheat grow just fine next to them
    //!!!! todo: crop booster works (other than beets). maybe make louder?
    //!!!! todo: weather disc works only temporarily. storm returns when disc taken out
    //!!!! info: smiter disc and yellow heart disc work fine. recheck sound.
    @EventHandler
    public void postInit(FMLPostInitializationEvent event)
    {
    	DispenserBehaviour.register();
    }


	
	@SidedProxy(clientSide="moonfather.magicalmusic.proxies.ClientOnlyProxy", serverSide="moonfather.magicalmusic.proxies.DedicatedServerProxy")
	public static IProxy proxy;

	
	////////////////////////
    
    @Mod.EventBusSubscriber
	public static class RegistrationHandler
	{
		@SubscribeEvent
		public static void registerSoundEvents(RegistryEvent.Register<SoundEvent> event)
		{
			event.getRegistry().register(RECORD_RAINDROP);
			event.getRegistry().register(RECORD_VALSE_TRISTE);
			event.getRegistry().register(RECORD_VALSE_1);
			event.getRegistry().register(RECORD_BALLADE3);
		}

		@SubscribeEvent
		public static void registerItems(RegistryEvent.Register<Item> event)
		{
			RegistrationHandler.initializeItem(ModMusicalRelics.ItemDisc1, "record.raindrop", "record", CreativeTabs.MISC, event.getRegistry());
			RegistrationHandler.initializeItem(ModMusicalRelics.ItemDisc2, "record.valse_triste", "record", CreativeTabs.MISC, event.getRegistry());
			RegistrationHandler.initializeItem(ModMusicalRelics.ItemDisc3, "record.durand_valse_1", "record", CreativeTabs.MISC, event.getRegistry());
			RegistrationHandler.initializeItem(ModMusicalRelics.ItemDisc4, "record.ballade3", "record", CreativeTabs.MISC, event.getRegistry());
		}
		
		@SubscribeEvent
		public static void registerModels(ModelRegistryEvent event)
		{
			ModMusicalRelics.proxy.registerModel(ModMusicalRelics.ItemDisc1, 0, "disc1");
			ModMusicalRelics.proxy.registerModel(ModMusicalRelics.ItemDisc2, 0, "disc2");
			ModMusicalRelics.proxy.registerModel(ModMusicalRelics.ItemDisc3, 0, "disc3");
			ModMusicalRelics.proxy.registerModel(ModMusicalRelics.ItemDisc4, 0, "disc4");
		}
		
		//////////////////////////////
		
		private static void initializeItem(Item item, String internalName, String oreDictionaryName, CreativeTabs creativeTab, IForgeRegistry<Item> registry)
		{
			item.setUnlocalizedName(internalName);
			item.setRegistryName(internalName);
			registry.register(item);
			if (oreDictionaryName != null)
			{
				OreDictionary.registerOre(oreDictionaryName, item); //!samo nula
			}
			if (creativeTab != null)
			{
				item.setCreativeTab(creativeTab);
			}
		}	
	}
}
