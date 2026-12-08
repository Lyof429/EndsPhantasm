package net.lyof.phantasm.mixin;

import net.lyof.phantasm.config.ConfigEntries;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpikeFeature.EndSpike.class)
public class SpikeFeatureSpikeMixin {
    @Shadow @Final private int height;

    @Inject(method = "getHeight", at = @At("HEAD"), cancellable = true)
    public void increaseHeight(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(this.height + ConfigEntries.extraTowerHeight);
    }

    @Inject(method = "isGuarded", at = @At("HEAD"), cancellable = true)
    public void removeGuard(CallbackInfoReturnable<Boolean> cir) {
        if (ConfigEntries.noCrystalCage)
            cir.setReturnValue(false);
    }
}
