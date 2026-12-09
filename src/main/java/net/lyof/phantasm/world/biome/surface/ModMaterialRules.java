package net.lyof.phantasm.world.biome.surface;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.mixin.access.NoiseGeneratorSettingsMixin;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.*;

public class ModMaterialRules {
    private static SurfaceRules.RuleSource block(Block b) {
        return SurfaceRules.state(b.defaultBlockState());
    }

    private static final SurfaceRules.RuleSource RAW_PURPUR = block(ModBlocks.RAW_PURPUR.get());

    public static SurfaceRules.RuleSource createPhantasmRules() {

        int start = ConfigEntries.rawPurpurStart;
        SurfaceRules.ConditionSource band_y_below = SurfaceRules.verticalGradient("raw_purpur_stripes_below1",
                VerticalAnchor.absolute(start + 21), VerticalAnchor.absolute(start + 23));
        SurfaceRules.ConditionSource band_y_above = SurfaceRules.not(SurfaceRules.verticalGradient("raw_purpur_stripes_above1",
                VerticalAnchor.absolute(start + 16), VerticalAnchor.absolute(start + 18)));

        SurfaceRules.ConditionSource band_y_below2 = SurfaceRules.verticalGradient("raw_purpur_stripes_below2",
                VerticalAnchor.absolute(start + 13), VerticalAnchor.absolute(start + 15));
        SurfaceRules.ConditionSource band_y_above2 = SurfaceRules.not(SurfaceRules.verticalGradient("raw_purpur_stripes_above2",
                VerticalAnchor.absolute(start + 8), VerticalAnchor.absolute(start + 10)));

        SurfaceRules.ConditionSource band_y_below3 = SurfaceRules.verticalGradient("raw_purpur_stripes_below3",
                VerticalAnchor.absolute(start + 5), VerticalAnchor.absolute(start + 7));
        SurfaceRules.ConditionSource band_y_above3 = SurfaceRules.not(SurfaceRules.verticalGradient("raw_purpur_stripes_above3",
                VerticalAnchor.absolute(start), VerticalAnchor.absolute(start + 2)));


        // RAW PURPUR RULES
        SurfaceRules.RuleSource raw_purpur_stripes =
                SurfaceRules.ifTrue(SurfaceRules.not(SurfaceRules.isBiome(Biomes.THE_END)),
                        SurfaceRules.sequence(
                        SurfaceRules.ifTrue(
                                band_y_above,
                                SurfaceRules.ifTrue(band_y_below,
                                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.VEGETATION,
                                                        0.1),
                                                RAW_PURPUR
                                        )
                                )
                        ), SurfaceRules.ifTrue(
                                band_y_above2,
                                SurfaceRules.ifTrue(band_y_below2,
                                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.CALCITE,
                                                        0),
                                                RAW_PURPUR
                                        )
                                )
                        ), SurfaceRules.ifTrue(
                                band_y_above3,
                                SurfaceRules.ifTrue(band_y_below3,
                                        SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE,
                                                        0),
                                                RAW_PURPUR
                                        )
                                )
                        )
                )
        );


        return ConfigEntries.doRawPurpur ? raw_purpur_stripes : SurfaceRules.sequence();
    }

    public static void addModMaterialRules(MinecraftServer server, ResourceKey<LevelStem> dimensionKey) {
        LevelStem levelStem = server.registries().compositeAccess()
                .registryOrThrow(Registries.LEVEL_STEM).get(dimensionKey);
        if (levelStem == null) {
            Phantasm.MOD.getLogger().error("Couldn't find the End noise generation provider");
            return;
        }

        ChunkGenerator chunkGenerator = levelStem.generator();
        boolean hasEndBiomes = chunkGenerator.getBiomeSource().possibleBiomes().stream().anyMatch(
                biomeHolder -> biomeHolder.unwrapKey().orElseThrow().location().getNamespace().equals(Phantasm.MOD_ID));
        if (hasEndBiomes) {
            if (chunkGenerator instanceof NoiseBasedChunkGenerator noiseGenerator) {
                NoiseGeneratorSettings settings = noiseGenerator.generatorSettings().value();
                ((NoiseGeneratorSettingsMixin) (Object) settings).addSurfaceRule(
                        SurfaceRules.sequence(
                            ModMaterialRules.createPhantasmRules(), settings.surfaceRule()
                        )
                );
                Phantasm.log("Successfully added Surface Rules for the End", 0);
            }
        }
    }
}
