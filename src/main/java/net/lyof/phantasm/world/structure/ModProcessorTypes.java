package net.lyof.phantasm.world.structure;

import com.mojang.serialization.Codec;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.world.structure.processor.RandomReplaceStructureProcessor;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

public class ModProcessorTypes {
    public static void register() {}

    private static <T extends StructureProcessor> StructureProcessorType<T> register(String name, Codec<T> codec) {
        return Registry.register(BuiltInRegistries.STRUCTURE_PROCESSOR, Phantasm.MOD.makeID(name), () -> codec);
    }


    public static final StructureProcessorType<RandomReplaceStructureProcessor> RANDOM_REPLACE = register("random_replace",
            RandomReplaceStructureProcessor.CODEC);
}
