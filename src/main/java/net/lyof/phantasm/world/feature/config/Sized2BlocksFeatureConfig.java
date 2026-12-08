package net.lyof.phantasm.world.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record Sized2BlocksFeatureConfig(IntProvider size, BlockStateProvider primary, BlockStateProvider secondary) implements FeatureConfiguration {
    public static Codec<Sized2BlocksFeatureConfig> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    IntProvider.CODEC.fieldOf("size").forGetter(Sized2BlocksFeatureConfig::size),
                    BlockStateProvider.CODEC.fieldOf("primary").forGetter(Sized2BlocksFeatureConfig::primary),
                    BlockStateProvider.CODEC.fieldOf("secondary").forGetter(Sized2BlocksFeatureConfig::secondary)
            ).apply(instance, Sized2BlocksFeatureConfig::new));
}