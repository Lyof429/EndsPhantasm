package net.lyof.phantasm.setup.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.setup.ModTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SimpleCookingSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    private static void offerTilesRecipe(Consumer<FinishedRecipe> exporter, ItemLike result, int amount,
                                         ItemLike a, ItemLike b) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, amount)
                .pattern("AB").pattern("BA")
                .define('A', a).define('B', b)
                .unlockedBy(getHasName(a), has(a))
                .unlockedBy(getHasName(b), has(b))
                .group(BuiltInRegistries.ITEM.getKey(result.asItem()).getPath())
                .save(exporter, BuiltInRegistries.ITEM.getKey(result.asItem()));
    }


    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    private List<List<ItemLike>> getStoneCuttingRecipes() {
        List<List<ItemLike>> result = new ArrayList<>();

        List<ItemLike> crystal = List.of(ModBlocks.CRYSTAL_TILES.get(), ModBlocks.CRYSTAL_TILES.getStairs().get(),
                ModBlocks.CRYSTAL_TILES.getSlab().get(), ModBlocks.CRYSTAL_PILLAR.get());
        List<ItemLike> voidCrystal = List.of(ModBlocks.VOID_CRYSTAL_TILES.get(), ModBlocks.VOID_CRYSTAL_TILES.getStairs().get(),
                ModBlocks.VOID_CRYSTAL_TILES.getSlab().get(), ModBlocks.VOID_CRYSTAL_PILLAR.get());
        List<ItemLike> polished_obsidian = List.of(ModBlocks.POLISHED_OBSIDIAN.get(), ModBlocks.POLISHED_OBSIDIAN_BRICKS.get(),
                ModBlocks.POLISHED_OBSIDIAN_BRICKS.getStairs().get(), ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get(),
                ModBlocks.POLISHED_OBSIDIAN_PILLAR.get(), ModBlocks.CHISELED_OBSIDIAN.get());
        List<ItemLike> rawPurpur = List.of(ModBlocks.RAW_PURPUR.get(), ModBlocks.RAW_PURPUR_BRICKS.get(),
                ModBlocks.RAW_PURPUR_BRICKS.getStairs().get(), ModBlocks.RAW_PURPUR_BRICKS.getSlab().get(), ModBlocks.RAW_PURPUR_TILES.get(),
                ModBlocks.RAW_PURPUR_PILLAR.get(), ModBlocks.RAW_PURPUR_BRICKS.getWall().get());
        List<ItemLike> cirite = List.of(ModBlocks.CIRITE.get(), ModBlocks.CIRITE_BRICKS.get(),
                ModBlocks.CIRITE_BRICKS.getStairs().get(), ModBlocks.CIRITE_BRICKS.getSlab().get(), ModBlocks.CIRITE_PILLAR.get(),
                ModBlocks.CHISELED_CIRITE.get(), ModBlocks.CIRITE_BRICKS.getWall().get());

        result.add(crystal);
        result.add(voidCrystal);
        result.add(polished_obsidian);
        result.add(rawPurpur);
        result.add(cirite);
        return result;
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {
        for (List<ItemLike> pool : getStoneCuttingRecipes()) {
            for (ItemLike out : pool) {
                for (ItemLike in : pool) {
                    if (out != in && !(in instanceof SlabBlock) && !(in instanceof StairBlock))
                        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, out, in,
                                out instanceof SlabBlock ? 2 : 1);
                }
            }
        }

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_WALL.get(), Blocks.PURPUR_BLOCK);

        /* TODO: make sure these are in sol
        for (Block parent : ModRegistry.BLOCK_SETS.keySet()) {
            for (Map.Entry<ModRegistry.Models, Block> entry : ModRegistry.BLOCK_SETS.get(parent).entrySet()) {
                if (entry.getKey() == ModRegistry.Models.STAIRS)
                    stairBuilder(entry.getValue(), Ingredient.of(parent))
                            .unlockedBy(getHasName(parent), has(parent))
                            .save(exporter);

                if (entry.getKey() == ModRegistry.Models.SLAB)
                    slab(exporter, RecipeCategory.BUILDING_BLOCKS, entry.getValue(), parent);

                if (entry.getKey() == ModRegistry.Models.PRESSURE_PLATE)
                    pressurePlate(exporter, entry.getValue(), parent);

                if (entry.getKey() == ModRegistry.Models.BUTTON)
                    oneToOneConversionRecipe(exporter, entry.getValue(), parent, "pream_button");

                if (entry.getKey() == ModRegistry.Models.FENCE)
                    fenceBuilder(entry.getValue(), Ingredient.of(parent))
                            .unlockedBy(getHasName(parent), has(parent))
                            .save(exporter);

                if (entry.getKey() == ModRegistry.Models.FENCE_GATE)
                    fenceGateBuilder(entry.getValue(), Ingredient.of(parent))
                            .unlockedBy(getHasName(parent), has(parent))
                            .save(exporter);

                if (entry.getKey() == ModRegistry.Models.SIGN)
                    signBuilder(entry.getValue(), Ingredient.of(parent))
                            .unlockedBy(getHasName(parent), has(parent))
                            .save(exporter);

                if (entry.getKey() == ModRegistry.Models.PANE)
                    ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, entry.getValue(), 16)
                            .define('#', parent)
                            .pattern("###").pattern("###")
                            .group(BuiltInRegistries.ITEM.getKey(entry.getValue().asItem()).getPath())
                            .unlockedBy(getHasName(parent),has(parent))
                            .save(exporter);

                if (entry.getKey() == ModRegistry.Models.WALL)
                    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, entry.getValue(), 6)
                            .define('#', parent)
                            .pattern("###").pattern("###")
                            .group(BuiltInRegistries.ITEM.getKey(entry.getValue().asItem()).getPath())
                            .unlockedBy(getHasName(parent),has(parent))
                            .save(exporter);
            }
        }*/


        // Polished Obisidian
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN.get(), 8)
                .requires(Blocks.OBSIDIAN, 4).requires(Items.DRAGON_BREATH)
                .unlockedBy(getHasName(Blocks.OBSIDIAN), has(Blocks.OBSIDIAN))
                .unlockedBy(getHasName(Items.DRAGON_BREATH), has(Items.DRAGON_BREATH))
                .group("polished_obsidian").save(exporter, Phantasm.MOD.makeID("polished_obsidian"));
        // Polished Obsidian Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN_BRICKS.get(),
                Ingredient.of(ModBlocks.POLISHED_OBSIDIAN.get()))
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN.get()), has(ModBlocks.POLISHED_OBSIDIAN.get()))
                .group("polished_obsidian_bricks").save(exporter, Phantasm.MOD.makeID("polished_obsidian_bricks"));
        // Polished Obisidian Pillar
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN_PILLAR.get(), 2)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.POLISHED_OBSIDIAN_BRICKS.get())
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN_BRICKS.get()), has(ModBlocks.POLISHED_OBSIDIAN_BRICKS.get()))
                .group("polished_obsidian_pillar").save(exporter, Phantasm.MOD.makeID("polished_obsidian_pillar"));
        // Chiseled Obsidian
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_OBSIDIAN.get())
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get())
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get()), has(ModBlocks.POLISHED_OBSIDIAN_BRICKS.getSlab().get()))
                .group("chiseled_obsidian").save(exporter, Phantasm.MOD.makeID("chiseled_obsidian"));


        // Crystal Tiles
        offerTilesRecipe(exporter, ModBlocks.CRYSTAL_TILES.get(), 2, ModBlocks.CRYSTAL_SHARD.get(), Blocks.END_STONE);
        // Crystal Block
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRYSTAL_BLOCK.get(), ModBlocks.CRYSTAL_SHARD.get());
        // Crystal Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRYSTAL_PILLAR.get(), ModBlocks.CRYSTAL_TILES.getSlab().get());
        // Crystal Glass
        offerTilesRecipe(exporter, ModBlocks.CRYSTAL_GLASS.get(), 2, ModBlocks.CRYSTAL_SHARD.get(), Blocks.GLASS);

        // Void Crystal Tiles
        offerTilesRecipe(exporter, ModBlocks.VOID_CRYSTAL_TILES.get(), 2, ModBlocks.VOID_CRYSTAL_SHARD.get(), Blocks.END_STONE);
        // Void Crystal Block
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_CRYSTAL_BLOCK.get(), ModBlocks.VOID_CRYSTAL_SHARD.get());
        // Void Crystal Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_CRYSTAL_PILLAR.get(), ModBlocks.VOID_CRYSTAL_TILES.getSlab().get());
        // Void Crystal Glass
        offerTilesRecipe(exporter, ModBlocks.VOID_CRYSTAL_GLASS.get(), 2, ModBlocks.VOID_CRYSTAL_SHARD.get(), Blocks.GLASS);


        // Crystalline Sword
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.CRYSTALLINE_SWORD.get())
                .pattern("C")
                .pattern("V")
                .pattern("S")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get()).define('V', ModBlocks.VOID_CRYSTAL_BLOCK.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK.get()), has(ModBlocks.VOID_CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_sword").save(exporter, Phantasm.MOD.makeID("crystalline_sword"));
        // Crystalline Shovel
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_SHOVEL.get())
                .pattern("V")
                .pattern("S")
                .pattern("S")
                .define('V', ModBlocks.VOID_CRYSTAL_BLOCK.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK.get()), has(ModBlocks.VOID_CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_shovel").save(exporter, Phantasm.MOD.makeID("crystalline_shovel"));
        // Crystalline Pickaxe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_PICKAXE.get())
                .pattern("CVC")
                .pattern(" S ")
                .pattern(" S ")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get()).define('V', ModBlocks.VOID_CRYSTAL_BLOCK.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK.get()), has(ModBlocks.VOID_CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_pickaxe").save(exporter, Phantasm.MOD.makeID("crystalline_pickaxe"));
        // Crystalline Axe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_AXE.get())
                .pattern("CV")
                .pattern("CS")
                .pattern(" S")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get()).define('V', ModBlocks.VOID_CRYSTAL_BLOCK.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK.get()), has(ModBlocks.VOID_CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_axe").save(exporter, Phantasm.MOD.makeID("crystalline_axe"));
        // Crystalline Hoe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_HOE.get())
                .pattern("CV")
                .pattern(" S")
                .pattern(" S")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get()).define('V', ModBlocks.VOID_CRYSTAL_BLOCK.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK.get()), has(ModBlocks.VOID_CRYSTAL_BLOCK.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_hoe").save(exporter, Phantasm.MOD.makeID("crystalline_hoe"));

        // Delayer
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.DELAYER.get())
                .pattern("RCT")
                .pattern("SSS")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get())
                .define('T', Items.REDSTONE_TORCH)
                .define('R', Items.REDSTONE)
                .define('S', Items.STONE)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .group("delayer").save(exporter, Phantasm.MOD.makeID("delayer"));
        // Splitter
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.SPLITTER.get())
                .pattern(" T ")
                .pattern("TCT")
                .pattern("SSS")
                .define('C', ModBlocks.CRYSTAL_BLOCK.get())
                .define('T', Items.REDSTONE_TORCH)
                .define('S', Items.STONE)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK.get()), has(ModBlocks.CRYSTAL_BLOCK.get()))
                .group("splitter").save(exporter, Phantasm.MOD.makeID("splitter"));

        // Pream Planks
        planksFromLogs(exporter, ModBlocks.PREAM.getPlanks().get(), ModTags.Items.PREAM_LOGS, 4);
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PREAM.getWood().get(), 
                Ingredient.of(ModBlocks.PREAM.getLog().get()))
                .unlockedBy(getHasName(ModBlocks.PREAM.getLog().get()), has(ModBlocks.PREAM.getLog().get()))
                .group("pream_wood").save(exporter, Phantasm.MOD.makeID("pream_wood"));
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PREAM.getStrippedWood().get(),
                Ingredient.of(ModBlocks.PREAM.getStrippedLog().get()))
                .unlockedBy(getHasName(ModBlocks.PREAM.getStrippedLog().get()), has(ModBlocks.PREAM.getStrippedLog().get()))
                .group("stripped_pream_wood").save(exporter, Phantasm.MOD.makeID("stripped_pream_wood"));

        // Pream Door
        doorBuilder(ModBlocks.PREAM.getDoor().get(), Ingredient.of(ModBlocks.PREAM.getPlanks().get()))
                .unlockedBy(getHasName(ModBlocks.PREAM.getPlanks().get()), has(ModBlocks.PREAM.getPlanks().get()))
                .save(exporter);
        //Pream Trapdoor
        trapdoorBuilder(ModBlocks.PREAM.getTrapdoor().get(), Ingredient.of(ModBlocks.PREAM.getPlanks().get()))
                .unlockedBy(getHasName(ModBlocks.PREAM.getPlanks().get()), has(ModBlocks.PREAM.getPlanks().get()))
                .save(exporter);

        // Raw Purpur Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_BRICKS.get(),
                Ingredient.of(ModBlocks.RAW_PURPUR.get()))
                .unlockedBy(getHasName(ModBlocks.RAW_PURPUR.get()), has(ModBlocks.RAW_PURPUR.get()))
                .group("raw_purpur_bricks").save(exporter, Phantasm.MOD.makeID("raw_purpur_bricks"));
        // Raw Purpur Tiles
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_TILES   .get(), 4)
                .pattern("AB").pattern("BA")
                .define('A', ModBlocks.RAW_PURPUR.get()).define('B', Blocks.END_STONE)
                .unlockedBy(getHasName(ModBlocks.RAW_PURPUR.get()), has(ModBlocks.RAW_PURPUR.get()))
                .unlockedBy(getHasName(Blocks.END_STONE), has(Blocks.END_STONE))
                .group("raw_purpur_tiles").save(exporter, Phantasm.MOD.makeID("raw_purpur_tiles"));
        // Raw Purpur Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_PILLAR.get(), ModBlocks.RAW_PURPUR_BRICKS.getSlab().get());

        // Purpur Wall
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_WALL.get(), 6)
                .define('#', Blocks.PURPUR_BLOCK)
                .pattern("###").pattern("###")
                .group("purpur_wall")
                .unlockedBy(getHasName(Blocks.PURPUR_BLOCK),has(Blocks.PURPUR_BLOCK))
                .save(exporter);
        // Purpur Lamp
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_LAMP.get(), 3)
                .pattern("SSS")
                .pattern("GRG")
                .pattern("SSS")
                .define('S', Blocks.PURPUR_SLAB)
                .define('G', Blocks.PURPLE_STAINED_GLASS_PANE)
                .define('R', Blocks.END_ROD)
                .unlockedBy(getHasName(Blocks.PURPUR_SLAB), has(Blocks.PURPUR_SLAB))
                .unlockedBy(getHasName(Blocks.PURPLE_STAINED_GLASS_PANE), has(Blocks.PURPLE_STAINED_GLASS_PANE))
                .unlockedBy(getHasName(Blocks.END_ROD), has(Blocks.END_ROD))
                .group("purpur_lamp").save(exporter, Phantasm.MOD.makeID("purpur_lamp"));

        // Oblivine to Oblivion
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.OBLIVION.get(), ModBlocks.OBLIVINE.get());

        // Chorus Fruit Salad
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CHORUS_FRUIT_SALAD.get())
                .requires(ModItems.PREAM_BERRY.get())
                .requires(ModItems.OBLIFRUIT.get())
                .requires(Items.CHORUS_FRUIT, 2)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.PREAM_BERRY.get()), has(ModItems.PREAM_BERRY.get()))
                .unlockedBy(getHasName(ModItems.OBLIFRUIT.get()), has(ModItems.OBLIFRUIT.get()))
                .group("chorus_fruit_salad").save(exporter, Phantasm.MOD.makeID("chorus_fruit_salad"));

        // Crystal Flowers to Shards
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.CRYSTAL_SHARD.get())
                .requires(Ingredient.of(ModTags.Items.CRYSTAL_FLOWERS))
                .unlockedBy("has_crystal_flower", has(ModTags.Items.CRYSTAL_FLOWERS))
                .group("crystal_flower").save(exporter, Phantasm.MOD.makeID("crystal_flower"));

        // Behemoth Meat Cooking
        simpleCookingRecipe(exporter, "furnace", SimpleCookingSerializer.SMELTING_RECIPE, 200,
                ModItems.BEHEMOTH_MEAT.get(), ModItems.BEHEMOTH_STEAK.get(), 5);
        simpleCookingRecipe(exporter, "smoker", SimpleCookingSerializer.SMOKING_RECIPE, 100,
                ModItems.BEHEMOTH_MEAT.get(), ModItems.BEHEMOTH_STEAK.get(), 5);
        simpleCookingRecipe(exporter, "campfire", SimpleCookingSerializer.CAMPFIRE_COOKING_RECIPE, 500,
                ModItems.BEHEMOTH_MEAT.get(), ModItems.BEHEMOTH_STEAK.get(), 5);

        // Pomb
        threeByThreePacker(exporter, RecipeCategory.FOOD, ModBlocks.POMB.get(), ModItems.POMB_SLICE.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModBlocks.POMB.get())
                .pattern("AAA")
                .pattern("A#A")
                .pattern("AAA")
                .define('A', ModBlocks.ACIDIC_MASS.get())
                .define('#', Ingredient.of(Items.MELON, Items.PUMPKIN))
                .unlockedBy(getHasName(ModBlocks.ACIDIC_MASS.get()), has(ModBlocks.ACIDIC_MASS.get()))
                .group("pomb").save(exporter, Phantasm.MOD.makeID("pomb_from_acidic_mass"));

        // Pop Rock Candy
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.POP_ROCK_CANDY.get(), 2)
                .requires(ModItems.POMB_SLICE.get())
                .requires(ModBlocks.CIRITE.get())
                .requires(ModBlocks.ACIDIC_MASS.get())
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(ModItems.POMB_SLICE.get()), has(ModItems.POMB_SLICE.get()))
                .group("pop_rock_candy").save(exporter, Phantasm.MOD.makeID("pop_rock_candy"));

        // Cirite Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CIRITE_BRICKS.get(),
                Ingredient.of(ModBlocks.CIRITE.get()))
                .unlockedBy(getHasName(ModBlocks.CIRITE.get()), has(ModBlocks.CIRITE.get()))
                .group("cirite_bricks").save(exporter, Phantasm.MOD.makeID("cirite_bricks"));
        // Cirite Pillar
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CIRITE_PILLAR.get(), 2)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.CIRITE_BRICKS.get())
                .unlockedBy(getHasName(ModBlocks.CIRITE_BRICKS.get()), has(ModBlocks.CIRITE_BRICKS.get()))
                .group("cirite_pillar").save(exporter, Phantasm.MOD.makeID("cirite_pillar"));
        // Chiseled Cirite
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CIRITE.get())
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.CIRITE_BRICKS.getSlab().get())
                .unlockedBy(getHasName(ModBlocks.CIRITE_BRICKS.getSlab().get()), has(ModBlocks.CIRITE_BRICKS.getSlab().get()))
                .group("chiseled_cirite").save(exporter, Phantasm.MOD.makeID("chiseled_cirite"));

        // Cirite Iron Ore
        simpleCookingRecipe(exporter, "furnace", SimpleCookingSerializer.SMELTING_RECIPE, 200,
                ModBlocks.CIRITE_IRON_ORE.get(), Items.IRON_INGOT, 5);
        simpleCookingRecipe(exporter, "blast_furnace", SimpleCookingSerializer.BLASTING_RECIPE, 100,
                ModBlocks.CIRITE_IRON_ORE.get(), Items.IRON_INGOT, 5);

        // Dralgae to Acidic Mass or Obsidian
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ACIDIC_MASS.get(), ModBlocks.DRALGAE.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.OBSIDIAN, 2)
                .pattern("###")
                .pattern("#O#")
                .pattern("###")
                .define('#', ModBlocks.DRALGAE.get())
                .define('O', Blocks.OBSIDIAN)
                .unlockedBy(getHasName(ModBlocks.DRALGAE.get()), has(ModBlocks.DRALGAE.get()))
                .unlockedBy(getHasName(Blocks.OBSIDIAN), has(Blocks.OBSIDIAN))
                .group("obsidian").save(exporter, Phantasm.MOD.makeID("obsidian"));

        // Choral Blocks
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHORAL_BLOCK.get(), ModBlocks.CHORAL_FAN.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.SUBWOOFER_BLOCK.get())
                .pattern("F##")
                .pattern("FO#")
                .pattern("F##")
                .define('#', ModBlocks.CHORAL_BLOCK.get())
                .define('F', ModBlocks.CHORAL_FAN.get())
                .define('O', Blocks.NOTE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CHORAL_BLOCK.get()), has(ModBlocks.CHORAL_BLOCK.get()))
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN.get()), has(ModBlocks.CHORAL_FAN.get()))
                .group("subwoofer_block").save(exporter, Phantasm.MOD.makeID("subwoofer_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.JUKEBOX)
                .pattern("###")
                .pattern("#C#")
                .pattern("###")
                .define('C', ModBlocks.CHORAL_BLOCK.get())
                .define('#', ItemTags.PLANKS)
                .unlockedBy(getHasName(ModBlocks.CHORAL_BLOCK.get()), has(ModBlocks.CHORAL_BLOCK.get()))
                .group("jukebox").save(exporter, Phantasm.MOD.makeID("jukebox"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.NOTE_BLOCK)
                .pattern("###")
                .pattern("#C#")
                .pattern("###")
                .define('C', ModBlocks.CHORAL_FAN.get())
                .define('#', ItemTags.PLANKS)
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN.get()), has(ModBlocks.CHORAL_FAN.get()))
                .group("note_block").save(exporter, Phantasm.MOD.makeID("note_block"));

        // Choral Arrow
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.CHORAL_ARROW.get(), 6)
                .pattern(" I ")
                .pattern(" F ")
                .pattern(" F ")
                .define('I', Items.IRON_INGOT)
                .define('F', ModBlocks.CHORAL_FAN.get())
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN.get()), has(ModBlocks.CHORAL_FAN.get()))
                .group("choral_arrow").save(exporter, Phantasm.MOD.makeID("choral_arrow"));

        // Eggs Nihilo
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.EGGS_NIHILO.get())
                .requires(ModItems.OBLIFRUIT.get(), 5)
                .requires(Items.DRAGON_EGG)
                .requires(ModBlocks.FALLEN_STAR.get())
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.DRAGON_EGG), has(Items.DRAGON_EGG))
                .group("eggs_nihilo").save(exporter, Phantasm.MOD.makeID("eggs_nihilo"));
    }
}
