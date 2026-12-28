package moonfather.magicalmusic;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Discs are plain items that point to a jukebox song. They know nothing about magical effects, and should stay that way.
 */
public class ModItems
{
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MagicalMusicMod.MOD_ID);

    public static final DeferredItem<Item> DISC_RAINDROP = registerDisc(ModSongs.RAINDROP, Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_VALSE_TRISTE = registerDisc(ModSongs.VALSE_TRISTE, Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_DURAND_VALSE_1 = registerDisc(ModSongs.DURAND_VALSE_1, Rarity.UNCOMMON);
    public static final DeferredItem<Item> DISC_BALLADE3 = registerDisc(ModSongs.BALLADE3, Rarity.RARE);

    private static DeferredItem<Item> registerDisc(ResourceKey<JukeboxSong> song, Rarity rarity)
    {
        return ITEMS.registerSimpleItem("music_disc_" + song.location().getPath(), new Item.Properties()
                .stacksTo(1)
                .rarity(rarity)
                .jukeboxPlayable(song));
    }
}
