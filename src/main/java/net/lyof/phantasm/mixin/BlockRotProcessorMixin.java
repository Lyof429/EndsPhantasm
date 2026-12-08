package net.lyof.phantasm.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockRotProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockRotProcessor.class)
public class BlockRotProcessorMixin {
    @Inject(method = "processBlock", at = @At("HEAD"), cancellable = true)
    private void safeProcess(LevelReader world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo original,
                             StructureTemplate.StructureBlockInfo current, StructurePlaceSettings data, CallbackInfoReturnable<StructureTemplate.StructureBlockInfo> cir) {
        if (world.getBlockEntity(current.pos()) instanceof RandomizableContainerBlockEntity)
            cir.setReturnValue(current);
    }
}
