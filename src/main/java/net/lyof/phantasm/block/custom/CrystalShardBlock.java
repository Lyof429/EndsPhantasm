package net.lyof.phantasm.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class CrystalShardBlock extends Block implements SimpleWaterloggedBlock {
    protected static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 16, 14);

    public static final BooleanProperty IS_UP = BooleanProperty.create("is_up");
    public static final BooleanProperty IS_TIP = BooleanProperty.create("is_tip");
    public static final BooleanProperty WATERLOGGED = BooleanProperty.create("waterlogged");

    public CrystalShardBlock(Properties settings) {
        super(settings.noOcclusion());
        this.registerDefaultState(this.defaultBlockState()
                .setValue(IS_TIP, true)
                .setValue(IS_UP, true)
                .setValue(WATERLOGGED, false)
        );
    }


    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(IS_TIP).add(IS_UP).add(WATERLOGGED);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return isValidPos(world, pos.above(), Direction.DOWN) || isValidPos(world, pos.below(), Direction.UP);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Level world = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();
        BlockState state = this.defaultBlockState()
                .setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).is(Fluids.WATER));;

        boolean down = world.getBlockState(pos.above()).isFaceSturdy(world, pos, Direction.DOWN)
                || world.getBlockState(pos.above()).getBlock() == this.asBlock();
        boolean up = world.getBlockState(pos.below()).isFaceSturdy(world, pos, Direction.UP)
                || world.getBlockState(pos.below()).getBlock() == this.asBlock();

        if (down && up) {
            if (ctx.getNearestLookingVerticalDirection() == Direction.UP) return state.setValue(IS_UP, false);
        }
        else if (down)
            return state.setValue(IS_UP, false);

        return state;
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world,
                                                BlockPos pos, BlockPos neighborPos) {

        if (state.getValue(WATERLOGGED)) {
            world.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
        }

        if (isValidPos(world, neighborPos, direction.getOpposite())) {
            if (direction == getDirection(state.getValue(IS_UP)))
                return state.setValue(IS_TIP, false);
        }

        else if (direction == getDirection(state.getValue(IS_UP)).getOpposite()) {
            return Blocks.AIR.defaultBlockState();
        }

        if (direction == getDirection(state.getValue(IS_UP)))
            return state.setValue(IS_TIP, true);

        return state;
    }

    public boolean isValidPos(BlockGetter world, BlockPos pos, Direction direction) {
        BlockState state = world.getBlockState(pos);
        return state.isFaceSturdy(world, pos, direction) || state.getBlock() == this.asBlock();
    }

    public static Direction getDirection(boolean up) {
        return up ? Direction.UP : Direction.DOWN;
    }
}
