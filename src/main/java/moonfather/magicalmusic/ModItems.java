package moonfather.magicalmusic;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Discs are plain items that point to a jukebox song. They know nothing about magical effects, and should stay that way.
 */
public class ModItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MagicalMusicMod.MOD_ID);

    public static final DeferredItem<Item> DISC_RAINDROP = registerDisc("raindrop", Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_VALSE_TRISTE = registerDisc("valse_triste", Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_DURAND_VALSE_1 = registerDisc("durand_valse_1", Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_BALLADE3 = registerDisc("ballade3", Rarity.RARE);

    /** @param song name of a file in data/magicalmusic/jukebox_song */
    private static DeferredItem<Item> registerDisc(String song, Rarity rarity)
    {
        ResourceLocation songId = ResourceLocation.fromNamespaceAndPath(MagicalMusicMod.MOD_ID, song);
        return ITEMS.registerSimpleItem("music_disc_" + song, new Item.Properties()
                .stacksTo(1)
                .rarity(rarity)
                .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, songId)));
    }
}
