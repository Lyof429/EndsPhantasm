package net.lyof.phantasm.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.entity.access.PolyppieCarrier;
import net.lyof.phantasm.setup.ModPackets;
import net.lyof.phantasm.util.MixinAccess;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerPlayer.class, priority = 1001)
public abstract class ServerPlayerMixin extends Entity implements MixinAccess<Boolean> {
    public ServerPlayerMixin(EntityType<?> type, Level world) {
        super(type, world);
    }

    @Shadow public abstract ServerLevel serverLevel();
    @Shadow public abstract PlayerAdvancements getAdvancements();
    @Shadow private boolean seenCredits;
    @Shadow private boolean isChangingDimension;
    @Shadow public boolean wonGame;

    @WrapOperation(method = "changeDimension", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;createEndPlatform(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;)V"))
    public void noPlatform(ServerPlayer instance, ServerLevel world, BlockPos centerPos, Operation<Void> original) {
        original.call(instance, world, FabricLoader.getInstance().isModLoaded("betterendisland") && !ConfigEntries.outerEndFirst
                ? ServerLevel.END_SPAWN_POINT.below() : ServerLevel.END_SPAWN_POINT);
    }

    @Unique private static final ResourceLocation CREDITS_ADVANCEMENT = new ResourceLocation("minecraft", "end/kill_dragon");

    @Unique private boolean phantasm_seenBeginning = false;

    @WrapMethod(method = "changeDimension")
    public Entity cancelCredits(ServerLevel destination, Operation<Entity> original) {
        ServerPlayer self = (ServerPlayer) (Object) this;
        this.wonGame = false;

        if (destination.dimension() == Level.END) {
            if (!this.phantasm_seenBeginning && ConfigEntries.beginCutscene) {
                this.isChangingDimension = true;
                self.unRide();
                this.serverLevel().removePlayerImmediately(self, RemovalReason.CHANGED_DIMENSION);

                if (!this.wonGame) {
                    this.wonGame = true;
                    ServerPlayNetworking.send(self, ModPackets.BEGIN_CUTSCENE_STARTS, PacketByteBufs.empty());
                }

                return this;
            }
        }

        Advancement advancement = this.serverLevel().getServer().getAdvancements().getAdvancement(CREDITS_ADVANCEMENT);
        if (this.serverLevel().dimension() == Level.END && destination.dimension() == Level.OVERWORLD
                && advancement != null && !this.getAdvancements().getOrStartProgress(advancement).isDone()) {

            this.seenCredits = true;
            Entity result = original.call(destination);
            this.seenCredits = false;
            return result;
        }

        return original.call(destination);
    }

    @Unique private static final String SEEN_BEGINNING_KEY = Phantasm.MOD_ID + "_seenBeginning";

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    private void readData(CompoundTag nbt, CallbackInfo ci) {
        if (nbt.contains(SEEN_BEGINNING_KEY)) this.phantasm_seenBeginning = nbt.getBoolean(SEEN_BEGINNING_KEY);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    private void writeData(CompoundTag nbt, CallbackInfo ci) {
        nbt.putBoolean(SEEN_BEGINNING_KEY, this.phantasm_seenBeginning);
    }

    @SuppressWarnings("unchecked")
    @Inject(method = "restoreFrom", at = @At("HEAD"))
    private void copySeenBeginning(ServerPlayer old, boolean alive, CallbackInfo ci) {
        this.phantasm_seenBeginning = ((MixinAccess<Boolean>) old).getMixinValue();

        if ((alive || this.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY))
                && old instanceof PolyppieCarrier oldCarrier
                && this instanceof PolyppieCarrier carrier && oldCarrier.phantasm_getPolyppie() != null) {
            //oldCarrier.getCarriedPolyppie().stopPlaying();
            carrier.phantasm_setPolyppie(oldCarrier.phantasm_getPolyppie());
        }
    }

    @Override
    public void setMixinValue(Boolean value) {
        this.phantasm_seenBeginning = value;
    }

    @Override
    public Boolean getMixinValue() {
        return this.phantasm_seenBeginning;
    }
}
