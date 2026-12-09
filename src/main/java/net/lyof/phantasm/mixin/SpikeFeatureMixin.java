package net.lyof.phantasm.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.config.ConfigEntries;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelWriter;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.SpikeConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpikeFeature.class)
public abstract class SpikeFeatureMixin {
    @WrapOperation(method = "placeSpike", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/level/levelgen/feature/SpikeFeature;setBlock(Lnet/minecraft/world/level/LevelWriter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V"))
    public void randomizeObsidian(SpikeFeature instance, LevelWriter modifiableWorld, BlockPos pos,
                                  BlockState state, Operation<Void> original,
                                  ServerLevelAccessor world, RandomSource random, SpikeConfiguration config,
                                  SpikeFeature.EndSpike spike) {

        double crying = (pos.getY() - 70) / (spike.getHeight() - 70d);
        if (state.is(Blocks.OBSIDIAN) && ConfigEntries.prettyTowers) {
            if (Math.random() < crying * crying * crying)
                state = Blocks.CRYING_OBSIDIAN.defaultBlockState();
            else if (Math.random() < 0.35)
                state = Math.random() < 0.4 ? ModBlocks.POLISHED_OBSIDIAN.get().defaultBlockState()
                        : ModBlocks.POLISHED_OBSIDIAN_BRICKS.get().defaultBlockState();
        }

        original.call(instance, modifiableWorld, pos, state);
    }
}
