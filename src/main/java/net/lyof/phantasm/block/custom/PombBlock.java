package net.lyof.phantasm.block.custom;

import net.lyof.phantasm.setup.ModConfig;
import net.lyof.phantasm.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class PombBlock extends FallingBlock {
    public PombBlock(Properties settings) {
        super(settings);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {}

    @Override
    protected void falling(FallingBlockEntity entity) {
        super.falling(entity);
        entity.disableDrop();
    }

    public int getDustColor(BlockState state, BlockGetter world, BlockPos pos) {
        return state.getMapColor(world, pos).col;
    }

    @Override
    public void onBrokenAfterFall(Level world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
        for (Entity entity : world.getEntities(null, new AABB(pos).inflate(5))) {
            if (entity instanceof LivingEntity living) {
                living.hurt(living.damageSources().dragonBreath(), ModConfig.fallingPombDamage.get().floatValue());
                living.addEffect(new MobEffectInstance(ModEffects.CORROSION.get(), ModConfig.fallingPombDuration.get(), ModConfig.fallingPombAmplifier.get()));
                entity.setDeltaMovement(entity.position().add(0, 0.5, 0).subtract(pos.getCenter()).normalize().scale(3));
            }
        }

        if (world.isClientSide()) world.explode(null, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                2, Level.ExplosionInteraction.NONE);
        Block.dropResources(this.defaultBlockState(), world, pos, null, null, ItemStack.EMPTY);
        world.playSound(null, pos, SoundEvents.DRAGON_FIREBALL_EXPLODE, SoundSource.BLOCKS);
        super.onBrokenAfterFall(world, pos, fallingBlockEntity);
    }
}
