package net.lyof.phantasm.entity.custom;

import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.entity.goal.DiveBombGoal;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

import java.util.List;

public class CrystieEntity extends Animal {
    public boolean isAngry = false;
    public static ItemStack FIREWORK = getFirework();

    public CrystieEntity(EntityType<? extends Animal> entityType, Level world) {
        super(entityType, world);
        this.moveControl = new FlyingMoveControl(this, 100, true);
        this.setNoGravity(true);
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new DiveBombGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomFlyingGoal(this, 2));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false, true) {
            @Override
            public boolean canUse() {
                return super.canUse() && CrystieEntity.this.isAngry;
            }
        });
        this.goalSelector.addGoal(3, new TemptGoal(this, 1, Ingredient.of(ModTags.Items.CRYSTAL_FLOWERS), false));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3);
    }

    @Override
    public Animal getBreedOffspring(ServerLevel world, AgeableMob entity) {
        return (Animal) ModEntities.CRYSTIE.get().create(world);
    }

    @Override
    protected PathNavigation createNavigation(Level world) {
        return new FlyingPathNavigation(this, world);
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader world) {
        if (world.getBlockState(pos.below()).is(ModTags.Blocks.END_PLANTS_GROWABLE_ON))
            return 2;
        if (pos == this.blockPosition())
            return -10;
        if (world.getBlockState(pos).isAir())
            return 10;
        return 0;
    }

    @Override
    public float getEyeHeight(Pose pose) {
        return (float) (this.getDimensions(pose).height * 0.45);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(ModTags.Items.CRYSTAL_FLOWERS);
    }

    @Override
    public int getExperienceReward() {
        return Enemy.XP_REWARD_MEDIUM;
    }

    public static ItemStack getFirework() {
        ItemStack stack = Items.FIREWORK_ROCKET.getDefaultInstance();
        CompoundTag tag = stack.getOrCreateTagElement("Fireworks");

        ListTag list = new ListTag();
        CompoundTag explosion = new CompoundTag();
        explosion.putByte("Type", (byte) 0);
        explosion.putByte("Trail", (byte) 1);

        IntArrayTag colors = new IntArrayTag(List.of(
                2651799,
                11250603,
                6719955,
                15790320
        ));
        explosion.put("Colors", colors);

        IntArrayTag fadecolors = new IntArrayTag(List.of(
                8073150,
                11250603,
                12801229
        ));
        explosion.put("FadeColors", fadecolors);

        list.add(explosion);
        /* Explosions:[
                {
                    Type:0,
                    Trail:1,
                    Colors:[I;2651799,11250603,6719955,15790320],
                    FadeColors:[I;8073150,2651799,11250603,6719955,12801229,15790320]
                }
            ]
        */

        tag.put("Explosions", list);
        tag.putByte("Flight", (byte) -2);
        return stack;
    }

    public void explode() {
        FireworkRocketEntity firework = new FireworkRocketEntity(this.level(), FIREWORK, this);
        this.level().addFreshEntity(firework);

        if (!this.isDeadOrDying()) this.discard();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof Player)
            this.isAngry = true;
        return super.hurt(source, amount);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean result = super.doHurtTarget(target);
        if (result) this.explode();
        return result;
    }

    @Override
    public void die(DamageSource damageSource) {
        super.die(damageSource);
        this.explode();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        InteractionResult result = super.mobInteract(player, hand);

        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(ModBlocks.VOID_CRYSTAL_GLASS.get().asItem())) {
            this.discard();
            stack.shrink(1);
            player.addItem(Items.END_CRYSTAL.getDefaultInstance());
            result = InteractionResult.SUCCESS;
        }
        return result;
    }
}
