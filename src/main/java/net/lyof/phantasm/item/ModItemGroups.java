package net.lyof.phantasm.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class ModItemGroups {
    public static final CreativeModeTab PHANTASM = register(Phantasm.MOD_ID,
            FabricItemGroup.builder().title(Component.translatable("itemgroup.phantasm"))
                    .icon(() -> new ItemStack(ModBlocks.FALLEN_STAR.get()))
                    .displayItems((context, entries) -> {
                        if (false) return;

                        entries.accept(ModBlocks.FALLEN_STAR.get());

                        entries.accept(ModBlocks.VIVID_NIHILIUM.get());
                        entries.accept(ModBlocks.VIVID_NIHILIS.get());
                        entries.accept(ModBlocks.TALL_VIVID_NIHILIS.get());

                        entries.accept(ModBlocks.STARFLOWER.get());

                        entries.accept(ModBlocks.PREAM_SAPLING.get());
                        entries.accept(ModBlocks.PREAM_LEAVES.get());
                        entries.accept(ModBlocks.HANGING_PREAM_LEAVES.get());

                        ModBlocks.PREAM.addToBuildingTab((a, b) -> entries.accept(b));
                        ModBlocks.PREAM.addToFunctionalTab((a, b) -> entries.accept(b));

                        if (ModBlocks.PREAM_CABINET != null)
                            entries.accept(ModBlocks.PREAM_CABINET.get());

                        entries.accept(ModItems.PREAM_BERRY.get());

                        entries.accept(ModBlocks.OBLIVION.get());
                        entries.accept(ModBlocks.OBLIVINE.get());
                        entries.accept(ModBlocks.CRYSTALILY.get());

                        entries.accept(ModItems.OBLIFRUIT.get());

                        entries.accept(ModItems.CHORUS_FRUIT_SALAD.get());

                        entries.accept(ModBlocks.PURPUR_LAMP.get());
                        entries.accept(ModBlocks.PURPUR_WALL.get());

                        entries.accept(ModBlocks.RAW_PURPUR.get());
                        entries.accept(ModBlocks.RAW_PURPUR_COAL_ORE.get());
                        entries.accept(ModBlocks.RAW_PURPUR_BRICKS.get());
                        entries.accept(ModBlocks.RAW_PURPUR_PILLAR.get());
                        entries.accept(ModBlocks.RAW_PURPUR_TILES.get());
                        entries.accept(ModBlocks.RAW_PURPUR_BRICKS.getStairs().get());
                        entries.accept(ModBlocks.RAW_PURPUR_BRICKS.getSlab().get());
                        entries.accept(ModBlocks.RAW_PURPUR_BRICKS.getWall().get());

                        entries.accept(ModBlocks.CRYSTAL_SHARD.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_SHARD.get());

                        entries.accept(ModBlocks.CRYSTAL_BLOCK.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_BLOCK.get());

                        entries.accept(ModItems.CRYSTALLINE_SWORD.get());
                        entries.accept(ModItems.CRYSTALLINE_SHOVEL.get());
                        entries.accept(ModItems.CRYSTALLINE_PICKAXE.get());
                        entries.accept(ModItems.CRYSTALLINE_AXE.get());
                        entries.accept(ModItems.CRYSTALLINE_HOE.get());
                        if (ModItems.CRYSTALLINE_KNIFE != null)
                            entries.accept(ModItems.CRYSTALLINE_KNIFE.get());

                        entries.accept(ModBlocks.CRYSTAL_TILES.get());
                        entries.accept(ModBlocks.CRYSTAL_PILLAR.get());
                        entries.accept(ModBlocks.CRYSTAL_TILES.getStairs().get());
                        entries.accept(ModBlocks.CRYSTAL_TILES.getSlab().get());

                        entries.accept(ModBlocks.VOID_CRYSTAL_TILES.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_PILLAR.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_TILES.getStairs().get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_TILES.getSlab().get());

                        entries.accept(ModBlocks.CRYSTAL_GLASS.get());
                        entries.accept(ModBlocks.CRYSTAL_GLASS_PANE.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_GLASS.get());
                        entries.accept(ModBlocks.VOID_CRYSTAL_GLASS_PANE.get());

                        entries.accept(ModBlocks.DELAYER.get());
                        entries.accept(ModBlocks.SPLITTER.get());

                        entries.accept(ModItems.BEHEMOTH_MEAT.get());
                        entries.accept(ModItems.BEHEMOTH_STEAK.get());


                        entries.accept(ModBlocks.ACIDIC_NIHILIUM.get());
                        entries.accept(ModBlocks.ACIDIC_NIHILIS.get());
                        entries.accept(ModBlocks.TALL_ACIDIC_NIHILIS.get());
                        entries.accept(ModBlocks.DRAGON_MINT.get());

                        entries.accept(ModBlocks.DRALGAE.get());
                        entries.accept(ModBlocks.POMB.get());
                        entries.accept(ModItems.POMB_SLICE.get());
                        entries.accept(ModItems.POP_ROCK_CANDY.get());

                        entries.accept(ModBlocks.ACIDIC_MASS.get());

                        entries.accept(ModBlocks.CIRITE.get());
                        entries.accept(ModBlocks.CIRITE_IRON_ORE.get());
                        entries.accept(ModBlocks.CIRITE_BRICKS.get());
                        entries.accept(ModBlocks.CIRITE_PILLAR.get());
                        entries.accept(ModBlocks.CIRITE_BRICKS.getStairs().get());
                        entries.accept(ModBlocks.CIRITE_BRICKS.getSlab().get());
                        entries.accept(ModBlocks.CIRITE_BRICKS.getWall().get());
                        entries.accept(ModBlocks.CHISELED_CIRITE.get());

                        entries.accept(ModBlocks.CHORAL_BLOCK.get());
                        entries.accept(ModBlocks.CHORAL_FAN.get());
                        entries.accept(ModBlocks.DORMANT_POLYPPIE.get());
                        entries.accept(ModBlocks.SUBWOOFER_BLOCK.get());

                        entries.accept(ModItems.CHORAL_ARROW.get());

                        entries.accept(ModItems.MUSIC_DISC_ABRUPTION.get());


                        entries.accept(ModBlocks.POLISHED_OBSIDIAN.get());
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICKS.get());
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_PILLAR.get());
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getStairs().get());
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get());
                        entries.accept(ModBlocks.CHISELED_OBSIDIAN.get());

                        entries.accept(ModBlocks.CHALLENGE_RUNE.get());
                        entries.accept(ModItems.SHATTERED_PENDANT.get());

                        entries.accept(ModItems.EGGS_NIHILO.get());


                        entries.accept(ModItems.CRYSTIE_SPAWN_EGG.get());
                        entries.accept(ModItems.BEHEMOTH_SPAWN_EGG.get());
                        entries.accept(ModItems.POLYPPIE_SPAWN_EGG.get());
                        entries.accept(ModItems.SOUR_SLUDGE_SPAWN_EGG.get());
                    })
                    .build());


    public static CreativeModeTab register(String id, CreativeModeTab tab) {
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Phantasm.MOD.makeID(id), tab);
    }

    @SuppressWarnings("all")
    public static void register() {
        if (false) return;
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
            entries.addAfter(Items.BEETROOT, ModItems.PREAM_BERRY.get());
            entries.addAfter(ModItems.PREAM_BERRY.get(), ModItems.OBLIFRUIT.get());
            entries.addAfter(ModItems.OBLIFRUIT.get(), ModItems.CHORUS_FRUIT_SALAD.get());

            entries.addAfter(Items.COOKED_RABBIT, ModItems.BEHEMOTH_MEAT.get());
            entries.addAfter(ModItems.BEHEMOTH_MEAT.get(), ModItems.BEHEMOTH_STEAK.get());

            entries.addAfter(ModItems.CHORUS_FRUIT_SALAD.get(), ModItems.POMB_SLICE.get());
            entries.addAfter(ModItems.POMB_SLICE.get(), ModItems.POP_ROCK_CANDY.get());

            entries.addAfter(Items.PUMPKIN_PIE, ModItems.EGGS_NIHILO.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.addAfter(Items.FLOWERING_AZALEA_LEAVES, ModBlocks.PREAM_LEAVES.get());
            entries.addAfter(Items.FLOWERING_AZALEA, ModBlocks.PREAM_SAPLING.get());
            entries.addAfter(ModBlocks.PREAM_LEAVES.get(), ModBlocks.HANGING_PREAM_LEAVES.get());

            entries.addAfter(Items.END_STONE, ModBlocks.VIVID_NIHILIUM.get());
            entries.addAfter(ModBlocks.VIVID_NIHILIUM.get(), ModBlocks.ACIDIC_NIHILIUM.get());
            entries.addAfter(ModBlocks.ACIDIC_NIHILIUM.get(), ModBlocks.ACIDIC_MASS.get());
            entries.addAfter(ModBlocks.ACIDIC_MASS.get(), ModBlocks.RAW_PURPUR.get());
            entries.addAfter(ModBlocks.RAW_PURPUR.get(), ModBlocks.CIRITE.get());

            entries.addAfter(Items.CHORUS_FLOWER, ModBlocks.VIVID_NIHILIS.get());
            entries.addAfter(ModBlocks.VIVID_NIHILIS.get(), ModBlocks.TALL_VIVID_NIHILIS.get());
            entries.addAfter(ModBlocks.TALL_VIVID_NIHILIS.get(), ModBlocks.STARFLOWER.get());
            entries.addAfter(ModBlocks.STARFLOWER.get(), ModBlocks.OBLIVION.get());
            entries.addAfter(ModBlocks.OBLIVION.get(), ModBlocks.OBLIVINE.get());
            entries.addAfter(ModBlocks.OBLIVINE.get(), ModBlocks.CRYSTALILY.get());
            entries.addAfter(ModBlocks.CRYSTALILY.get(), ModBlocks.ACIDIC_NIHILIS.get());
            entries.addAfter(ModBlocks.ACIDIC_NIHILIS.get(), ModBlocks.TALL_ACIDIC_NIHILIS.get());
            entries.addAfter(ModBlocks.TALL_ACIDIC_NIHILIS.get(), ModBlocks.DRAGON_MINT.get());

            entries.addAfter(Items.DEEPSLATE_COAL_ORE, ModBlocks.RAW_PURPUR_COAL_ORE.get());
            entries.addAfter(Blocks.DEEPSLATE_IRON_ORE, ModBlocks.CIRITE_IRON_ORE.get());

            entries.addAfter(Blocks.GLOWSTONE, ModBlocks.FALLEN_STAR.get());

            entries.addAfter(Blocks.AMETHYST_CLUSTER, ModBlocks.CRYSTAL_SHARD.get());
            entries.addAfter(ModBlocks.CRYSTAL_SHARD.get(), ModBlocks.VOID_CRYSTAL_SHARD.get());

            entries.addAfter(ModBlocks.DRAGON_MINT.get(), ModBlocks.DRALGAE.get());
            entries.addAfter(ModBlocks.DRALGAE.get(), ModBlocks.POMB.get());

            entries.addAfter(Blocks.HORN_CORAL_BLOCK, ModBlocks.CHORAL_BLOCK.get());
            entries.addAfter(Blocks.HORN_CORAL_WALL_FAN, ModBlocks.CHORAL_FAN.get());
            entries.addAfter(ModBlocks.CHORAL_FAN.get(), ModBlocks.DORMANT_POLYPPIE.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            ModBlocks.PREAM.addToBuildingTab(entries::addAfter);

            entries.addAfter(Blocks.PURPUR_PILLAR, ModBlocks.PURPUR_LAMP.get());

            entries.addAfter(Blocks.PURPUR_SLAB, ModBlocks.PURPUR_WALL.get());
            entries.addAfter(ModBlocks.PURPUR_WALL.get(), ModBlocks.RAW_PURPUR.get());
            entries.addAfter(ModBlocks.RAW_PURPUR.get(), ModBlocks.RAW_PURPUR_BRICKS.get());
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICKS.get(), ModBlocks.RAW_PURPUR_PILLAR.get());
            entries.addAfter(ModBlocks.RAW_PURPUR_PILLAR.get(), ModBlocks.RAW_PURPUR_TILES.get());
            entries.addAfter(ModBlocks.RAW_PURPUR_TILES.get(), ModBlocks.RAW_PURPUR_BRICKS.getStairs().get());
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICKS.getStairs().get(), ModBlocks.RAW_PURPUR_BRICKS.getSlab().get());
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICKS.getSlab().get(), ModBlocks.RAW_PURPUR_BRICKS.getWall().get());

            entries.addAfter(ModBlocks.RAW_PURPUR_BRICKS.getWall().get(), ModBlocks.CIRITE.get());
            entries.addAfter(ModBlocks.CIRITE.get(), ModBlocks.CIRITE_BRICKS.get());
            entries.addAfter(ModBlocks.CIRITE_BRICKS.get(), ModBlocks.CIRITE_PILLAR.get());
            entries.addAfter(ModBlocks.CIRITE_PILLAR.get(), ModBlocks.CIRITE_BRICKS.getStairs().get());
            entries.addAfter(ModBlocks.CIRITE_BRICKS.getStairs().get(), ModBlocks.CIRITE_BRICKS.getSlab().get());
            entries.addAfter(ModBlocks.CIRITE_BRICKS.getSlab().get(), ModBlocks.CIRITE_BRICKS.getWall().get());
            entries.addAfter(ModBlocks.CIRITE_BRICKS.getWall().get(), ModBlocks.CHISELED_CIRITE.get());

            entries.addAfter(ModBlocks.CHISELED_CIRITE.get(), Blocks.OBSIDIAN);
            entries.addAfter(Blocks.OBSIDIAN, ModBlocks.POLISHED_OBSIDIAN.get());
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN.get(), ModBlocks.POLISHED_OBSIDIAN_BRICKS.get());
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICKS.get(), ModBlocks.POLISHED_OBSIDIAN_PILLAR.get());
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_PILLAR.get(), ModBlocks.POLISHED_OBSIDIAN_BRICKS.getStairs().get());
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getStairs().get(), ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get());
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get(), ModBlocks.CHISELED_OBSIDIAN.get());

            entries.accept(ModBlocks.CRYSTAL_BLOCK.get());
            entries.accept(ModBlocks.CRYSTAL_TILES.get());
            entries.accept(ModBlocks.CRYSTAL_PILLAR.get());
            entries.accept(ModBlocks.CRYSTAL_TILES.getStairs().get());
            entries.accept(ModBlocks.CRYSTAL_TILES.getSlab().get());

            entries.accept(ModBlocks.VOID_CRYSTAL_BLOCK.get());
            entries.accept(ModBlocks.VOID_CRYSTAL_TILES.get());
            entries.accept(ModBlocks.VOID_CRYSTAL_PILLAR.get());
            entries.accept(ModBlocks.VOID_CRYSTAL_TILES.getStairs().get());
            entries.accept(ModBlocks.VOID_CRYSTAL_TILES.getSlab().get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
            ModBlocks.PREAM.addToFunctionalTab(entries::addAfter);

            entries.addAfter(Items.JUKEBOX, ModBlocks.SUBWOOFER_BLOCK.get());
            entries.addAfter(ModBlocks.SUBWOOFER_BLOCK.get(), ModBlocks.DORMANT_POLYPPIE.get());

            entries.addAfter(Items.ENDER_EYE, ModBlocks.CHALLENGE_RUNE.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(entries -> {
            entries.addAfter(Items.NOTE_BLOCK, ModBlocks.SUBWOOFER_BLOCK.get());

            entries.addAfter(Items.COMPARATOR, ModBlocks.DELAYER.get());
            entries.addAfter(ModBlocks.DELAYER.get(), ModBlocks.SPLITTER.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(entries -> {
            entries.addAfter(Items.PINK_STAINED_GLASS, ModBlocks.CRYSTAL_GLASS.get());
            entries.addAfter(ModBlocks.CRYSTAL_GLASS.get(), ModBlocks.VOID_CRYSTAL_GLASS.get());
            entries.addAfter(Items.PINK_STAINED_GLASS_PANE, ModBlocks.CRYSTAL_GLASS_PANE.get());
            entries.addAfter(ModBlocks.CRYSTAL_GLASS_PANE.get(), ModBlocks.VOID_CRYSTAL_GLASS_PANE.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.addAfter(Items.IRON_HOE, ModItems.CRYSTALLINE_SHOVEL.get());
            entries.addAfter(ModItems.CRYSTALLINE_SHOVEL.get(), ModItems.CRYSTALLINE_PICKAXE.get());
            entries.addAfter(ModItems.CRYSTALLINE_PICKAXE.get(), ModItems.CRYSTALLINE_AXE.get());
            entries.addAfter(ModItems.CRYSTALLINE_AXE.get(), ModItems.CRYSTALLINE_HOE.get());

            entries.accept(ModItems.SHATTERED_PENDANT.get());

            entries.addAfter(Items.MUSIC_DISC_RELIC, ModItems.MUSIC_DISC_ABRUPTION.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.addAfter(Items.IRON_SWORD, ModItems.CRYSTALLINE_SWORD.get());
            entries.addAfter(Items.IRON_AXE, ModItems.CRYSTALLINE_AXE.get());

            entries.addAfter(Items.SPECTRAL_ARROW, ModItems.CHORAL_ARROW.get());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.addAfter(Items.CREEPER_SPAWN_EGG, ModItems.CRYSTIE_SPAWN_EGG.get());
            entries.addAfter(Items.BEE_SPAWN_EGG, ModItems.BEHEMOTH_SPAWN_EGG.get());
            entries.addAfter(Items.POLAR_BEAR_SPAWN_EGG, ModItems.POLYPPIE_SPAWN_EGG.get());
            entries.addAfter(Items.SNOW_GOLEM_SPAWN_EGG, ModItems.SOUR_SLUDGE_SPAWN_EGG.get());
        });
    }
}
