package net.lyof.phantasm.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockState;

public class NihilisBlock extends TallGrassBlock {
    protected final Block tall;

    public NihilisBlock(Block tall, Properties properties) {
        super(properties);
        this.tall = tall;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        if (this.tall.defaultBlockState().canSurvive(world, pos) && world.isEmptyBlock(pos.above()))
            DoublePlantBlock.placeAt(world, this.tall.defaultBlockState(), pos, 2);
    }
}
