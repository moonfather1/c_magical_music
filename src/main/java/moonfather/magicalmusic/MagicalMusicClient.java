package moonfather.magicalmusic;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.ArrayList;
import java.util.List;

@Mod(value = MagicalMusicMod.MOD_ID, dist = Dist.CLIENT)
public class MagicalMusicClient
{
    public MagicalMusicClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        NeoForge.EVENT_BUS.addListener(MagicalMusicClient::addTooltip);
    }

    /** Works for any disc whose song has an effect, including those from addons. */
    private static void addTooltip(ItemTooltipEvent event)
    {
        DiscEffectRegistry.Entry entry = DiscEffectRegistry.get(event.getItemStack());
        if (entry == null)
        {
            return;
        }
        List<Component> lines = new ArrayList<>();
        if (event.getEntity() != null)
        {
            int cooldown = DiscState.getRemainingCooldownSeconds(event.getItemStack(), entry.cooldownSeconds(), event.getEntity().level().getGameTime());
            if (cooldown >= 120)
            {
                lines.add(Component.translatable("magicalmusic.tooltip.cooldown_minutes", Mth.positiveCeilDiv(cooldown, 60)).withStyle(ChatFormatting.GRAY));
            }
            else if (cooldown > 0)
            {
                lines.add(Component.translatable("magicalmusic.tooltip.cooldown_seconds", cooldown).withStyle(ChatFormatting.GRAY));
            }
        }
        if (Screen.hasShiftDown() || event.getFlags().isAdvanced())
        {
            lines.add(Component.translatable(entry.song().location().toLanguageKey("jukebox_song", "effect")).withStyle(ChatFormatting.GOLD));
        }
        else
        {
            lines.add(Component.translatable("magicalmusic.tooltip.shift_for_more").withStyle(ChatFormatting.DARK_GRAY));
        }
        // right below the name and the song title; advanced tooltips (F3+H) have more lines after that
        event.getToolTip().addAll(Math.min(2, event.getToolTip().size()), lines);
    }
}
