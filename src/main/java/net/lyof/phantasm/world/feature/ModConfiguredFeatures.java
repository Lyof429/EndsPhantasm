package net.lyof.phantasm.world.feature;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.world.feature.config.CrystalSpikeFeatureConfig;
import net.lyof.phantasm.world.feature.config.Sized2BlocksFeatureConfig;
import net.lyof.phantasm.world.feature.config.SizedBlockFeatureConfig;
import net.lyof.phantasm.world.feature.custom.*;
import net.lyof.phantasm.world.feature.custom.tree.custom.PreamFoliagePlacer;
import net.lyof.phantasm.world.feature.custom.tree.custom.PreamTrunkPlacer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;

import java.util.List;

public class ModConfiguredFeatures {
    public static ResourceKey<ConfiguredFeature<?, ?>> create(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Phantasm.MOD.makeID(name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstapContext<ConfiguredFeature<?, ?>> context,
                                                                                  ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        register(context, PREAM, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.PREAM.getLog().get()),
                new PreamTrunkPlacer(3, 2, 6),
                BlockStateProvider.simple(ModBlocks.PREAM_LEAVES.get()),
                new PreamFoliagePlacer(UniformInt.of(3, 5), ConstantInt.of(0)),
                new TwoLayersFeatureSize(1, 0, 2)
                ).dirt(BlockStateProvider.simple(Blocks.END_STONE))
                .decorators(List.of(
                        new AttachedToLeavesDecorator(
                                0.2f,
                                1,
                                0,
                                new WeightedStateProvider(
                                        SimpleWeightedRandomList.single(ModBlocks.HANGING_PREAM_LEAVES.get().defaultBlockState())
                                ),
                                1,
                                List.of(Direction.DOWN)
                        )
                )
        ).build());

        register(context, CRYSTAL_SPIKE, CrystalSpikeFeature.INSTANCE,
                new CrystalSpikeFeatureConfig(UniformInt.of(3, 5), 0.3f));

        register(context, FALLEN_STAR, SingleBlockFeature.INSTANCE,
                new SizedBlockFeatureConfig(UniformInt.of(110, 180), BlockStateProvider.simple(ModBlocks.FALLEN_STAR.get())));

        register(context, VIVID_NIHILIS, Feature.FLOWER, new RandomPatchConfiguration(
                48, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.VIVID_NIHILIS.get())))));

        register(context, TALL_VIVID_NIHILIS, Feature.FLOWER, new RandomPatchConfiguration(
                20, 10, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.TALL_VIVID_NIHILIS.get())))));

        register(context, STARFLOWER, Feature.FLOWER, new RandomPatchConfiguration(
                2, 8, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.STARFLOWER.get())))));

        register(context, SHATTERED_TOWER, ShatteredTowerStructure.INSTANCE,
                new CountConfiguration(UniformInt.of(50, 70)));

        register(context, RAW_PURPUR_COAL_ORE, Feature.ORE, new OreConfiguration(
                new BlockMatchTest(ModBlocks.RAW_PURPUR.get()), ModBlocks.RAW_PURPUR_COAL_ORE.get().defaultBlockState(), 24));

        register(context, OBLIVINE, OblivineFeature.INSTANCE,
                BlockColumnConfiguration.simple(UniformInt.of(5, 8), BlockStateProvider.simple(ModBlocks.OBLIVINE.get())));

        register(context, ACIDIC_NIHILIS, Feature.FLOWER, new RandomPatchConfiguration(
                48, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.ACIDIC_NIHILIS.get())))));

        register(context, TALL_ACIDIC_NIHILIS, Feature.FLOWER, new RandomPatchConfiguration(
                20, 10, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.TALL_ACIDIC_NIHILIS.get())))));

        register(context, DRAGON_MINT, Feature.FLOWER, new RandomPatchConfiguration(
                4, 2, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.DRAGON_MINT.get())))));

        register(context, DRALGAE, DralgaeFeature.INSTANCE,
                new Sized2BlocksFeatureConfig(UniformInt.of(5, 10), BlockStateProvider.simple(ModBlocks.DRALGAE.get()),
                        BlockStateProvider.simple(ModBlocks.DRALGAE.get())));

        register(context, TALL_DRALGAE, DralgaeFeature.INSTANCE,
                new Sized2BlocksFeatureConfig(UniformInt.of(5, 20), BlockStateProvider.simple(ModBlocks.DRALGAE.get()),
                        BlockStateProvider.simple(ModBlocks.POMB.get())));

        register(context, HUGE_DRALGAE, HugeDralgaeFeature.INSTANCE,
                new Sized2BlocksFeatureConfig(UniformInt.of(15, 30), BlockStateProvider.simple(Blocks.OBSIDIAN),
                        BlockStateProvider.simple(ModBlocks.ACIDIC_MASS.get())));

        register(context, CIRITE_SPIKE, SpikeFeature.INSTANCE,
                new SizedBlockFeatureConfig(UniformInt.of(3, 10), new WeightedStateProvider(
                        SimpleWeightedRandomList.<BlockState>builder().add(ModBlocks.CIRITE.get().defaultBlockState(), 9)
                                .add(ModBlocks.CIRITE_IRON_ORE.get().defaultBlockState(), 1))));

        register(context, CIRITE_CEILING_SPIKE, CeilingSpikeFeature.INSTANCE,
                new SizedBlockFeatureConfig(UniformInt.of(7, 13), new WeightedStateProvider(
                        SimpleWeightedRandomList.<BlockState>builder().add(ModBlocks.CIRITE.get().defaultBlockState(), 7)
                                .add(ModBlocks.CIRITE_IRON_ORE.get().defaultBlockState(), 2))));

        register(context, CHORAL_RIFF, ChoralFeature.INSTANCE,
                new Sized2BlocksFeatureConfig(UniformInt.of(4, 9),
                        SimpleStateProvider.simple(ModBlocks.CHORAL_BLOCK.get()),
                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                .add(ModBlocks.CHORAL_FAN.get().defaultBlockState(), 200)
                                .add(ModBlocks.DORMANT_POLYPPIE.get().defaultBlockState(), 1))));

        register(context, CHORAL_FAN, ChoralFeature.INSTANCE,
                new Sized2BlocksFeatureConfig(ConstantInt.of(0),
                        SimpleStateProvider.simple(ModBlocks.CHORAL_BLOCK.get()),
                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                .add(ModBlocks.CHORAL_FAN.get().defaultBlockState(), 200)
                                .add(ModBlocks.DORMANT_POLYPPIE.get().defaultBlockState(), 1))));
    }



    public static final ResourceKey<ConfiguredFeature<?, ?>> PREAM = create("pream");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CRYSTAL_SPIKE = create("crystal_spike");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_STAR = create("fallen_star");

    public static final ResourceKey<ConfiguredFeature<?, ?>> VIVID_NIHILIS = create("patch_vivid_nihilis");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_VIVID_NIHILIS = create("patch_tall_vivid_nihilis");
    public static final ResourceKey<ConfiguredFeature<?, ?>> STARFLOWER = create("patch_starflower");

    public static final ResourceKey<ConfiguredFeature<?, ?>> SHATTERED_TOWER = create("shattered_tower");

    public static final ResourceKey<ConfiguredFeature<?, ?>> RAW_PURPUR_COAL_ORE = create("raw_purpur_coal_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OBLIVINE = create("patch_oblivine");


    public static final ResourceKey<ConfiguredFeature<?, ?>> ACIDIC_NIHILIS = create("patch_acidic_nihilis");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_ACIDIC_NIHILIS = create("patch_tall_acidic_nihilis");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DRAGON_MINT = create("patch_dragon_mint");

    public static final ResourceKey<ConfiguredFeature<?, ?>> DRALGAE = create("dralgae");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_DRALGAE = create("tall_dralgae");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_DRALGAE = create("huge_dralgae");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CIRITE_SPIKE = create("cirite_spike");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CIRITE_CEILING_SPIKE = create("cirite_ceiling_spike");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CHORAL_RIFF = create("choral_riff");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHORAL_FAN = create("patch_choral_fan");
}
