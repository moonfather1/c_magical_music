package moonfather.magicalmusic_sample;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Sample addon for Magical Music. Adds one ordinary music disc, which also gets a magical effect if Magical Music is installed.
 * <p>
 * There must be no imports from moonfather.magicalmusic in this class, or the game would crash without that mod.
 * They are all in {@link MagicalMusicIntegration}.
 */
@Mod(SampleAddonMod.MOD_ID)
public class SampleAddonMod
{
    public static final String MOD_ID = "magicalmusic_sample";

    // the song is in data/magicalmusic_sample/jukebox_song/sample.json
    public static final ResourceKey<JukeboxSong> SONG = ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(MOD_ID, "sample"));

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredItem<Item> DISC = ITEMS.registerSimpleItem("music_disc_sample",
            new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(SONG));

    public SampleAddonMod(IEventBus modBus)
    {
        ITEMS.register(modBus);
        modBus.addListener(SampleAddonMod::addToCreativeTabs);

        if (ModList.get().isLoaded("magicalmusic"))
        {
            MagicalMusicIntegration.register();
        }
    }

    private static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
        {
            event.accept(DISC);
        }
    }
}
