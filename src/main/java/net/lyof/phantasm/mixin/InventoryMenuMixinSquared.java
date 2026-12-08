package net.lyof.phantasm.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.lyof.phantasm.mixin.access.AbstractContainerMenuAccessor;
import net.lyof.phantasm.screen.access.PlayerScreenHandlerHelper;
import net.lyof.phantasm.screen.access.PolyppieInventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = InventoryMenu.class, priority = 1500)
public abstract class InventoryMenuMixinSquared extends AbstractContainerMenu {
    @Shadow @Final private Player owner;

    protected InventoryMenuMixinSquared(@Nullable MenuType<?> type, int syncId) {
        super(type, syncId);
    }

    @TargetHandler(
            mixin = "dev.emi.trinkets.mixin.PlayerScreenHandlerMixin",
            name = "trinkets$updateTrinketSlots"
    )
    @WrapMethod(method = "@MixinSquared:Handler")
    private void initTrinketsPolyppieSlot(boolean slotsChanged, Operation<Void> original) {
        if (this instanceof PolyppieInventory.Handler handler) {
            Slot slot = handler.phantasm_getSlot();
            if (slot != null)
                phantasm_removeSlot(this, slot.index);

            original.call(slotsChanged);

            handler.phantasm_setSlot(PlayerScreenHandlerHelper.make(this.owner, this::addSlot, handler::phantasm_isVisible));
        }
    }

    @Unique
    private static void phantasm_removeSlot(AbstractContainerMenu handler, int id) {
        handler.slots.remove(id);
        ((AbstractContainerMenuAccessor) handler).getRemoteSlots().remove(id);
        ((AbstractContainerMenuAccessor) handler).getLastSlots().remove(id);
    }
}
