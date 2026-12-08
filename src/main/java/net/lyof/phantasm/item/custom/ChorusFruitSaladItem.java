package net.lyof.phantasm.item.custom;

import net.lyof.phantasm.config.ConfigEntries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ChorusFruitSaladItem extends DescribedItem {
    public ChorusFruitSaladItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (world instanceof ServerLevel server && user.canChangeDimensions() && !user.isShiftKeyDown() && ConfigEntries.chorusSaladTeleportation) {
            ResourceKey<Level> registryKey = world.dimension() == Level.END ? Level.OVERWORLD : Level.END;
            ServerLevel serverWorld = server.getServer().getLevel(registryKey);
            if (serverWorld == null)
                return super.finishUsingItem(stack, world, user);
            user.changeDimension(serverWorld);
        }

        super.finishUsingItem(stack, world, user);
        ItemStack remainder = this.getRecipeRemainder(stack);
        if (user instanceof Player player) {
            if (stack.isEmpty()) {
                if (player.getInventory().contains(remainder))
                    player.addItem(remainder);
                else
                    return remainder;
            }
            else if (!player.isCreative())
                player.addItem(remainder);
        }
        return stack;
    }
}
