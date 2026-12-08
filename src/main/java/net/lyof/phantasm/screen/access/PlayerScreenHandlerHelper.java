package net.lyof.phantasm.screen.access;

import net.lyof.phantasm.entity.access.PolyppieCarrier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class PlayerScreenHandlerHelper {
    public static Slot make(Player owner, UnaryOperator<Slot> addSlot, Supplier<Boolean> isEnabled) {
        if (owner instanceof PolyppieCarrier carrier) {
            int x = 8, y = 166 - 10 + 8;

            return addSlot.apply(new Slot(new PolyppieInventory(carrier), 0, x, y) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return this.container.canPlaceItem(this.index, stack);
                }

                @Override
                public boolean isActive() {
                    return isEnabled.get();
                }
            });
        }
        throw new IllegalStateException("""
            Tried to assign a PolyppieInventory to a Player that is not a subclass of PolyppieCarrier
            This should not be possible and likely means that somebody tempered with Phantasm's mixins"""
        );
    }
}
