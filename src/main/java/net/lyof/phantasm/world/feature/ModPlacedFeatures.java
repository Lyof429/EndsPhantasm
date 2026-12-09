package net.lyof.phantasm.world.feature;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static ResourceKey<PlacedFeature> create(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Phantasm.MOD.makeID(name));
    }

    private static void register(BootstapContext<PlacedFeature> context,
                                 ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> config,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(config, List.copyOf(modifiers)));
    }

    private static void register(BootstapContext<PlacedFeature> context,
                                 ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> config,
                                 PlacementModifier... modifiers) {
        register(context, key, config, List.of(modifiers));
    }

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        var configLookup = context.lookup(Registries.CONFIGURED_FEATURE);


        register(context, PREAM, configLookup.getOrThrow(ModConfiguredFeatures.PREAM),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(1, 0.5f, 2),
                        ModBlocks.PREAM_SAPLING.get()));

        register(context, CRYSTAL_SPIKE, configLookup.getOrThrow(ModConfiguredFeatures.CRYSTAL_SPIKE),
                InSquarePlacement.spread(),
                RarityFilter.onAverageOnceEvery(4),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                PlacementUtils.countExtra(2, 0.5f, 2));

        register(context, FALLEN_STAR, configLookup.getOrThrow(ModConfiguredFeatures.FALLEN_STAR),
                InSquarePlacement.spread(),
                RarityFilter.onAverageOnceEvery(3));

        register(context, VIVID_NIHILIS, configLookup.getOrThrow(ModConfiguredFeatures.VIVID_NIHILIS),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, TALL_VIVID_NIHILIS, configLookup.getOrThrow(ModConfiguredFeatures.TALL_VIVID_NIHILIS),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, STARFLOWER_PATCH, configLookup.getOrThrow(ModConfiguredFeatures.STARFLOWER),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, SHATTERED_TOWER, configLookup.getOrThrow(ModConfiguredFeatures.SHATTERED_TOWER),
                PlacementUtils.HEIGHTMAP);

        register(context, RAW_PURPUR_COAL_ORE, configLookup.getOrThrow(ModConfiguredFeatures.RAW_PURPUR_COAL_ORE),
                CountPlacement.of(32),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.BOTTOM, VerticalAnchor.TOP));

        register(context, OBLIVINE_PATCH, configLookup.getOrThrow(ModConfiguredFeatures.OBLIVINE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                PlacementUtils.countExtra(10, 1, 3));

        register(context, ACIDIC_NIHILIS, configLookup.getOrThrow(ModConfiguredFeatures.ACIDIC_NIHILIS),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, TALL_ACIDIC_NIHILIS, configLookup.getOrThrow(ModConfiguredFeatures.TALL_ACIDIC_NIHILIS),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, DRAGON_MINT, configLookup.getOrThrow(ModConfiguredFeatures.DRAGON_MINT),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, DRALGAE, configLookup.getOrThrow(ModConfiguredFeatures.DRALGAE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                PlacementUtils.countExtra(10, 1, 5));

        register(context, TALL_DRALGAE, configLookup.getOrThrow(ModConfiguredFeatures.TALL_DRALGAE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                PlacementUtils.countExtra(10, 1, 5));

        register(context, HUGE_DRALGAE, configLookup.getOrThrow(ModConfiguredFeatures.HUGE_DRALGAE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                RarityFilter.onAverageOnceEvery(2));

        register(context, CIRITE_SPIKE, configLookup.getOrThrow(ModConfiguredFeatures.CIRITE_SPIKE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                RarityFilter.onAverageOnceEvery(4));

        register(context, CIRITE_CEILING_SPIKE, configLookup.getOrThrow(ModConfiguredFeatures.CIRITE_CEILING_SPIKE),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                RarityFilter.onAverageOnceEvery(2));

        register(context, CHORAL_RIFF, configLookup.getOrThrow(ModConfiguredFeatures.CHORAL_RIFF),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome());

        register(context, CHORAL_FAN, configLookup.getOrThrow(ModConfiguredFeatures.CHORAL_FAN),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                PlacementUtils.countExtra(10, 1, 5));
    }



    public static final ResourceKey<PlacedFeature> PREAM = create("pream");

    public static final ResourceKey<PlacedFeature> CRYSTAL_SPIKE = create("crystal_spike");
    public static final ResourceKey<PlacedFeature> FALLEN_STAR = create("fallen_star");

    public static final ResourceKey<PlacedFeature> VIVID_NIHILIS = create("patch_vivid_nihilis");
    public static final ResourceKey<PlacedFeature> TALL_VIVID_NIHILIS = create("patch_tall_vivid_nihilis");
    public static final ResourceKey<PlacedFeature> STARFLOWER_PATCH = create("patch_starflower");

    public static final ResourceKey<PlacedFeature> SHATTERED_TOWER = create("shattered_tower");

    public static final ResourceKey<PlacedFeature> RAW_PURPUR_COAL_ORE = create("raw_purpur_coal_ore");
    public static final ResourceKey<PlacedFeature> OBLIVINE_PATCH = create("patch_oblivine");

    public static final ResourceKey<PlacedFeature> ACIDIC_NIHILIS = create("patch_acidic_nihilis");
    public static final ResourceKey<PlacedFeature> TALL_ACIDIC_NIHILIS = create("patch_tall_acidic_nihilis");

    public static final ResourceKey<PlacedFeature> DRAGON_MINT = create("patch_dragon_mint");

    public static final ResourceKey<PlacedFeature> DRALGAE = create("dralgae");
    public static final ResourceKey<PlacedFeature> TALL_DRALGAE = create("tall_dralgae");
    public static final ResourceKey<PlacedFeature> HUGE_DRALGAE = create("huge_dralgae");

    public static final ResourceKey<PlacedFeature> CIRITE_SPIKE = create("cirite_spike");
    public static final ResourceKey<PlacedFeature> CIRITE_CEILING_SPIKE = create("cirite_ceiling_spike");

    public static final ResourceKey<PlacedFeature> CHORAL_RIFF = create("choral_riff");
    public static final ResourceKey<PlacedFeature> CHORAL_FAN = create("patch_choral_fan");
}
