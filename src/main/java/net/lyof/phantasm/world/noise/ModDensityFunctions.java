package net.lyof.phantasm.world.noise;

import com.mojang.serialization.Codec;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.noise.custom.CenterDensityFunction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModDensityFunctions {
    public static void register() {}

    public static final Codec<CenterDensityFunction> CENTER = Registry.register(BuiltInRegistries.DENSITY_FUNCTION_TYPE,
            Phantasm.MOD.makeID("center"), CenterDensityFunction.CODEC);
}