package net.lyof.phantasm.effect;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;

public class ModPotions {
    public static void register() {
        PotionBrewing.addMix(Potions.AWKWARD, ModItems.POMB_SLICE, CORROSION);
        PotionBrewing.addMix(CORROSION, Items.REDSTONE, LONG_CORROSION);
        PotionBrewing.addMix(CORROSION, Items.GLOWSTONE_DUST, STRONG_CORROSION);
    }


    public static final Potion CORROSION = Registry.register(BuiltInRegistries.POTION, Phantasm.MOD.makeID("corrosion"),
            new Potion(new MobEffectInstance(ModEffects.CORROSION, 3600)));

    public static final Potion LONG_CORROSION = Registry.register(BuiltInRegistries.POTION, Phantasm.MOD.makeID("long_corrosion"),
            new Potion("corrosion", new MobEffectInstance(ModEffects.CORROSION, 9600)));

    public static final Potion STRONG_CORROSION = Registry.register(BuiltInRegistries.POTION, Phantasm.MOD.makeID("strong_corrosion"),
            new Potion("corrosion", new MobEffectInstance(ModEffects.CORROSION, 1800, 1)));
}
