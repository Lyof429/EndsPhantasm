package net.lyof.phantasm.setup.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.lcc.sollib.core.Identifier;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.world.biome.ModBiomes;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;

import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public static class BiomeCriterion extends AbstractCriterionTriggerInstance {
        public ResourceKey<Biome> biome;

        private BiomeCriterion(ResourceKey<Biome> biome, int min, int max) {
            super(Identifier.of("minecraft", "location"),
                    ContextAwarePredicate.create(LocationCheck.checkLocation(
                            LocationPredicate.Builder.location().setBiome(biome).setY(MinMaxBounds.Doubles.between(min, max))).build()));
        }

        public static BiomeCriterion of(ResourceKey<Biome> biome) {
            return BiomeCriterion.of(biome, 0, 256);
        }

        public static BiomeCriterion of(ResourceKey<Biome> biome, int min, int max) {
            return new BiomeCriterion(biome, min, max);
        }
    }

    public static final ResourceLocation SYNTHETIC_CHALLENGE = Phantasm.MOD.makeID("/challenge");


    public ModAdvancementProvider(FabricDataOutput output) {
        super(output);
    }

    protected static final String BASE = "advancement.phantasm.";
    protected static final String DESC = ".desc";

    @Override
    public void generateAdvancement(Consumer<Advancement> consumer) {
        Advancement DREAMING_DEN = Advancement.Builder.advancement()
                .display(ModBlocks.VIVID_NIHILIUM.get(),
                        Component.translatable(BASE + "find_dreaming_den"),
                        Component.translatable(BASE + "find_dreaming_den" + DESC),
                        null,
                        FrameType.TASK,
                        true, true, false)
                .addCriterion("is_dreaming_den", BiomeCriterion.of(ModBiomes.DREAMING_DEN, 50, 256))
                .rewards(AdvancementRewards.EMPTY).build(Phantasm.MOD.makeID("find_dreaming_den"));
                //.build(consumer, "phantasm:find_dreaming_den")

        Advancement CRYSTAL_SHARD = Advancement.Builder.advancement()
                .display(ModBlocks.CRYSTAL_SHARD.get(),
                        Component.translatable(BASE + "get_crystal"),
                        Component.translatable(BASE + "get_crystal" + DESC),
                        null,
                        FrameType.TASK,
                        true, true, false)
                .addCriterion("has_crystal", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.CRYSTAL_SHARD.get()))
                .rewards(AdvancementRewards.EMPTY)
                .parent(DREAMING_DEN)
                .save(consumer, "phantasm:get_crystal");

        Advancement UNDERISLAND = Advancement.Builder.advancement()
                .display(ModBlocks.OBLIVION.get(),
                        Component.translatable(BASE + "find_underisland"),
                        Component.translatable(BASE + "find_underisland" + DESC),
                        null,
                        FrameType.GOAL,
                        true, true, false)
                .addCriterion("is_underisland", BiomeCriterion.of(ModBiomes.DREAMING_DEN, 0, 29))
                .rewards(AdvancementRewards.EMPTY)
                .parent(DREAMING_DEN)
                .save(consumer, "phantasm:find_underisland");

        Advancement CRYSTAL_TOOLS = Advancement.Builder.advancement()
                .display(ModItems.CRYSTALLINE_PICKAXE.get(),
                        Component.translatable(BASE + "get_crystal_tools"),
                        Component.translatable(BASE + "get_crystal_tools" + DESC),
                        null,
                        FrameType.CHALLENGE,
                        true, true, false)
                .addCriterion("has_crystal_tool",
                        InventoryChangeTrigger.TriggerInstance.hasItems(
                                ModItems.CRYSTALLINE_AXE.get(),
                                ModItems.CRYSTALLINE_SWORD.get(),
                                ModItems.CRYSTALLINE_PICKAXE.get(),
                                ModItems.CRYSTALLINE_HOE.get(),
                                ModItems.CRYSTALLINE_SHOVEL.get()))
                .rewards(AdvancementRewards.Builder.experience(100))
                .parent(CRYSTAL_SHARD)
                .save(consumer, "phantasm:get_crystal_tools");

        Advancement ACIDBURNT_ABYSSES = Advancement.Builder.advancement()
                .display(ModBlocks.ACIDIC_NIHILIUM.get(),
                        Component.translatable(BASE + "find_acidburnt_abysses"),
                        Component.translatable(BASE + "find_acidburnt_abysses" + DESC),
                        null,
                        FrameType.TASK,
                        true, true, false)
                .addCriterion("is_acidburnt_abysses", BiomeCriterion.of(ModBiomes.ACIDBURNT_ABYSSES, 50, 256))
                .rewards(AdvancementRewards.EMPTY).build(Phantasm.MOD.makeID("find_acidburnt_abysses"));
                //.build(consumer, "phantasm:find_acidburnt_abysses");

        Advancement SOUR_SLUDGE = Advancement.Builder.advancement()
                .display(ModBlocks.ACIDIC_MASS.get(),
                        Component.translatable(BASE + "kill_sour_sludge"),
                        Component.translatable(BASE + "kill_sour_sludge" + DESC),
                        null,
                        FrameType.TASK,
                        true, true, false)
                .addCriterion("killed_sour_sludge", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.SOUR_SLUDGE.get()),
                        DamageSourcePredicate.ANY
                ))
                .rewards(AdvancementRewards.EMPTY)
                .parent(ACIDBURNT_ABYSSES)
                .save(consumer, "phantasm:kill_sour_sludge");

        Advancement CHORAL_RIFF = Advancement.Builder.advancement()
                .display(ModBlocks.CHORAL_BLOCK.get(),
                        Component.translatable(BASE + "find_choral_riff"),
                        Component.translatable(BASE + "find_choral_riff" + DESC),
                        null,
                        FrameType.GOAL,
                        true, true, false)
                .addCriterion("is_choral_riff", BiomeCriterion.of(ModBiomes.ACIDBURNT_ABYSSES, 0, 29))
                .rewards(AdvancementRewards.EMPTY)
                .parent(ACIDBURNT_ABYSSES)
                .save(consumer, "phantasm:find_choral_riff");

        Advancement CHORAL_ARROW = Advancement.Builder.advancement()
                .display(ModItems.CHORAL_ARROW.get(),
                        Component.translatable(BASE + "use_choral_arrow"),
                        Component.translatable(BASE + "use_choral_arrow" + DESC),
                        null,
                        FrameType.TASK,
                        true, true, false)
                .addCriterion("shot_choral_arrow", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.ANY,
                        DamageSourcePredicate.Builder.damageType()
                                .direct(EntityPredicate.Builder.entity().of(ModEntities.CHORAL_ARROW.get()))
                ))
                .rewards(AdvancementRewards.EMPTY)
                .parent(CHORAL_RIFF)
                .save(consumer, "phantasm:use_choral_arrow");

        Advancement DORMANT_POLYPPIE = Advancement.Builder.advancement()
                .display(ModBlocks.DORMANT_POLYPPIE.get(),
                        Component.translatable(BASE + "get_dormant_polyppie"),
                        Component.translatable(BASE + "get_dormant_polyppie" + DESC),
                        null,
                        FrameType.GOAL,
                        true, true, false)
                .addCriterion("has_dormant_polyppie", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.DORMANT_POLYPPIE.get()))
                .rewards(AdvancementRewards.EMPTY)
                .parent(CHORAL_RIFF)
                .save(consumer, "phantasm:get_dormant_polyppie");

        Advancement CHALLENGE = Advancement.Builder.advancement()
                .display(ModBlocks.CHALLENGE_RUNE.get(),
                        Component.translatable(BASE + "beat_challenge"),
                        Component.translatable(BASE + "beat_challenge" + DESC),
                        null,
                        FrameType.CHALLENGE,
                        true, true, false)
                .addCriterion("beat_challenge", LootTableTrigger.TriggerInstance.lootTableUsed(SYNTHETIC_CHALLENGE))
                .rewards(AdvancementRewards.Builder.experience(50))
                .build(Phantasm.MOD.makeID("beat_challenge"));
    }
}
