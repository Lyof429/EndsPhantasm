package net.lyof.phantasm.item.custom;

import net.lyof.phantasm.entity.custom.ChoralArrowEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ChoralArrowItem extends ArrowItem {
    public ChoralArrowItem(Properties settings) {
        super(settings);
    }

    @Override
    public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter) {
        return ChoralArrowEntity.create(world, shooter);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag context) {
        super.appendHoverText(stack, world, tooltip, context);

        tooltip.add(Component.translatable("item.phantasm.choral_arrow.desc.bow").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.phantasm.choral_arrow.desc.crossbow").withStyle(ChatFormatting.GRAY));
    }
}
