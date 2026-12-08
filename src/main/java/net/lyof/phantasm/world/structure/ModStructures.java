package net.lyof.phantasm.world.structure;

import com.mojang.serialization.Codec;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.structure.custom.EndRuinStructure;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class ModStructures {
    public static void register() {}

    private static <S extends Structure, T extends StructureType<S>> StructureType<S> register(String name, Codec<S> codec) {
        return Registry.register(BuiltInRegistries.STRUCTURE_TYPE, Phantasm.MOD.makeID(name), () -> codec);
    }


    public static final StructureType<EndRuinStructure> END_RUIN = register("end_ruin",
            EndRuinStructure.CODEC);
}
