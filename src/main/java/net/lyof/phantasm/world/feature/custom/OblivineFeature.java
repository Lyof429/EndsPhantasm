package net.lyof.phantasm.world.feature.custom;

import com.mojang.serialization.Codec;
import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.BlockColumnConfiguration;

public class OblivineFeature extends Feature<BlockColumnConfiguration> {
    public static final Feature<BlockColumnConfiguration> INSTANCE = new OblivineFeature(BlockColumnConfiguration.CODEC);

    public OblivineFeature(Codec<BlockColumnConfiguration> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<BlockColumnConfiguration> context) {
        WorldGenLevel world = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        BlockColumnConfiguration config = context.config();

        int size = world.getRandom().nextIntBetweenInclusive(4, 12);

        BlockPos pos = new BlockPos(origin).atY(world.getMinBuildHeight());
        while (pos.getY() < world.getMaxBuildHeight() && !(world.getBlockState(pos.above()).is(ModBlocks.OBLIVION.get())
                && world.getBlockState(pos).is(Blocks.AIR))) {

            pos = pos.above();
        }

        for (int i = 0; i < size; i++) {
            if (pos.getY() < world.getMinBuildHeight() || pos.getY() >= world.getMaxBuildHeight())
                return false;

            BlockState state = config.layers().get(0).state().getState(random, pos);
            this.safeSetBlock(world, pos, state, BlockBehaviour.BlockStateBase::isAir);
            pos = pos.below();
        }
        if (random.nextInt(5) == 0)
            this.setBlock(world, pos, ModBlocks.CRYSTALILY.get().defaultBlockState());

        if (Math.random() < 0.9) {
            FeaturePlaceContext<BlockColumnConfiguration> contextnext =
                    new FeaturePlaceContext<>(context.topFeature(),
                            context.level(),
                            context.chunkGenerator(),
                            context.random(),
                            context.origin().east(random.nextIntBetweenInclusive(-5, 5)).north(random.nextIntBetweenInclusive(-5, 5)),
                            config);
            if (world.hasChunkAt(contextnext.origin()))
                this.place(contextnext);
        }

        return true;
    }
}
