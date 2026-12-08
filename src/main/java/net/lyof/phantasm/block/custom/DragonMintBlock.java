package net.lyof.phantasm.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;

public class DragonMintBlock extends DoublePlantBlock implements BonemealableBlock {
    public DragonMintBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.defaultBlockState()
                .setValue(HangingFruitBlock.HAS_FRUIT, false)
        );
    }

    public static BlockState getOtherHalf(LevelReader world, BlockPos pos, BlockState state) {
        return state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER ?
                world.getBlockState(pos.above()) : world.getBlockState(pos.below());
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
        return !state.getValue(HangingFruitBlock.HAS_FRUIT) && !getOtherHalf(world, pos, state).getValue(HangingFruitBlock.HAS_FRUIT);
    }

    @Override
    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
        return !state.getValue(HangingFruitBlock.HAS_FRUIT) && !getOtherHalf(world, pos, state).getValue(HangingFruitBlock.HAS_FRUIT);
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        if (random.nextInt(3) == 0)
            world.setBlockAndUpdate(pos, state.setValue(HangingFruitBlock.HAS_FRUIT, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HangingFruitBlock.HAS_FRUIT);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(HangingFruitBlock.HAS_FRUIT)) return;

        if (random.nextDouble() < 0.02 && this.isBonemealSuccess(world, random, pos, state))
            this.performBonemeal(world, random, pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.GLASS_BOTTLE) && state.getValue(HangingFruitBlock.HAS_FRUIT)) {
            world.setBlockAndUpdate(pos, state.setValue(HangingFruitBlock.HAS_FRUIT, false));

            if (!player.isCreative()) stack.shrink(1);
            player.getInventory().placeItemBackInInventory(Items.DRAGON_BREATH.getDefaultInstance());

            player.awardStat(Stats.ITEM_USED.get(Items.GLASS_BOTTLE));
            return InteractionResult.SUCCESS;
        }

        return super.use(state, world, pos, player, hand, hit);
    }
}
