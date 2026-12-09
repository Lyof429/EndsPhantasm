package net.lyof.phantasm.block.custom;

import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PillaringPlantBlock extends BushBlock implements BonemealableBlock {
    public TagKey<Block> growableOn;
    public VoxelShape shape;

    public PillaringPlantBlock(Properties settings, TagKey<Block> growableOn, VoxelShape shape) {
        super(settings);
        this.growableOn = growableOn;
        this.shape = shape;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return this.shape;
    }

    @Override
    protected boolean mayPlaceOn(BlockState floor, BlockGetter world, BlockPos pos) {
        return floor.is(this.growableOn);
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        return world.getBlockState(pos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return random.nextInt(3) == 0 && this.isValidBonemealTarget(world, pos, state, world.isClientSide());
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        if (state.is(ModBlocks.DRALGAE.get()) && random.nextInt(10) == 0)
            world.setBlockAndUpdate(pos.above(), ModBlocks.POMB.get().defaultBlockState());
        else
            world.setBlockAndUpdate(pos.above(), this.defaultBlockState());
    }
}
