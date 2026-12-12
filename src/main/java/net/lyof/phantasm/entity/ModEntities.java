package net.lyof.phantasm.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.lcc.sollib.api.common.registry.holder.EntityHolder;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.entity.custom.*;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.List;

public class ModEntities {
    public static void register() {
        EntityDataSerializers.registerSerializer(TRACKED_IDENTIFIER);
    }


    public static final EntityHolder CRYSTIE = Phantasm.MOD.register(EntityHolder.class,
            "crystie", () -> FabricEntityTypeBuilder.create(MobCategory.MONSTER, CrystieEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5f, 0.5f)).build())
            .withAttributes(CrystieEntity::createAttributes)
            .withSpawn(List.of(), List.of(ModTags.Biomes.DREAMING_DEN), MobCategory.MONSTER, 10, 2, 4);

    public static final EntityHolder BEHEMOTH = Phantasm.MOD.register(EntityHolder.class,
            "behemoth", () -> FabricEntityTypeBuilder.create(MobCategory.MONSTER, BehemothEntity::new)
                    .dimensions(EntityDimensions.scalable(1f, 2f)).build())
            .withAttributes(BehemothEntity::createAttributes)
            .withSpawn(List.of(), List.of(ModTags.Biomes.DREAMING_DEN), MobCategory.MONSTER, 7, 1, 1)
            .withSpawnRestrictions(SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BehemothEntity::checkMobSpawnRules);

    public static final EntityHolder POLYPPIE = Phantasm.MOD.register(EntityHolder.class,
            "polyppie", () -> FabricEntityTypeBuilder.create(MobCategory.MISC, PolyppieEntity::new)
                    .dimensions(EntityDimensions.fixed(0.7f, 0.6f)).build())
            .withAttributes(PolyppieEntity::createAttributes);

    public static final EntityHolder SOUR_SLUDGE = Phantasm.MOD.register(EntityHolder.class,
            "sour_sludge", () ->  FabricEntityTypeBuilder.create(MobCategory.MONSTER, SourSludgeEntity::new)
                    .dimensions(EntityDimensions.scalable(2.04f, 2.04f)).build())
            .withAttributes(SourSludgeEntity::createAttributes)
            .withSpawn(List.of(), List.of(ModTags.Biomes.ACIDBURNT_ABYSSES), MobCategory.MONSTER, 10, 4, 6)
            .withSpawnRestrictions(SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);

    public static final EntityHolder CHORAL_ARROW = Phantasm.MOD.register(EntityHolder.class,
            "choral_arrow", () -> FabricEntityTypeBuilder.create(MobCategory.MISC, ChoralArrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5f, 0.5f)).trackRangeChunks(4).trackedUpdateRate(20).build());


    public static final EntityDataSerializer<ResourceLocation> TRACKED_IDENTIFIER = EntityDataSerializer.simple(FriendlyByteBuf::writeResourceLocation, FriendlyByteBuf::readResourceLocation);
}
