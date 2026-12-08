package net.lyof.phantasm.world.feature;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.feature.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModFeatures {
    public static void register() {
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("crystal_spike"), CrystalSpikeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("single_block"), SingleBlockFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("shattered_tower"), ShatteredTowerStructure.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("oblivine"), OblivineFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("dralgae"), DralgaeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("huge_dralgae"), HugeDralgaeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("spike"), SpikeFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("choral"), ChoralFeature.INSTANCE);
        Registry.register(BuiltInRegistries.FEATURE, Phantasm.makeID("ceiling_spike"), CeilingSpikeFeature.INSTANCE);
    }
}
