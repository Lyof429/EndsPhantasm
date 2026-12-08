package net.lyof.phantasm.mixin;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.entity.access.PolyppieCarrier;
import net.lyof.phantasm.screen.access.PlayerScreenHandlerHelper;
import net.lyof.phantasm.screen.access.PolyppieInventory;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin extends AbstractContainerMenu implements PolyppieInventory.Handler {
    @Shadow @Final private Player owner;

    protected InventoryMenuMixin(@Nullable MenuType<?> type, int syncId) {
        super(type, syncId);
    }

    @Unique private Slot phantasm_slot = null;
    @Unique private boolean phantasm_visible = true;

    @Inject(method = "<init>", at = @At(value = "RETURN"))
    private void initPolyppieScreenHandler(Inventory inventory, boolean onServer, Player owner, CallbackInfo ci) {
        if (!Phantasm.isTrinketsLoaded())
            this.phantasm_slot = PlayerScreenHandlerHelper.make(owner, this::addSlot, this::phantasm_isVisible);
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    public void quickPolyppieMove(Player player, int slotid, CallbackInfoReturnable<ItemStack> cir) {
        Slot slot = this.getSlot(slotid);
        ItemStack stack = slot.getItem();

        if (slot == this.phantasm_slot && this.moveItemStackTo(stack, 6, 42, true)) {
            cir.setReturnValue(ItemStack.EMPTY);
            this.phantasm_slot.setChanged();
        } else if (this.phantasm_slot.safeInsert(stack).isEmpty()) {
            cir.setReturnValue(ItemStack.EMPTY);
            this.phantasm_slot.setChanged();
        }
    }

    @Override
    public void phantasm_toggleVisibility() {
        this.phantasm_visible = !this.phantasm_visible;
    }

    @Override
    public boolean phantasm_isVisible() {
        return this.phantasm_visible && this.phantasm_isEnabled();
    }

    @Override
    public boolean phantasm_isEnabled() {
        return this.owner instanceof PolyppieCarrier carrier && carrier.phantasm_getPolyppie() != null;
    }

    @Override
    public Slot phantasm_getSlot() {
        return this.phantasm_slot;
    }

    @Override
    public void phantasm_setSlot(Slot slot) {
        this.phantasm_slot = slot;
    }
}
