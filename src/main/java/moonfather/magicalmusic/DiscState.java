package moonfather.magicalmusic;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/**
 * What we remember on the disc itself: when its effect last started, and whether the current playback has an effect.
 * The second part is needed because the cooldown starts together with the song, so "is on cooldown" is true for the rest of it.
 * <p>
 * Uses the vanilla custom_data component, so that discs from addons stay valid if this mod is removed.
 */
public class DiscState
{
    private static final String ROOT = MagicalMusicMod.MOD_ID;
    private static final String EFFECT_START = "effect_start";
    private static final String ACTIVE = "active";

    /** Called once, when a song starts. Decides whether there will be an effect until the song ends. */
    public static void beginPlayback(ItemStack disc, int cooldownSeconds, long gameTime)
    {
        boolean active = getRemainingCooldownSeconds(disc, cooldownSeconds, gameTime) == 0;
        CustomData.update(DataComponents.CUSTOM_DATA, disc, tag ->
        {
            CompoundTag ours = tag.getCompound(ROOT);
            ours.putBoolean(ACTIVE, active);
            if (active)
            {
                ours.putLong(EFFECT_START, gameTime);
            }
            tag.put(ROOT, ours);
        });
    }

    public static boolean isActive(ItemStack disc)
    {
        return read(disc).getBoolean(ACTIVE);
    }

    public static int getRemainingCooldownSeconds(ItemStack disc, int cooldownSeconds, long gameTime)
    {
        CompoundTag ours = read(disc);
        if (!ours.contains(EFFECT_START))
        {
            return 0;
        }
        long ticksPassed = gameTime - ours.getLong(EFFECT_START);
        long ticksLeft = cooldownSeconds * 20L - ticksPassed;
        if (ticksPassed < 0 || ticksLeft <= 0) // negative if the disc came from another, older world
        {
            return 0;
        }
        return (int) ((ticksLeft + 19) / 20);
    }

    private static CompoundTag read(ItemStack disc)
    {
        return disc.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getCompound(ROOT);
    }
}
