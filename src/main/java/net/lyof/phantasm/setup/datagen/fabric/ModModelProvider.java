package net.lyof.phantasm.setup.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.setup.ModRegistry;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        BlockModelGenerators.BlockFamilyProvider pool;
        BlockModelGenerators.WoodProvider poollog;

        for (Block block : ModRegistry.getModelList(ModRegistry.Models.CUBE))
            generator.createTrivialCube(block);
        for (Block block : ModRegistry.getModelList(ModRegistry.Models.ROTATABLE))
            generator.createRotatedVariantBlock(block);
        for (Block block : ModRegistry.getModelList(ModRegistry.Models.PILLAR))
            generator.woodProvider(block).logWithHorizontal(block);
        for (Block block : ModRegistry.getModelList(ModRegistry.Models.CROSS))
            generator.createCrossBlockWithDefaultItem(block, BlockModelGenerators.TintState.NOT_TINTED);
        for (Block block : ModRegistry.getModelList(ModRegistry.Models.DOOR))
            generator.createDoor(block);
        for (Block block : ModRegistry.getModelList(ModRegistry.Models.TRAPDOOR))
            generator.createTrapdoor(block);

        for (Block block : ModRegistry.BLOCK_SETS.keySet()) {
            if (ModRegistry.BLOCK_SETS.get(block).containsKey(ModRegistry.Models.WOOD)) {
                poollog = generator.woodProvider(block);
                poollog.logWithHorizontal(block);
                for (Map.Entry<ModRegistry.Models, Block> entry : ModRegistry.BLOCK_SETS.get(block).entrySet()) {
                    if (entry.getKey() == ModRegistry.Models.WOOD)
                        poollog.wood(entry.getValue());
                }
            }

            else if (ModRegistry.BLOCK_SETS.get(block).containsKey(ModRegistry.Models.PANE)) {
                for (Map.Entry<ModRegistry.Models, Block> entry : ModRegistry.BLOCK_SETS.get(block).entrySet()) {
                    if (entry.getKey() == ModRegistry.Models.PANE)
                        generator.createGlassBlocks(block, entry.getValue());
                }
            }

            else {
                pool = generator.family(block);
                for (Map.Entry<ModRegistry.Models, Block> entry : ModRegistry.BLOCK_SETS.get(block).entrySet()) {
                    if (entry.getKey() == ModRegistry.Models.STAIRS)
                        pool.stairs(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.SLAB)
                        pool.slab(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.BUTTON)
                        pool.button(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.PRESSURE_PLATE)
                        pool.pressurePlate(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.FENCE)
                        pool.fence(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.FENCE_GATE)
                        pool.fenceGate(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.WALL)
                        pool.wall(entry.getValue());
                    if (entry.getKey() == ModRegistry.Models.SIGN)
                        pool.generateFor(new BlockFamily.Builder(block)
                                .sign(entry.getValue(), ModRegistry.BLOCK_SETS.get(block).get(ModRegistry.Models.WALL_SIGN))
                                .getFamily());
                }
            }
        }

        generator.createHangingSign(ModBlocks.STRIPPED_PREAM_LOG,
                ModBlocks.PREAM_HANGING_SIGN, ModBlocks.PREAM_WALL_HANGING_SIGN);

        generator.delegateItemModel(ModBlocks.PURPUR_LAMP, Phantasm.MOD.makeID("block/purpur_lamp"));

        generator.delegateItemModel(ModBlocks.CRYSTALILY, Phantasm.MOD.makeID("block/crystalily"));

        generator.delegateItemModel(ModBlocks.VIVID_NIHILIUM, Phantasm.MOD.makeID("block/vivid_nihilium"));
        generator.createDoublePlant(ModBlocks.TALL_VIVID_NIHILIS, BlockModelGenerators.TintState.NOT_TINTED);
        generator.delegateItemModel(ModBlocks.STARFLOWER, Phantasm.MOD.makeID("block/starflower"));

        generator.delegateItemModel(ModBlocks.ACIDIC_NIHILIUM, Phantasm.MOD.makeID("block/acidic_nihilium"));
        generator.createDoublePlant(ModBlocks.TALL_ACIDIC_NIHILIS, BlockModelGenerators.TintState.NOT_TINTED);
        generator.delegateItemModel(ModBlocks.POMB, Phantasm.MOD.makeID("block/pomb"));

        generator.createPlant(ModBlocks.PREAM_SAPLING, ModBlocks.POTTED_PREAM_SAPLING, BlockModelGenerators.TintState.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        for (Map.Entry<Item, ModelTemplate> entry : ModRegistry.ITEM_MODELS.entrySet())
            generator.generateFlatItem(entry.getKey(), entry.getValue());

        generator.generateFlatItem(ModBlocks.DORMANT_POLYPPIE.asItem(), ModelTemplates.FLAT_ITEM);

        Optional<ResourceLocation> spawnEgg = Optional.of(ResourceLocation.tryBuild("minecraft", "item/template_spawn_egg"));
        generator.generateFlatItem(ModItems.CRYSTIE_SPAWN_EGG, new ModelTemplate(spawnEgg, Optional.empty()));
        generator.generateFlatItem(ModItems.BEHEMOTH_SPAWN_EGG, new ModelTemplate(spawnEgg, Optional.empty()));
        generator.generateFlatItem(ModItems.POLYPPIE_SPAWN_EGG, new ModelTemplate(spawnEgg, Optional.empty()));
        generator.generateFlatItem(ModItems.SOUR_SLUDGE_SPAWN_EGG, new ModelTemplate(spawnEgg, Optional.empty()));
    }
}
