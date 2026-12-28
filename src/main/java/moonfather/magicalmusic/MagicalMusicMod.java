package moonfather.magicalmusic;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(MagicalMusicMod.MOD_ID)
public class MagicalMusicMod
{
    public static final String MOD_ID = "magicalmusic";

    public MagicalMusicMod(IEventBus modBus, ModContainer container)
    {
        ModSounds.SOUNDS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModLootModifiers.LOOT_MODIFIERS.register(modBus);
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModSongs.registerEffects();
        modBus.addListener(MagicalMusicMod::addToCreativeTabs);
    }

    private static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
        {
            ModItems.ITEMS.getEntries().forEach(disc -> event.accept(disc.get()));
        }
    }
}
