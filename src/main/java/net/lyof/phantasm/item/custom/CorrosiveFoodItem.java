package net.lyof.phantasm.item.custom;

import net.lyof.phantasm.entity.access.Corrosive;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CorrosiveFoodItem extends DescribedItem {
    public CorrosiveFoodItem(int corrosiveTicks, Properties settings) {
        super(settings);
        this.corrosiveTicks = corrosiveTicks;
    }

    private static final String DESC_KEY = "item.phantasm.pomb_slice.desc";
    protected int corrosiveTicks;

    @Override
    public String getOrCreateDescTranslationKey() {
        return DESC_KEY;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (user instanceof Corrosive corrosive) corrosive.setCorrosiveTicks(this.corrosiveTicks);
        return super.finishUsingItem(stack, world, user);
    }
}
