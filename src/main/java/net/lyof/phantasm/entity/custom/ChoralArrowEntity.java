package net.lyof.phantasm.entity.custom;

import net.fabricmc.fabric.api.tag.convention.v1.ConventionalEntityTypeTags;
import net.lyof.phantasm.block.custom.SubwooferBlock;
import net.lyof.phantasm.setup.ModConfig;
import net.lyof.phantasm.effect.ModEffects;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ChoralArrowEntity extends Arrow {
    public ChoralArrowEntity(EntityType<? extends Arrow> type, Level world) {
        super(type, world);
    }

    public int lifetime = 0;
    public boolean shotByCrossbow = false;

    public static ChoralArrowEntity create(Level world, LivingEntity shooter) {
        ChoralArrowEntity arrow = create(world, shooter.getX(), shooter.getEyeY() - 0.10000000149011612D, shooter.getZ());
        arrow.setOwner(shooter);
        return arrow;
    }

    public static ChoralArrowEntity create(Level world, double x, double y, double z) {
        ChoralArrowEntity arrow = new ChoralArrowEntity((EntityType<? extends Arrow>) ModEntities.CHORAL_ARROW.get(), world);
        arrow.setPos(x, y, z);
        return arrow;
    }

    @Override
    protected void doPostHurtEffects(LivingEntity target) {
        if (!this.shotByCrossbow) {
            super.doPostHurtEffects(target);
            if (!target.getType().is(ConventionalEntityTypeTags.BOSSES))
                target.addEffect(new MobEffectInstance(ModEffects.CHARM.get(), target instanceof Player ?
                        ModConfig.choralArrowCharmPlayer.get() : ModConfig.choralArrowCharm.get(), 0));
        }
    }

    @Override
    public ItemStack getPickupItem() {
        return ModItems.CHORAL_ARROW.get().getDefaultInstance();
    }

    @Override
    protected float getWaterInertia() {
        return 0.2f;
    }

    @Override
    public void shoot(double x, double y, double z, float speed, float divergence) {
        super.shoot(x, y, z, speed * 0.75f, divergence * 4f);
    }

    @Override
    public boolean isCritArrow() {
        return false;
    }

    public static boolean isUsingCrossbow(LivingEntity shooter) {
        return shooter.getMainHandItem().getItem() instanceof CrossbowItem
                || (shooter.getOffhandItem().getItem() instanceof CrossbowItem && !(shooter.getMainHandItem().getItem() instanceof BowItem));
    }

    @Override
    public void tick() {
        if (this.lifetime == 0)
            this.shotByCrossbow = this.getOwner() != null && this.getOwner() instanceof LivingEntity living &&
                    isUsingCrossbow(living);
        if (this.shotByCrossbow && this.lifetime > 0)
            this.discard();

        if (this.shotByCrossbow && this.getOwner() != null && this.lifetime == 0) {
            Level world = this.level();
            Entity shooter = this.getOwner();

            if (this.distanceTo(shooter) > 4) return;

            Vec3 direction = this.getDeltaMovement().normalize();
            Vec3 position = this.position();
            int range = ModConfig.choralArrowCrossbowRange.get();

            List<UUID> affected = new ArrayList<>();

            if (!shooter.isShiftKeyDown()) {
                shooter.setDeltaMovement(direction.scale(-1.5).add(0, 0.1, 0));
                shooter.hurtMarked = true;
                shooter.fallDistance = 0;
                affected.add(shooter.getUUID());
            }

            BlockPos pos;
            for (int i = 0; i < range; i++) {
                pos = new BlockPos((int) Math.round(position.x - 0.5), (int) Math.round(position.y - 0.5), (int) Math.round(position.z - 0.5));
                List<Entity> entities = world.getEntities(shooter, new AABB(pos).inflate(1), SubwooferBlock::canPush);

                if (world instanceof ServerLevel serverWorld) {
                    serverWorld.sendParticles(ParticleTypes.SONIC_BOOM, position.x, position.y, position.z,
                            1, 0, 0, 0, 0);
                }
                world.playSound(null, pos, SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 0.2f, 1.5f);

                for (Entity e : entities) {
                    if (affected.contains(e.getUUID())) continue;

                    affected.add(e.getUUID());
                    e.hurt(shooter.damageSources().arrow(this, shooter), 6);
                    e.setDeltaMovement(direction.scale(2.5).add(0, 0.4, 0));
                    e.hurtMarked = true;
                }

                if (world.getBlockState(pos).is(BlockTags.OCCLUDES_VIBRATION_SIGNALS)) break;

                position = position.add(direction);
            }
        }

        if (!this.shotByCrossbow)
            super.tick();

        if (!this.shotByCrossbow && this.level().isClientSide() && !this.inGround) {
            this.level().addParticle(ParticleTypes.NOTE,
                    this.getRandomX(0.5D), this.getRandomY(), this.getRandomZ(0.5D),
                    this.lifetime / 20f, 0, 0);
        }
        this.lifetime++;
    }
}
