package net.lyof.phantasm.effect;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.effect.custom.ModStatusEffect;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ModEffects {
    public static void register() {
    }


    public static final MobEffect CORROSION = Registry.register(BuiltInRegistries.MOB_EFFECT, Phantasm.MOD.makeID("corrosion"),
            new ModStatusEffect(MobEffectCategory.HARMFUL, 0xca2656));

    public static final MobEffect CHARM = Registry.register(BuiltInRegistries.MOB_EFFECT, Phantasm.MOD.makeID("charm"),
            new ModStatusEffect(MobEffectCategory.HARMFUL, 0xffffaa));
}
