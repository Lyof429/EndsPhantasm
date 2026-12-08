package net.lyof.phantasm.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties PREAM_BERRY = new FoodProperties.Builder().alwaysEat()
            .saturationMod(1).nutrition(4)
            .effect(new MobEffectInstance(MobEffects.HEAL, 1, 1, true, false), 1)
            .build();

    public static final FoodProperties OBLIFRUIT = new FoodProperties.Builder()
            .nutrition(6).saturationMod(1)
            .build();

    public static final FoodProperties CHORUS_SALAD = new FoodProperties.Builder().alwaysEat()
            .nutrition(6).saturationMod(1.5f)
            .build();

    public static final FoodProperties BEHEMOTH_MEAT = new FoodProperties.Builder().alwaysEat()
            .nutrition(6).saturationMod(0.5f)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0, true, true), 1)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1, true, true), 1)
            .meat()
            .build();

    public static final FoodProperties BEHEMOTH_STEAK = new FoodProperties.Builder().alwaysEat().nutrition(10).saturationMod(0.8f)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 0, true, true), 1)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 1, true, true), 1)
            .meat()
            .build();

    public static final FoodProperties POMB_SLICE = new FoodProperties.Builder().alwaysEat()
            .nutrition(4).saturationMod(1.3f)
            .build();

    public static final FoodProperties POP_ROCK_CANDY = new FoodProperties.Builder().alwaysEat()
            .nutrition(3).saturationMod(2f)
            .fast()
            .build();

    public static FoodProperties EGGS_NIHILO = new FoodProperties.Builder().nutrition(5).saturationMod(0.8f)
            .build();
}
