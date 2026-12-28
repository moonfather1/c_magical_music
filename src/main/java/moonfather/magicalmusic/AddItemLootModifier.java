package moonfather.magicalmusic;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

/**
 * Adds one item to one loot table, with the given chance (0 to 1) each time that table is rolled.
 * Instances are in data/magicalmusic/loot_modifiers, listed in data/neoforge/loot_modifiers/global_loot_modifiers.json.
 */
public class AddItemLootModifier extends LootModifier
{
    public static final MapCodec<AddItemLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).and(instance.group(
            ResourceLocation.CODEC.fieldOf("loot_table").forGetter(modifier -> modifier.lootTable),
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(modifier -> modifier.item),
            Codec.floatRange(0, 1).fieldOf("chance").forGetter(modifier -> modifier.chance)
    )).apply(instance, AddItemLootModifier::new));

    private final ResourceLocation lootTable;
    private final Item item;
    private final float chance;

    public AddItemLootModifier(LootItemCondition[] conditions, ResourceLocation lootTable, Item item, float chance)
    {
        super(conditions);
        this.lootTable = lootTable;
        this.item = item;
        this.chance = chance;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context)
    {
        if (this.lootTable.equals(context.getQueriedLootTableId())
                && context.getRandom().nextFloat() < this.chance * Config.DISC_LOOT_CHANCE_MULTIPLIER.get())
        {
            generatedLoot.add(new ItemStack(this.item));
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec()
    {
        return CODEC;
    }
}
