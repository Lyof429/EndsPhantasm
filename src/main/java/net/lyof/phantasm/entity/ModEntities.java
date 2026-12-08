package net.lyof.phantasm.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.entity.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static void register() {
        EntityDataSerializers.registerSerializer(TRACKED_IDENTIFIER);

        FabricDefaultAttributeRegistry.register(CRYSTIE, CrystieEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BEHEMOTH, BehemothEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(POLYPPIE, PolyppieEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SOUR_SLUDGE, SourSludgeEntity.createAttributes());
    }


    public static final EntityType<CrystieEntity> CRYSTIE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Phantasm.MOD.makeID("crystie"), FabricEntityTypeBuilder.create(MobCategory.MONSTER, CrystieEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5f, 0.5f)).build());

    public static final EntityType<BehemothEntity> BEHEMOTH = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Phantasm.MOD.makeID("behemoth"), FabricEntityTypeBuilder.create(MobCategory.MONSTER, BehemothEntity::new)
                    .dimensions(EntityDimensions.scalable(1f, 2f)).build());

    public static final EntityType<PolyppieEntity> POLYPPIE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Phantasm.MOD.makeID("polyppie"), FabricEntityTypeBuilder.create(MobCategory.MISC, PolyppieEntity::new)
                    .dimensions(EntityDimensions.fixed(0.7f, 0.6f)).build());

    public static final EntityType<SourSludgeEntity> SOUR_SLUDGE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Phantasm.MOD.makeID("sour_sludge"), FabricEntityTypeBuilder.create(MobCategory.MONSTER, SourSludgeEntity::new)
                    .dimensions(EntityDimensions.scalable(2.04f, 2.04f)).build());

    public static final EntityType<ChoralArrowEntity> CHORAL_ARROW = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Phantasm.MOD.makeID("choral_arrow"), FabricEntityTypeBuilder.create(MobCategory.MISC, ChoralArrowEntity::new)
                    .dimensions(EntityDimensions.fixed(0.5f, 0.5f)).trackRangeChunks(4).trackedUpdateRate(20).build());


    public static final EntityDataSerializer<ResourceLocation> TRACKED_IDENTIFIER = EntityDataSerializer.simple(FriendlyByteBuf::writeResourceLocation, FriendlyByteBuf::readResourceLocation);
}
