package net.lyof.phantasm.setup.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {/*
        generator.delegateItemModel(ModBlocks.PURPUR_LAMP, Phantasm.MOD.makeID("block/purpur_lamp"));

        generator.delegateItemModel(ModBlocks.CRYSTALILY, Phantasm.MOD.makeID("block/crystalily"));

        generator.delegateItemModel(ModBlocks.VIVID_NIHILIUM, Phantasm.MOD.makeID("block/vivid_nihilium"));
        generator.createDoublePlant(ModBlocks.TALL_VIVID_NIHILIS, BlockModelGenerators.TintState.NOT_TINTED);
        generator.delegateItemModel(ModBlocks.STARFLOWER, Phantasm.MOD.makeID("block/starflower"));

        generator.delegateItemModel(ModBlocks.ACIDIC_NIHILIUM, Phantasm.MOD.makeID("block/acidic_nihilium"));
        generator.createDoublePlant(ModBlocks.TALL_ACIDIC_NIHILIS, BlockModelGenerators.TintState.NOT_TINTED);
        generator.delegateItemModel(ModBlocks.POMB, Phantasm.MOD.makeID("block/pomb"));

        generator.createPlant(ModBlocks.PREAM_SAPLING, ModBlocks.POTTED_PREAM_SAPLING, BlockModelGenerators.TintState.NOT_TINTED);
    */}

    @Override
    public void generateItemModels(ItemModelGenerators generator) {}
}
