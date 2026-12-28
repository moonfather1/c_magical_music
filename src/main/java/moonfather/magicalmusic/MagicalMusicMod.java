package moonfather.magicalmusic;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(MagicalMusicMod.MOD_ID)
public class MagicalMusicMod
{
    public static final String MOD_ID = "magicalmusic";

    public MagicalMusicMod(IEventBus modBus)
    {
        ModSounds.SOUNDS.register(modBus);
        ModItems.ITEMS.register(modBus);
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
