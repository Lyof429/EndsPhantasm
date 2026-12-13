package net.lyof.phantasm.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.TheEndBiomes;
import net.lyof.phantasm.setup.ModConfig;
import net.lyof.phantasm.world.biome.ModBiomes;
import net.lyof.phantasm.world.feature.ModPlacedFeatures;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ModWorldGeneration {
    public static void register() {
        generateFeatures();
    }


    private static void generateFeatures() {
        if (ModConfig.doFallenStars.get())
            BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(),
                    GenerationStep.Decoration.SURFACE_STRUCTURES,
                    ModPlacedFeatures.FALLEN_STAR);

        if (ModConfig.doRawPurpur.get())
            BiomeModifications.addFeature(BiomeSelectors.foundInTheEnd(),
                    GenerationStep.Decoration.UNDERGROUND_ORES,
                    ModPlacedFeatures.RAW_PURPUR_COAL_ORE);
    }
}
