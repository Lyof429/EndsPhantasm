package net.lyof.phantasm.setup.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.setup.ModRegistry;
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

import java.util.Map;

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
        for (Map.Entry<Block, ItemLike> entry : ModRegistry.BLOCK_DROPS.entrySet()) {
            if (ModRegistry.BLOCK_MODELS.get(ModRegistry.Models.SLAB).contains(entry.getKey()))
                add(entry.getKey(), createSlabItemTable(entry.getKey()));
            else if (ModRegistry.BLOCK_MODELS.get(ModRegistry.Models.DOOR).contains(entry.getKey()))
                add(entry.getKey(), createDoorTable(entry.getKey()));
            else
                dropOther(entry.getKey(), entry.getValue());
        }


        add(ModBlocks.PREAM_LEAVES, createLeavesDrops(ModBlocks.PREAM_LEAVES, ModBlocks.PREAM_SAPLING, 0.1f));
        add(ModBlocks.HANGING_PREAM_LEAVES, createSilkTouchOrShearsDispatchTable(ModBlocks.HANGING_PREAM_LEAVES,
                new EntryGroup.Builder()));

        addSelfDropOr(ModBlocks.VIVID_NIHILIUM, Items.END_STONE);
        addSelfDropOr(ModBlocks.ACIDIC_NIHILIUM, Items.END_STONE);

        add(ModBlocks.VIVID_NIHILIS, createShearsOnlyDrop(ModBlocks.VIVID_NIHILIS));
        add(ModBlocks.TALL_VIVID_NIHILIS, createShearsOnlyDrop(ModBlocks.TALL_VIVID_NIHILIS));
        add(ModBlocks.ACIDIC_NIHILIS, createShearsOnlyDrop(ModBlocks.ACIDIC_NIHILIS));
        add(ModBlocks.TALL_ACIDIC_NIHILIS, createShearsOnlyDrop(ModBlocks.TALL_ACIDIC_NIHILIS));

        add(ModBlocks.DRAGON_MINT, createShearsOnlyDrop(ModBlocks.DRAGON_MINT));

        addSelfDropOr(ModBlocks.CIRITE_IRON_ORE, Items.IRON_NUGGET, UniformGenerator.between(1, 4));
        add(ModBlocks.RAW_PURPUR_COAL_ORE,
                createSilkTouchDispatchTable(ModBlocks.RAW_PURPUR_COAL_ORE,
                        applyExplosionDecay(ModBlocks.RAW_PURPUR_COAL_ORE, LootItem.lootTableItem(Items.COAL)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))
                                .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE)))));
    }
}
