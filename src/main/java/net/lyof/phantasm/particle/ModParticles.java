package net.lyof.phantasm.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.lyof.phantasm.Phantasm;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModParticles {
    public static void register() {}

    public static final SimpleParticleType ZZZ = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Phantasm.MOD.makeID("zzz"),
            FabricParticleTypes.simple());
}
