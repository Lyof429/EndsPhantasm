package net.lyof.phantasm.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.lyof.phantasm.setup.datagen.fabric.ModAdvancementProvider;
import net.minecraft.advancements.critereon.LootTableTrigger;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LootTableTrigger.TriggerInstance.class)
public class PlayerGeneratesContainerLootCriterionConditionsMixin {
    @Shadow @Final private ResourceLocation lootTable;

    @WrapMethod(method = "matches")
    private boolean testSynthetic(ResourceLocation lootTable, Operation<Boolean> original) {
        if (this.lootTable.equals(ModAdvancementProvider.SYNTHETIC_CHALLENGE))
            return lootTable.getPath().startsWith("chests/challenges/");
        return original.call(lootTable);
    }
}
