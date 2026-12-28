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

    public static final ModConfigSpec.BooleanValue LEAVE_UNDEAD_BOSSES_AT_1_HP = BUILDER
            .comment("Because author does not like spoilers, you need to look this up online if you really need to know. Or just leave it turned off.")
            .translation("magicalmusic.configuration.leaveBigOnesAt1Hp")
            .define("leaveBigOnesAt1Hp", false);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
