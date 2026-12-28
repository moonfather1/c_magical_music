package moonfather.magicalmusic.options;

import moonfather.magicalmusic.ModMusicalRelics;
import net.minecraftforge.common.config.Config;

@Config(modid = ModMusicalRelics.MODID)
@Config.LangKey("magicalmusic.config.title")
public class Options112
{
	private static final int defaultDiscRaindropWeightInDesertTemple = 25;//ok
	private static final int defaultDiscValseTristeWeightInJungleTemple = 8;//ok
	private static final int defaultDiscValse1WeightInDungeon = 25; // 20 je dalo 3 u 20 sanduka sa 25 smo na 8 u 20
	private static final int defaultDiscBallade3WeightInStronghold = 20;//valjda. 25 je 50%

	private static final int defaultDiscRaindropWeightInEndCity = 5;//ove 4 su ok
	private static final int defaultDiscValseTristeWeightInEndCity = 5;
	private static final int defaultDiscValse1WeightInEndCity = 2;
	private static final int defaultDiscBallade3WeightInEndCity = 3;

	private static final int defaultDiscRaindropWeightInWoodlandMansion = 16;
	private static final int defaultDiscValseTristeWeightInWoodlandMansion = 15;
	private static final int defaultDiscValse1WeightInWoodlandMansion = 16;
	private static final int defaultDiscBallade3WeightInWoodlandMansion = 16;

	private static final boolean defaultDiscBallade3LeaveUndeadBossAt1HP = false;

	@Config.RequiresMcRestart
	@Config.Name("Disc 1 - weight in desert temple")
	@Config.Comment("This is a weight value which sets how often you will find a 'Raindrop' disc in desert temple chests. For reference, iron ingots have a weight of 15, bones are at 25, diamonds at 5 and enchanted golden apples are at only 2. Minimum weight is 1 (meaning very very rare), anything below 20 will force players to search multiple desert temples. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscRaindropWeightInDesertTemple = defaultDiscRaindropWeightInDesertTemple;

	@Config.RequiresMcRestart
	@Config.Name("Disc 2 - weight in jungle temple")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse Triste' disc in jungle temple chests. For reference, iron ingots have a weight of 10, bones are at 20, saddle is at 3 and enchanted books are at 10. Minimum weight is 1 (meaning very very rare), anything below 5 will force players to search multiple jungle temples. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValseTristeWeightInJungleTemple = defaultDiscValseTristeWeightInJungleTemple;

	@Config.RequiresMcRestart
	@Config.Name("Disc 3 - weight in dungeon")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse #1' disc in dungeon chests. For reference, saddles have a weight of 20, vanilla record 13 is at 15, various seeds are at 10 and horse armor and enchanted books are at only 1. Minimum weight is 1 (meaning very very rare), anything below 20 will force players to search multiple dungeons. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValse1WeightInDungeon = defaultDiscValse1WeightInDungeon;

	@Config.RequiresMcRestart
	@Config.Name("Disc 4 - weight in stronghold corridor")
	@Config.Comment("This is a weight value which sets how often you will find a 'Ballade #3' disc in stronghold corridor chests. For reference, red apples have a weight of 15, golden apples and horse armor are at 1. Minimum weight is 1 (meaning very very rare), anything below 15 will force players to search multiple strongholds (25 is around 50% chance per chest). Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscBallade3WeightInStronghold = defaultDiscBallade3WeightInStronghold;

	@Config.RequiresMcRestart
	@Config.Name("Disc 1 - weight in end city")
	@Config.Comment("This is a weight value which sets how often you will find a 'Raindrop' disc in end city chests. For reference, iron ingots have a weight of 10, gold ingots are at 15, diamonds at 5 and various enchanted items are at only 3. Minimum weight is 1 (meaning very very rare). Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscRaindropWeightInEndCity = defaultDiscRaindropWeightInEndCity;

	@Config.RequiresMcRestart
	@Config.Name("Disc 2 - weight in end city")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse Triste' disc in end city chests. For reference, iron ingots have a weight of 10, gold ingots are at 15, diamonds at 5 and various enchanted items are at only 3. Minimum weight is 1 (meaning very very rare). Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValseTristeWeightInEndCity = defaultDiscValseTristeWeightInEndCity;

	@Config.RequiresMcRestart
	@Config.Name("Disc 3 - weight in end city")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse #1' disc in end city chests. For reference, iron ingots have a weight of 10, gold ingots are at 15, diamonds at 5 and various enchanted items are at only 3. Minimum weight is 1 (meaning very very rare). Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValse1WeightInEndCity = defaultDiscValse1WeightInEndCity;

	@Config.RequiresMcRestart
	@Config.Name("Disc 4 - weight in end city")
	@Config.Comment("This is a weight value which sets how often you will find a 'Ballade #3' disc in end city chests. For reference, iron ingots have a weight of 10, gold ingots are at 15, diamonds at 5 and various enchanted items are at only 3. Minimum weight is 1 (meaning very very rare). Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscBallade3WeightInEndCity = defaultDiscBallade3WeightInEndCity;

	@Config.RequiresMcRestart
	@Config.Name("Disc 1 - weight in illager mansion")
	@Config.Comment("This is a weight value which sets how often you will find a 'Raindrop' disc in illager mansion chests. For reference, animal lead has a weight of 20, coal is at 15, diamond chestplate at 5 and various stuff you don't want is at 10. Minimum weight is 1 (meaning very very rare), anything below 15 will force players to search multiple mansions. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscRaindropWeightInWoodlandMansion = defaultDiscRaindropWeightInWoodlandMansion;

	@Config.RequiresMcRestart
	@Config.Name("Disc 2 - weight in illager mansion")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse Triste' disc in illager mansion chests. For reference, animal lead has a weight of 20, coal is at 15, diamond chestplate at 5 and various stuff you don't want is at 10. Minimum weight is 1 (meaning very very rare), anything below 15 will force players to search multiple mansions. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValseTristeWeightInWoodlandMansion = defaultDiscValseTristeWeightInWoodlandMansion;

	@Config.RequiresMcRestart
	@Config.Name("Disc 3 - weight in illager mansion")
	@Config.Comment("This is a weight value which sets how often you will find a 'Valse #1' disc in illager mansion chests. For reference, animal lead has a weight of 20, coal is at 15, diamond chestplate at 5 and various stuff you don't want is at 10. Minimum weight is 1 (meaning very very rare), anything below 15 will force players to search multiple mansions. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscValse1WeightInWoodlandMansion = defaultDiscValse1WeightInWoodlandMansion;

	@Config.RequiresMcRestart
	@Config.Name("Disc 4 - weight in illager mansion")
	@Config.Comment("This is a weight value which sets how often you will find a 'Ballade #3' disc in illager mansion chests. For reference, animal lead has a weight of 20, coal is at 15, diamond chestplate at 5 and various stuff you don't want is at 10. Minimum weight is 1 (meaning very very rare), anything below 15 will force players to search multiple mansions. Author recommends even higher value because other loot can be obtained in other ways, but discs can only be found in loot chests. Set to 0 to disable.")
	@Config.RangeInt(min = 0, max = 100)
	public static int DiscBallade3WeightInWoodlandMansion = defaultDiscBallade3WeightInWoodlandMansion;

	@Config.Name("Disc 4 - leave big ones at 1 HP")
	@Config.Comment("Because author does not like spoilers, you need to look this online if you really need to know. Or just leave it turned off.")
	public static boolean DiscBallade3LeaveUndeadBossAt1HP = defaultDiscBallade3LeaveUndeadBossAt1HP;
}
