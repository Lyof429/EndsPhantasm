package net.lyof.phantasm.block;

import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.entity.ChallengeRuneBlockEntity;
import net.lyof.phantasm.block.entity.DormantPolyppieBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static void register() {}

    public static <T extends BlockEntityType<?>> T register(String name, T blockEntityType) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Phantasm.MOD.makeID(name), blockEntityType);
    }

    public static final BlockEntityType<ChallengeRuneBlockEntity> CHALLENGE_RUNE = register("challenge_rune",
            BlockEntityType.Builder.of(ChallengeRuneBlockEntity::new, ModBlocks.CHALLENGE_RUNE.get()).build(null));

    public static final BlockEntityType<DormantPolyppieBlockEntity> DORMANT_POLYPPIE = register("dormant_polyppie",
            BlockEntityType.Builder.of(DormantPolyppieBlockEntity::new, ModBlocks.DORMANT_POLYPPIE.get()).build(null));
}
