package net.lyof.phantasm.mixin.client;

import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Item.class)
public class ItemMixin {
    @Inject(method = "appendHoverText", at = @At("HEAD"))
    public void showCrystalBonus(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag context, CallbackInfo ci) {
        if (stack.is(ModTags.Items.XP_BOOSTED) && Minecraft.getInstance().player != null) {
            tooltip.add(Component.translatable("tooltip.xp_boosted").withStyle(ChatFormatting.GREEN));
            String bonus = Math.round((float) ConfigEntries.crystallineXpBoost * Minecraft.getInstance().player.experienceLevel) + "%";
            tooltip.add(Component.translatable("tooltip.xp_boosted.value", bonus).withStyle(ChatFormatting.GREEN));
        }
    }
}
