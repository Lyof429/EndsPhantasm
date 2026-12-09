package net.lyof.phantasm.mixin;

import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin extends ItemCombinerMenu {
    @Shadow @Final private DataSlot cost;
    @Shadow private int repairItemCountCost;
    @Shadow @Nullable private String itemName;

    public AnvilMenuMixin(@Nullable MenuType<?> type, int syncId, Inventory playerInventory, ContainerLevelAccess context) {
        super(type, syncId, playerInventory, context);
    }

    @Unique private static final int oblivionRepair = 200;
    @Unique private static final int acidicRepair = 30;

    @Inject(method = "createResult", at = @At(value = "HEAD"), cancellable = true)
    public void customAnvilRecipes(CallbackInfo ci) {
        ItemStack input = this.inputSlots.getItem(0);
        ItemStack add = this.inputSlots.getItem(1);

        if (!input.isEmpty() && input.getDamageValue() > 0 && add.is(ModBlocks.OBLIVION.get().asItem())) {
            int dura = Math.min((input.getDamageValue() + oblivionRepair - 1) / oblivionRepair, add.getCount());
            ItemStack output = input.copy();
            output.setDamageValue(Math.min(0, output.getDamageValue() - oblivionRepair*dura));

            this.repairItemCountCost = dura;

            if (this.itemName != null && !Util.isBlank(this.itemName)) {
                if (!this.itemName.equals(input.getHoverName().getString())) {
                    dura += 1;
                    output.setHoverName(Component.literal(this.itemName));
                }
            } else if (input.hasCustomHoverName()) {
                dura += 1;
                output.resetHoverName();
            }

            this.cost.set(dura);

            this.resultSlots.setItem(0, output);
            ci.cancel();
        }
    }
}
