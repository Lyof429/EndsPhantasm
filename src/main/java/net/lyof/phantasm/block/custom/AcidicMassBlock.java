package net.lyof.phantasm.block.custom;

import net.lyof.phantasm.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class AcidicMassBlock extends Block {
    public AcidicMassBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
        if (!entity.isSteppingCarefully()) {
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(0.4, 1, 0.4));
            if (entity instanceof LivingEntity living)
                living.addEffect(new MobEffectInstance(ModEffects.CORROSION.get(), 100, 0));
        }
        super.stepOn(world, pos, state, entity);
    }
}
