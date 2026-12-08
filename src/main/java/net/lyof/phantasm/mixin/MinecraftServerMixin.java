package net.lyof.phantasm.mixin;

import net.lyof.phantasm.world.biome.surface.ModMaterialRules;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.world.level.dimension.LevelStem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MinecraftServer.class, priority = 900)
public class MinecraftServerMixin {
    @Inject(method = "createLevels", at = @At("TAIL"))
    private void createPhantasmWorlds(ChunkProgressListener worldGenerationProgressListener, CallbackInfo ci) {
        ModMaterialRules.addModMaterialRules((MinecraftServer) (Object) this, LevelStem.END);
    }
}
