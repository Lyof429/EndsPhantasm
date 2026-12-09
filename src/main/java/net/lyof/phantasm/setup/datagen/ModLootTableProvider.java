package net.lyof.phantasm.setup.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.EntryGroup;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }


    public void addSelfDropOr(Block self, ItemLike loot) {
        addSelfDropOr(self, loot, ConstantValue.exactly(1));
    }

    public void addSelfDropOr(Block self, ItemLike loot, NumberProvider amount) {
        add(self, createSilkTouchDispatchTable(self,
                new EntryGroup.Builder()).withPool(LootPool.lootPool().when(HAS_NO_SILK_TOUCH)
                        .setRolls(amount)
                        .add(LootItem.lootTableItem(loot))));
    }


    @Override
    public void generate() {
        add(ModBlocks.PREAM_LEAVES.get(), createLeavesDrops(ModBlocks.PREAM_LEAVES.get(), ModBlocks.PREAM_SAPLING.get(), 0.1f));
        add(ModBlocks.HANGING_PREAM_LEAVES.get(), createSilkTouchOrShearsDispatchTable(ModBlocks.HANGING_PREAM_LEAVES.get(),
                new EntryGroup.Builder()));

        addSelfDropOr(ModBlocks.VIVID_NIHILIUM.get(), Items.END_STONE);
        addSelfDropOr(ModBlocks.ACIDIC_NIHILIUM.get(), Items.END_STONE);

        add(ModBlocks.VIVID_NIHILIS.get(), createShearsOnlyDrop(ModBlocks.VIVID_NIHILIS.get()));
        add(ModBlocks.TALL_VIVID_NIHILIS.get(), createShearsOnlyDrop(ModBlocks.TALL_VIVID_NIHILIS.get()));
        add(ModBlocks.ACIDIC_NIHILIS.get(), createShearsOnlyDrop(ModBlocks.ACIDIC_NIHILIS.get()));
        add(ModBlocks.TALL_ACIDIC_NIHILIS.get(), createShearsOnlyDrop(ModBlocks.TALL_ACIDIC_NIHILIS.get()));

        add(ModBlocks.DRAGON_MINT.get(), createShearsOnlyDrop(ModBlocks.DRAGON_MINT.get()));

        addSelfDropOr(ModBlocks.CIRITE_IRON_ORE.get(), Items.IRON_NUGGET, UniformGenerator.between(1, 4));
        add(ModBlocks.RAW_PURPUR_COAL_ORE.get(),
                createSilkTouchDispatchTable(ModBlocks.RAW_PURPUR_COAL_ORE.get(),
                        applyExplosionDecay(ModBlocks.RAW_PURPUR_COAL_ORE.get(), LootItem.lootTableItem(Items.COAL)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))
                                .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE)))));
    }
}
