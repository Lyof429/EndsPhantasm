package net.lyof.phantasm.block.custom;

import net.lyof.phantasm.world.feature.ModPlacedFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.lighting.LightEngine;

import java.util.List;
import java.util.Optional;

public class NihiliumBlock extends Block implements BonemealableBlock {
    public NihiliumBlock(Properties settings) {
        super(settings);
    }

    public static boolean canBe(BlockState state, LevelReader world, BlockPos pos) {
        BlockPos up = pos.above();
        BlockState stateUp = world.getBlockState(up);

        if (stateUp.getFluidState().getAmount() == 8)
            return false;

        int i = LightEngine.getLightBlockInto(world, state, pos, stateUp, up, Direction.UP, stateUp.getLightBlock(world, up));
        return i < world.getMaxLightLevel();
    }

    @Override
    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (!canBe(state, world, pos))
            world.setBlockAndUpdate(pos, Blocks.END_STONE.defaultBlockState());
    }


    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        return world.getBlockState(pos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        BlockPos target;
        BlockState block;

        for (int i = 0; i < 6; i++) {
            target = pos.mutable().offset(random.nextIntBetweenInclusive(-1, 1), random.nextIntBetweenInclusive(-1, 1), random.nextIntBetweenInclusive(-1, 1));

            if (canBe(world.getBlockState(target), world, target) && world.getBlockState(target).getBlock() == Blocks.END_STONE) {
                world.setBlockAndUpdate(target, this.defaultBlockState());

                block = world.getBlockState(target);
                if (random.nextInt(3) == 0)
                    ((BonemealableBlock) block.getBlock()).performBonemeal(world, random, target, block);
            }
        }

        // TODO: Add plants

        Optional<Holder.Reference<PlacedFeature>> optional = world.registryAccess().registryOrThrow(Registries.PLACED_FEATURE)
                .getHolder(ModPlacedFeatures.VIVID_NIHILIS);
        Holder<PlacedFeature> registryEntry;
        BlockPos test = pos.above();

        if (!world.getBlockState(test).isAir())
            return;
        if (world.isClientSide())
            return;

        if (random.nextInt(2) == 0) {
            List<ConfiguredFeature<?, ?>> list = world.getBiome(test).value().getGenerationSettings().getFlowerFeatures();
            if (list.isEmpty()) return;
            registryEntry = ((RandomPatchConfiguration) list.get(random.nextInt(list.size())).config()).feature();
        } else {
            if (optional.isEmpty()) return;
            registryEntry = optional.get();
        }

        registryEntry.value().placeWithBiomeCheck(world, world.getChunkSource().getGenerator(), random, test);
    }
}
