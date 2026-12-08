package net.lyof.phantasm.block.custom;

import net.lyof.phantasm.config.ConfigEntries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SubwooferBlock extends FacingBlock {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    public SubwooferBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.defaultBlockState().setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(POWERED);
    }

    public static boolean canPush(Entity e) {
        return e.isPushable() || e instanceof ItemEntity || e instanceof Projectile || e instanceof ArmorStand;
    }

    @Override
    public void neighborChanged(BlockState state, Level world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        boolean b = world.hasNeighborSignal(pos);
        Direction dir = state.getValue(FACING);
        BlockPos p;

        if (b != state.getValue(POWERED)) {
            world.setBlockAndUpdate(pos, state.setValue(POWERED, b));

            if (b) {
                List<UUID> affected = new ArrayList<>();

                for (int i = 1; i < ConfigEntries.subwooferRange; i++) {
                    p = pos.mutable().relative(dir, i);
                    if (world.getBlockState(p).is(BlockTags.OCCLUDES_VIBRATION_SIGNALS)) return;

                    world.blockEvent(pos, this, dir.get3DDataValue(), i);
                    world.gameEvent(null, GameEvent.NOTE_BLOCK_PLAY, pos);

                    if (i == 1) continue;

                    List<Entity> entities = world.getEntities((Entity) null, new AABB(p).inflate(1.2), SubwooferBlock::canPush);
                    for (Entity e : entities) {
                        if (affected.contains(e.getUUID())) continue;

                        affected.add(e.getUUID());
                        e.addDeltaMovement(new Vec3(dir.getStepX(), dir.getStepY(), dir.getStepZ())
                                .scale(world.getBestNeighborSignal(pos) / 5f)
                                .add(0, 0.1, 0));
                        if (e.getDeltaMovement().y < 0.1 && dir.getAxis() != Direction.Axis.Y)
                            e.push(0, 0.1, 0);
                        e.hurtMarked = true;
                        if (dir == Direction.UP) e.fallDistance = 0;
                    }
                }
            }
        }
    }

    @Override
    public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int type, int data) {
        if (data == 1 && !world.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).is(BlockTags.OCCLUDES_VIBRATION_SIGNALS))
            world.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.BLOCKS,
                    0.2f, 1.5f, true);

        BlockPos p = pos.mutable().relative(Direction.from3DDataValue(type), data);
        world.addAlwaysVisibleParticle(ParticleTypes.SONIC_BOOM, p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5,
                0, 0, 0);
        return true;
    }
}
