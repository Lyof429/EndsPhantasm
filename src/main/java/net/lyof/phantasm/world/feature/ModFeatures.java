package net.lyof.phantasm.world.feature;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.feature.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModFeatures {
    public static void register() {
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("crystal_spike"), CrystalSpikeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("single_block"), SingleBlockFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("shattered_tower"), ShatteredTowerStructure.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("oblivine"), OblivineFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("dralgae"), DralgaeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("huge_dralgae"), HugeDralgaeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("spike"), SpikeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("choral"), ChoralFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.MOD.makeID("ceiling_spike"), CeilingSpikeFeature.INSTANCE);
    }
}
