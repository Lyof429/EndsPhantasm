package net.lyof.phantasm.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.effect.ModEffects;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.entity.access.Challenger;
import net.lyof.phantasm.entity.access.PolyppieCarrier;
import net.lyof.phantasm.entity.custom.PolyppieEntity;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity implements Challenger, PolyppieCarrier {
	protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level world) {
		super(entityType, world);
	}

	@ModifyReturnValue(method = "getDestroySpeed", at = @At("RETURN"))
	private float modifyBreakSpeed(float original, BlockState state) {
		Player self = ((Player) (Object) this);

		ItemStack stack = self.getMainHandItem();
		if (!stack.is(ModTags.Items.XP_BOOSTED) || !stack.getItem().isCorrectToolForDrops(state)) return original;

		float bonus = 1 + (float) ConfigEntries.crystallineXpBoost * self.experienceLevel / 100f;

		return original * bonus;
	}

	@Inject(method = "getSpeed()F", at = @At("HEAD"), cancellable = true)
	public void charmMovementSpeed(CallbackInfoReturnable<Float> cir) {
		if (this.hasEffect(ModEffects.CHARM.get())) cir.setReturnValue(0f);
	}


	@Override
	public Player asPlayer() {
		return (Player) (Object) this;
	}


	@Unique private static final String POLYPPIE_KEY = Phantasm.MOD_ID + "_CarriedPolyppie";
	@Unique private static final EntityDataAccessor<CompoundTag> POLYPPIE = SynchedEntityData.defineId(PlayerMixin.class,
			EntityDataSerializers.COMPOUND_TAG);
	@Unique private PolyppieEntity polyppie = null;

	@Inject(method = "defineSynchedData", at = @At("HEAD"))
	private void initPolyppieDataTracker(CallbackInfo ci) {
		this.getEntityData().define(POLYPPIE, new CompoundTag());
	}

	@Override
	public void phantasm_setPolyppie(PolyppieEntity polyppie) {
		this.polyppie = polyppie;

		if (polyppie == null)
			this.getEntityData().set(POLYPPIE, new CompoundTag());
		else {
			this.polyppie.setYRot(180);
			this.polyppie.remove(RemovalReason.UNLOADED_WITH_PLAYER);
			this.getEntityData().set(POLYPPIE, this.polyppie.saveWithoutId(new CompoundTag()));
		}
	}

	@Override
	public PolyppieEntity phantasm_getPolyppie() {
		if (!this.getEntityData().get(POLYPPIE).isEmpty() && this.level() != null && this.polyppie == null) {
			this.polyppie = (PolyppieEntity) ModEntities.POLYPPIE.get().create(this.level());
			this.polyppie.load(this.getEntityData().get(POLYPPIE));
			this.polyppie.tame((Player) (Object) this);
			this.polyppie.remove(RemovalReason.UNLOADED_WITH_PLAYER);
		}
		return this.polyppie;
	}

	@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void writeCustom(CompoundTag nbt, CallbackInfo ci) {
		if (this.phantasm_getPolyppie() != null)
			nbt.put(POLYPPIE_KEY, this.phantasm_getPolyppie().saveWithoutId(new CompoundTag()));
	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void readCustom(CompoundTag nbt, CallbackInfo ci) {
		if (nbt.contains(POLYPPIE_KEY, 10)) {
			this.getEntityData().set(POLYPPIE, nbt.getCompound(POLYPPIE_KEY));
		}
	}

	@Inject(method = "tick", at = @At("TAIL"))
	private void tickMixins(CallbackInfo ci) {
		if (this.phantasm_getPolyppie() != null) {
			if (this.polyppie.level() != this.level())
				this.polyppie.setLevel(this.level());

			if (this.polyppie.tickCount % 10 == 0)
				this.polyppie.setPos(this.position().add(0, 1, 0));

			this.polyppie.tick();
		}
/*
		if (this.age % 20 == 0 && this.getChallengeRune() != null && this.getWorld() instanceof ServerWorld server) {
			ChunkPos chunk = server.getChunk(this.getChallengeRune().getPos()).getPos();
			server.setChunkForced(chunk.x, chunk.z, this.getChallengeRune().isChallengeRunning());
		}*/
	}

	@Inject(method = "dropEquipment", at = @At("HEAD"))
	private void dropCarriedPolyppie(CallbackInfo ci) {
		if (!this.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY) && this.phantasm_getPolyppie() != null)
			this.phantasm_getPolyppie().setCarriedBy((Player) (Object) this, this.position());
	}
}