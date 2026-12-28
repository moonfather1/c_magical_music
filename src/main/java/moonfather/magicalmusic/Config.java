package moonfather.magicalmusic;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config
{
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue DISC_LOOT_CHANCE_MULTIPLIER = BUILDER
            .comment("Multiplies the chance of finding this mod's discs in loot chests. 1 is the default rate, 2 is twice as often, 0 means never.",
                     "Chances for each disc and each type of chest are set in the data pack, in data/magicalmusic/loot_modifiers.")
            .translation("magicalmusic.configuration.discLootChanceMultiplier")
            .defineInRange("discLootChanceMultiplier", 1.0, 0.0, 100.0);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
