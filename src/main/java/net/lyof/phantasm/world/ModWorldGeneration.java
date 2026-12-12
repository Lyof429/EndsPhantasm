package net.lyof.phantasm.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.TheEndBiomes;
import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.world.biome.ModBiomes;
import net.lyof.phantasm.world.feature.ModPlacedFeatures;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModWorldGeneration {
    public static void register() {
        generateFeatures();
        generateBiomes();
    }


    private static void generateFeatures() {
        if (ConfigEntries.doFallenStars)
            BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(),
                    GenerationStep.Decoration.SURFACE_STRUCTURES,
                    ModPlacedFeatures.FALLEN_STAR);

        if (ConfigEntries.doRawPurpur)
            BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(),
                    GenerationStep.Decoration.UNDERGROUND_ORES,
                    ModPlacedFeatures.RAW_PURPUR_COAL_ORE);
    }

    private static void generateBiomes() {
        if (ConfigEntries.dreamingDenWeight > 0)
            TheEndBiomes.addHighlandsBiome(ModBiomes.DREAMING_DEN, ConfigEntries.dreamingDenWeight);

        if (ConfigEntries.acidburntAbyssesWeight > 0)
            TheEndBiomes.addHighlandsBiome(ModBiomes.ACIDBURNT_ABYSSES, ConfigEntries.acidburntAbyssesWeight);
    }
}
