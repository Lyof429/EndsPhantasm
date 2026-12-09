package net.lyof.phantasm.effect;

import net.lcc.sollib.api.common.registry.holder.EffectHolder;
import net.lcc.sollib.mixin.access.MobEffectAccessor;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.item.ModItems;
import net.minecraft.world.effect.MobEffectCategory;

public class ModEffects {
    public static void register() {}

    public static final EffectHolder CORROSION = Phantasm.MOD.register(EffectHolder.class, "corrosion",
            () -> MobEffectAccessor.create(MobEffectCategory.HARMFUL, 0xca2656))
            .withPotion(ModItems.POMB_SLICE::get);

    public static final EffectHolder CHARM = Phantasm.MOD.register(EffectHolder.class, "charm",
            () -> MobEffectAccessor.create(MobEffectCategory.HARMFUL, 0xffffaa));
}
