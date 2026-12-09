package net.lyof.phantasm.setup.compat;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.lcc.sollib.api.common.registry.holder.BlockHolder;
import net.lcc.sollib.api.common.registry.holder.ItemHolder;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.item.ModFoods;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.item.ModTiers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.registry.ModCreativeTabs;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.function.Supplier;

public class FarmersDelightCompat {
    public static void setup() {
        ModFoods.EGGS_NIHILO = new FoodProperties.Builder().nutrition(5).saturationMod(0.8f)
                .effect(new MobEffectInstance(ModEffects.NOURISHMENT.get(), 1200, 0), 1)
                .build();
    }

    public static void register() {
        ModItems.CRYSTALLINE_KNIFE = Phantasm.MOD.register(ItemHolder.class, "crystalline_knife",
                () -> new KnifeItem(ModTiers.CRYSTALLINE, 1.5f, -2f, new FabricItemSettings()));

        ModBlocks.PREAM_CABINET = Phantasm.MOD.register(BlockHolder.class, "pream_cabinet",
                () -> new CabinetBlock(FabricBlockSettings.copyOf(Blocks.BARREL).mapColor(MapColor.TERRACOTTA_YELLOW))).withItem();

        ItemGroupEvents.modifyEntriesEvent(getKey(ModCreativeTabs.TAB_FARMERS_DELIGHT)).register(entries -> {
            entries.addAfter(vectorwing.farmersdelight.common.registry.ModItems.IRON_KNIFE.get(),
                    ModItems.CRYSTALLINE_KNIFE.get());
            entries.addAfter(vectorwing.farmersdelight.common.registry.ModBlocks.WARPED_CABINET.get(),
                    ModBlocks.PREAM_CABINET.get());
        });
    }

    protected static ResourceKey<CreativeModeTab> getKey(Supplier<CreativeModeTab> tab) {
        return BuiltInRegistries.CREATIVE_MODE_TAB.getResourceKey(tab.get()).get();
    }
}
