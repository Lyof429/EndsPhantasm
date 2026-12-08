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
                    .icon(() -> new ItemStack(ModBlocks.FALLEN_STAR))
                    .displayItems((context, entries) -> {
                        if (false) return;

                        entries.accept(ModBlocks.FALLEN_STAR);

                        entries.accept(ModBlocks.VIVID_NIHILIUM);
                        entries.accept(ModBlocks.VIVID_NIHILIS);
                        entries.accept(ModBlocks.TALL_VIVID_NIHILIS);

                        entries.accept(ModBlocks.STARFLOWER);

                        entries.accept(ModBlocks.PREAM_SAPLING);
                        entries.accept(ModBlocks.PREAM_LEAVES);
                        entries.accept(ModBlocks.HANGING_PREAM_LEAVES);

                        entries.accept(ModBlocks.PREAM_LOG);
                        entries.accept(ModBlocks.PREAM_WOOD);
                        entries.accept(ModBlocks.STRIPPED_PREAM_LOG);
                        entries.accept(ModBlocks.STRIPPED_PREAM_WOOD);

                        entries.accept(ModBlocks.PREAM_PLANKS);
                        entries.accept(ModBlocks.PREAM_STAIRS);
                        entries.accept(ModBlocks.PREAM_SLAB);
                        entries.accept(ModBlocks.PREAM_DOOR);
                        entries.accept(ModBlocks.PREAM_TRAPDOOR);
                        entries.accept(ModBlocks.PREAM_FENCE);
                        entries.accept(ModBlocks.PREAM_FENCE_GATE);

                        entries.accept(ModBlocks.PREAM_PRESSURE_PLATE);
                        entries.accept(ModBlocks.PREAM_BUTTON);
                        entries.accept(ModItems.PREAM_SIGN);
                        entries.accept(ModItems.PREAM_HANGING_SIGN);

                        if (ModBlocks.PREAM_CABINET != null)
                            entries.accept(ModBlocks.PREAM_CABINET);

                        entries.accept(ModItems.PREAM_BERRY);

                        entries.accept(ModBlocks.OBLIVION);
                        entries.accept(ModBlocks.OBLIVINE);
                        entries.accept(ModBlocks.CRYSTALILY);

                        entries.accept(ModItems.OBLIFRUIT);

                        entries.accept(ModItems.CHORUS_FRUIT_SALAD);

                        entries.accept(ModBlocks.PURPUR_LAMP);
                        entries.accept(ModBlocks.PURPUR_WALL);

                        entries.accept(ModBlocks.RAW_PURPUR);
                        entries.accept(ModBlocks.RAW_PURPUR_COAL_ORE);
                        entries.accept(ModBlocks.RAW_PURPUR_BRICKS);
                        entries.accept(ModBlocks.RAW_PURPUR_PILLAR);
                        entries.accept(ModBlocks.RAW_PURPUR_TILES);
                        entries.accept(ModBlocks.RAW_PURPUR_BRICK_STAIRS);
                        entries.accept(ModBlocks.RAW_PURPUR_BRICK_SLAB);
                        entries.accept(ModBlocks.RAW_PURPUR_BRICK_WALL);

                        entries.accept(ModBlocks.CRYSTAL_SHARD);
                        entries.accept(ModBlocks.VOID_CRYSTAL_SHARD);

                        entries.accept(ModBlocks.CRYSTAL_BLOCK);
                        entries.accept(ModBlocks.VOID_CRYSTAL_BLOCK);

                        entries.accept(ModItems.CRYSTALLINE_SWORD);
                        entries.accept(ModItems.CRYSTALLINE_SHOVEL);
                        entries.accept(ModItems.CRYSTALLINE_PICKAXE);
                        entries.accept(ModItems.CRYSTALLINE_AXE);
                        entries.accept(ModItems.CRYSTALLINE_HOE);
                        if (ModItems.CRYSTALLINE_KNIFE != null)
                            entries.accept(ModItems.CRYSTALLINE_KNIFE);

                        entries.accept(ModBlocks.CRYSTAL_TILES);
                        entries.accept(ModBlocks.CRYSTAL_PILLAR);
                        entries.accept(ModBlocks.CRYSTAL_TILE_STAIRS);
                        entries.accept(ModBlocks.CRYSTAL_TILE_SLAB);

                        entries.accept(ModBlocks.VOID_CRYSTAL_TILES);
                        entries.accept(ModBlocks.VOID_CRYSTAL_PILLAR);
                        entries.accept(ModBlocks.VOID_CRYSTAL_TILE_STAIRS);
                        entries.accept(ModBlocks.VOID_CRYSTAL_TILE_SLAB);

                        entries.accept(ModBlocks.CRYSTAL_GLASS);
                        entries.accept(ModBlocks.CRYSTAL_GLASS_PANE);
                        entries.accept(ModBlocks.VOID_CRYSTAL_GLASS);
                        entries.accept(ModBlocks.VOID_CRYSTAL_GLASS_PANE);

                        entries.accept(ModBlocks.DELAYER);
                        entries.accept(ModBlocks.SPLITTER);

                        entries.accept(ModItems.BEHEMOTH_MEAT);
                        entries.accept(ModItems.BEHEMOTH_STEAK);


                        entries.accept(ModBlocks.ACIDIC_NIHILIUM);
                        entries.accept(ModBlocks.ACIDIC_NIHILIS);
                        entries.accept(ModBlocks.TALL_ACIDIC_NIHILIS);
                        entries.accept(ModBlocks.DRAGON_MINT);

                        entries.accept(ModBlocks.DRALGAE);
                        entries.accept(ModBlocks.POMB);
                        entries.accept(ModItems.POMB_SLICE);
                        entries.accept(ModItems.POP_ROCK_CANDY);

                        entries.accept(ModBlocks.ACIDIC_MASS);

                        entries.accept(ModBlocks.CIRITE);
                        entries.accept(ModBlocks.CIRITE_IRON_ORE);
                        entries.accept(ModBlocks.CIRITE_BRICKS);
                        entries.accept(ModBlocks.CIRITE_PILLAR);
                        entries.accept(ModBlocks.CIRITE_BRICK_STAIRS);
                        entries.accept(ModBlocks.CIRITE_BRICK_SLAB);
                        entries.accept(ModBlocks.CIRITE_BRICK_WALL);
                        entries.accept(ModBlocks.CHISELED_CIRITE);

                        entries.accept(ModBlocks.CHORAL_BLOCK);
                        entries.accept(ModBlocks.CHORAL_FAN);
                        entries.accept(ModBlocks.DORMANT_POLYPPIE);
                        entries.accept(ModBlocks.SUBWOOFER_BLOCK);

                        entries.accept(ModItems.CHORAL_ARROW);

                        entries.accept(ModItems.MUSIC_DISC_ABRUPTION);


                        entries.accept(ModBlocks.POLISHED_OBSIDIAN);
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICKS);
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_PILLAR);
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICK_STAIRS);
                        entries.accept(ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB);
                        entries.accept(ModBlocks.CHISELED_OBSIDIAN);

                        entries.accept(ModBlocks.CHALLENGE_RUNE);
                        entries.accept(ModItems.SHATTERED_PENDANT);

                        entries.accept(ModItems.EGGS_NIHILO);


                        entries.accept(ModItems.CRYSTIE_SPAWN_EGG);
                        entries.accept(ModItems.BEHEMOTH_SPAWN_EGG);
                        entries.accept(ModItems.POLYPPIE_SPAWN_EGG);
                        entries.accept(ModItems.SOUR_SLUDGE_SPAWN_EGG);

                        //entries.add(ModItems.REALITY_BREAKER);

                        //for (Item item : ModRegistry.ITEMS)
                        //    entries.add(item);
                    })
                    .build());


    public static CreativeModeTab register(String id, CreativeModeTab tab) {
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Phantasm.MOD.makeID(id), tab);
    }

    @SuppressWarnings("all")
    public static void register() {
        if (false) return;
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
            entries.addAfter(Items.BEETROOT, ModItems.PREAM_BERRY);
            entries.addAfter(ModItems.PREAM_BERRY, ModItems.OBLIFRUIT);
            entries.addAfter(ModItems.OBLIFRUIT, ModItems.CHORUS_FRUIT_SALAD);

            entries.addAfter(Items.COOKED_RABBIT, ModItems.BEHEMOTH_MEAT);
            entries.addAfter(ModItems.BEHEMOTH_MEAT, ModItems.BEHEMOTH_STEAK);

            entries.addAfter(ModItems.CHORUS_FRUIT_SALAD, ModItems.POMB_SLICE);
            entries.addAfter(ModItems.POMB_SLICE, ModItems.POP_ROCK_CANDY);

            entries.addAfter(Items.PUMPKIN_PIE, ModItems.EGGS_NIHILO);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.addAfter(Items.FLOWERING_AZALEA_LEAVES, ModBlocks.PREAM_LEAVES);
            entries.addAfter(Items.FLOWERING_AZALEA, ModBlocks.PREAM_SAPLING);
            entries.addAfter(ModBlocks.PREAM_LEAVES, ModBlocks.HANGING_PREAM_LEAVES);

            entries.addAfter(Items.END_STONE, ModBlocks.VIVID_NIHILIUM);
            entries.addAfter(ModBlocks.VIVID_NIHILIUM, ModBlocks.ACIDIC_NIHILIUM);
            entries.addAfter(ModBlocks.ACIDIC_NIHILIUM, ModBlocks.ACIDIC_MASS);
            entries.addAfter(ModBlocks.ACIDIC_MASS, ModBlocks.RAW_PURPUR);
            entries.addAfter(ModBlocks.RAW_PURPUR, ModBlocks.CIRITE);

            entries.addAfter(Items.CHORUS_FLOWER, ModBlocks.VIVID_NIHILIS);
            entries.addAfter(ModBlocks.VIVID_NIHILIS, ModBlocks.TALL_VIVID_NIHILIS);
            entries.addAfter(ModBlocks.TALL_VIVID_NIHILIS, ModBlocks.STARFLOWER);
            entries.addAfter(ModBlocks.STARFLOWER, ModBlocks.OBLIVION);
            entries.addAfter(ModBlocks.OBLIVION, ModBlocks.OBLIVINE);
            entries.addAfter(ModBlocks.OBLIVINE, ModBlocks.CRYSTALILY);
            entries.addAfter(ModBlocks.CRYSTALILY, ModBlocks.ACIDIC_NIHILIS);
            entries.addAfter(ModBlocks.ACIDIC_NIHILIS, ModBlocks.TALL_ACIDIC_NIHILIS);
            entries.addAfter(ModBlocks.TALL_ACIDIC_NIHILIS, ModBlocks.DRAGON_MINT);

            entries.addAfter(Items.DEEPSLATE_COAL_ORE, ModBlocks.RAW_PURPUR_COAL_ORE);
            entries.addAfter(Blocks.DEEPSLATE_IRON_ORE, ModBlocks.CIRITE_IRON_ORE);

            entries.addAfter(Blocks.GLOWSTONE, ModBlocks.FALLEN_STAR);

            entries.addAfter(Blocks.AMETHYST_CLUSTER, ModBlocks.CRYSTAL_SHARD);
            entries.addAfter(ModBlocks.CRYSTAL_SHARD, ModBlocks.VOID_CRYSTAL_SHARD);

            entries.addAfter(ModBlocks.DRAGON_MINT, ModBlocks.DRALGAE);
            entries.addAfter(ModBlocks.DRALGAE, ModBlocks.POMB);

            entries.addAfter(Blocks.HORN_CORAL_BLOCK, ModBlocks.CHORAL_BLOCK);
            entries.addAfter(Blocks.HORN_CORAL_WALL_FAN, ModBlocks.CHORAL_FAN);
            entries.addAfter(ModBlocks.CHORAL_FAN, ModBlocks.DORMANT_POLYPPIE);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.addAfter(Items.WARPED_BUTTON, ModBlocks.PREAM_LOG);
            entries.addAfter(ModBlocks.PREAM_LOG, ModBlocks.PREAM_WOOD);
            entries.addAfter(ModBlocks.PREAM_WOOD, ModBlocks.STRIPPED_PREAM_LOG);
            entries.addAfter(ModBlocks.STRIPPED_PREAM_LOG, ModBlocks.STRIPPED_PREAM_WOOD);

            entries.addAfter(ModBlocks.STRIPPED_PREAM_WOOD, ModBlocks.PREAM_PLANKS);
            entries.addAfter(ModBlocks.PREAM_PLANKS, ModBlocks.PREAM_STAIRS);
            entries.addAfter(ModBlocks.PREAM_STAIRS, ModBlocks.PREAM_SLAB);
            entries.addAfter(ModBlocks.PREAM_SLAB, ModBlocks.PREAM_FENCE);
            entries.addAfter(ModBlocks.PREAM_FENCE, ModBlocks.PREAM_FENCE_GATE);
            entries.addAfter(ModBlocks.PREAM_FENCE_GATE, ModBlocks.PREAM_DOOR);
            entries.addAfter(ModBlocks.PREAM_DOOR, ModBlocks.PREAM_TRAPDOOR);
            entries.addAfter(ModBlocks.PREAM_TRAPDOOR, ModBlocks.PREAM_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.PREAM_PRESSURE_PLATE, ModBlocks.PREAM_BUTTON);

            entries.addAfter(Blocks.PURPUR_PILLAR, ModBlocks.PURPUR_LAMP);

            entries.addAfter(Blocks.PURPUR_SLAB, ModBlocks.PURPUR_WALL);
            entries.addAfter(ModBlocks.PURPUR_WALL, ModBlocks.RAW_PURPUR);
            entries.addAfter(ModBlocks.RAW_PURPUR, ModBlocks.RAW_PURPUR_BRICKS);
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICKS, ModBlocks.RAW_PURPUR_PILLAR);
            entries.addAfter(ModBlocks.RAW_PURPUR_PILLAR, ModBlocks.RAW_PURPUR_TILES);
            entries.addAfter(ModBlocks.RAW_PURPUR_TILES, ModBlocks.RAW_PURPUR_BRICK_STAIRS);
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICK_STAIRS, ModBlocks.RAW_PURPUR_BRICK_SLAB);
            entries.addAfter(ModBlocks.RAW_PURPUR_BRICK_SLAB, ModBlocks.RAW_PURPUR_BRICK_WALL);

            entries.addAfter(ModBlocks.RAW_PURPUR_BRICK_WALL, ModBlocks.CIRITE);
            entries.addAfter(ModBlocks.CIRITE, ModBlocks.CIRITE_BRICKS);
            entries.addAfter(ModBlocks.CIRITE_BRICKS, ModBlocks.CIRITE_PILLAR);
            entries.addAfter(ModBlocks.CIRITE_PILLAR, ModBlocks.CIRITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.CIRITE_BRICK_STAIRS, ModBlocks.CIRITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.CIRITE_BRICK_SLAB, ModBlocks.CIRITE_BRICK_WALL);
            entries.addAfter(ModBlocks.CIRITE_BRICK_WALL, ModBlocks.CHISELED_CIRITE);

            entries.addAfter(ModBlocks.CHISELED_CIRITE, Blocks.OBSIDIAN);
            entries.addAfter(Blocks.OBSIDIAN, ModBlocks.POLISHED_OBSIDIAN);
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN, ModBlocks.POLISHED_OBSIDIAN_BRICKS);
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICKS, ModBlocks.POLISHED_OBSIDIAN_PILLAR);
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_PILLAR, ModBlocks.POLISHED_OBSIDIAN_BRICK_STAIRS);
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICK_STAIRS, ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB);
            entries.addAfter(ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB, ModBlocks.CHISELED_OBSIDIAN);

            entries.accept(ModBlocks.CRYSTAL_BLOCK);
            entries.accept(ModBlocks.CRYSTAL_TILES);
            entries.accept(ModBlocks.CRYSTAL_PILLAR);
            entries.accept(ModBlocks.CRYSTAL_TILE_STAIRS);
            entries.accept(ModBlocks.CRYSTAL_TILE_SLAB);

            entries.accept(ModBlocks.VOID_CRYSTAL_BLOCK);
            entries.accept(ModBlocks.VOID_CRYSTAL_TILES);
            entries.accept(ModBlocks.VOID_CRYSTAL_PILLAR);
            entries.accept(ModBlocks.VOID_CRYSTAL_TILE_STAIRS);
            entries.accept(ModBlocks.VOID_CRYSTAL_TILE_SLAB);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
            entries.addAfter(Items.WARPED_HANGING_SIGN, ModItems.PREAM_SIGN);
            entries.addAfter(ModItems.PREAM_SIGN, ModItems.PREAM_HANGING_SIGN);

            entries.addAfter(Items.JUKEBOX, ModBlocks.SUBWOOFER_BLOCK);
            entries.addAfter(ModBlocks.SUBWOOFER_BLOCK, ModBlocks.DORMANT_POLYPPIE);

            entries.addAfter(Items.ENDER_EYE, ModBlocks.CHALLENGE_RUNE);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(entries -> {
            entries.addAfter(Items.NOTE_BLOCK, ModBlocks.SUBWOOFER_BLOCK);

            entries.addAfter(Items.COMPARATOR, ModBlocks.DELAYER);
            entries.addAfter(ModBlocks.DELAYER, ModBlocks.SPLITTER);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(entries -> {
            entries.addAfter(Items.PINK_STAINED_GLASS, ModBlocks.CRYSTAL_GLASS);
            entries.addAfter(ModBlocks.CRYSTAL_GLASS, ModBlocks.VOID_CRYSTAL_GLASS);
            entries.addAfter(Items.PINK_STAINED_GLASS_PANE, ModBlocks.CRYSTAL_GLASS_PANE);
            entries.addAfter(ModBlocks.CRYSTAL_GLASS_PANE, ModBlocks.VOID_CRYSTAL_GLASS_PANE);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.addAfter(Items.IRON_HOE, ModItems.CRYSTALLINE_SHOVEL);
            entries.addAfter(ModItems.CRYSTALLINE_SHOVEL, ModItems.CRYSTALLINE_PICKAXE);
            entries.addAfter(ModItems.CRYSTALLINE_PICKAXE, ModItems.CRYSTALLINE_AXE);
            entries.addAfter(ModItems.CRYSTALLINE_AXE, ModItems.CRYSTALLINE_HOE);

            //entries.addBefore(Items.BUCKET, ModItems.REALITY_BREAKER);

            entries.accept(ModItems.SHATTERED_PENDANT);

            entries.addAfter(Items.MUSIC_DISC_RELIC, ModItems.MUSIC_DISC_ABRUPTION);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.addAfter(Items.IRON_SWORD, ModItems.CRYSTALLINE_SWORD);
            entries.addAfter(Items.IRON_AXE, ModItems.CRYSTALLINE_AXE);

            entries.addAfter(Items.SPECTRAL_ARROW, ModItems.CHORAL_ARROW);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.addAfter(Items.CREEPER_SPAWN_EGG, ModItems.CRYSTIE_SPAWN_EGG);
            entries.addAfter(Items.BEE_SPAWN_EGG, ModItems.BEHEMOTH_SPAWN_EGG);
            entries.addAfter(Items.POLAR_BEAR_SPAWN_EGG, ModItems.POLYPPIE_SPAWN_EGG);
            entries.addAfter(Items.SNOW_GOLEM_SPAWN_EGG, ModItems.SOUR_SLUDGE_SPAWN_EGG);
        });
    }
}
