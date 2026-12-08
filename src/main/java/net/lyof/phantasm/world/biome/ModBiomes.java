package net.lyof.phantasm.world.biome;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.feature.ModPlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.EndPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModBiomes {
    public static ResourceKey<Biome> register(String name) {
        return ResourceKey.create(Registries.BIOME, Phantasm.MOD.makeID(name));
    }

    public static void bootstrap(BootstapContext<Biome> context) {
        context.register(DREAMING_DEN, dreamingDen(context));
        context.register(ACIDBURNT_ABYSSES, acidburntAbysses(context));
    }

    public static void endBiome(MobSpawnSettings.Builder spawns, BiomeGenerationSettings.Builder generation, boolean chorus) {
        BiomeDefaultFeatures.endSpawns(spawns);

        if (chorus) generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EndPlacements.CHORUS_PLANT);
        generation.addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES, EndPlacements.END_GATEWAY_RETURN);
    }


    public static final ResourceKey<Biome> DREAMING_DEN = register("dreaming_den");
    public static final ResourceKey<Biome> ACIDBURNT_ABYSSES = register("acidburnt_abysses");

    public static Biome dreamingDen(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        endBiome(spawnBuilder, biomeBuilder, true);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0.5f)
                .temperature(0.5f)
                .generationSettings(biomeBuilder
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.PREAM)
                        .addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES, ModPlacedFeatures.CRYSTAL_SPIKE)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.VIVID_NIHILIS)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TALL_VIVID_NIHILIS)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.STARFLOWER_PATCH)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.OBLIVINE_PATCH).build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(4159204)
                        .waterFogColor(329011)
                        .skyColor(0x30c918)
                        .fogColor(0x22a1e6)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.END).build()
                ).build();
    }

    public static Biome acidburntAbysses(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        endBiome(spawnBuilder, biomeBuilder, false);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0.5f)
                .temperature(0.5f)
                .generationSettings(biomeBuilder
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.ACIDIC_NIHILIS)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TALL_ACIDIC_NIHILIS)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DRAGON_MINT)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.DRALGAE)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.TALL_DRALGAE)
                        .addFeature(GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ModPlacedFeatures.HUGE_DRALGAE)
                        .addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES, ModPlacedFeatures.CIRITE_SPIKE)
                        .addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES, ModPlacedFeatures.CIRITE_CEILING_SPIKE)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CHORAL_RIFF)
                        .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, ModPlacedFeatures.CHORAL_FAN).build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .waterColor(4159204)
                        .waterFogColor(329011)
                        .skyColor(0xb21d49)
                        .fogColor(0xca2656)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.END).build()
                ).build();
    }
}
