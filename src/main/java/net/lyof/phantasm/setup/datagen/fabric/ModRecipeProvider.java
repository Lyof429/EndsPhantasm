package net.lyof.phantasm.setup.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.setup.ModRegistry;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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

        List<ItemLike> crystal = List.of(ModBlocks.CRYSTAL_TILES, ModBlocks.CRYSTAL_TILE_STAIRS,
                ModBlocks.CRYSTAL_TILE_SLAB, ModBlocks.CRYSTAL_PILLAR);
        List<ItemLike> void_crystal = List.of(ModBlocks.VOID_CRYSTAL_TILES, ModBlocks.VOID_CRYSTAL_TILE_STAIRS,
                ModBlocks.VOID_CRYSTAL_TILE_SLAB, ModBlocks.VOID_CRYSTAL_PILLAR);
        List<ItemLike> polished_obsidian = List.of(ModBlocks.POLISHED_OBSIDIAN, ModBlocks.POLISHED_OBSIDIAN_BRICKS,
                ModBlocks.POLISHED_OBSIDIAN_BRICK_STAIRS, ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB,
                ModBlocks.POLISHED_OBSIDIAN_PILLAR, ModBlocks.CHISELED_OBSIDIAN);
        List<ItemLike> raw_purpur = List.of(ModBlocks.RAW_PURPUR, ModBlocks.RAW_PURPUR_BRICKS,
                ModBlocks.RAW_PURPUR_BRICK_STAIRS, ModBlocks.RAW_PURPUR_BRICK_SLAB, ModBlocks.RAW_PURPUR_TILES,
                ModBlocks.RAW_PURPUR_PILLAR, ModBlocks.RAW_PURPUR_BRICK_WALL);
        List<ItemLike> cirite = List.of(ModBlocks.CIRITE, ModBlocks.CIRITE_BRICKS,
                ModBlocks.CIRITE_BRICK_STAIRS, ModBlocks.CIRITE_BRICK_SLAB, ModBlocks.CIRITE_PILLAR,
                ModBlocks.CHISELED_CIRITE, ModBlocks.CIRITE_BRICK_WALL);

        result.add(crystal);
        result.add(void_crystal);
        result.add(polished_obsidian);
        result.add(raw_purpur);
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

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_WALL, Blocks.PURPUR_BLOCK);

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
        }


        // Polished Obisidian
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN, 8)
                .requires(Blocks.OBSIDIAN, 4).requires(Items.DRAGON_BREATH)
                .unlockedBy(getHasName(Blocks.OBSIDIAN), has(Blocks.OBSIDIAN))
                .unlockedBy(getHasName(Items.DRAGON_BREATH), has(Items.DRAGON_BREATH))
                .group("polished_obsidian").save(exporter, Phantasm.MOD.makeID("polished_obsidian"));
        // Polished Obsidian Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN_BRICKS,
                Ingredient.of(ModBlocks.POLISHED_OBSIDIAN))
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN), has(ModBlocks.POLISHED_OBSIDIAN))
                .group("polished_obsidian_bricks").save(exporter, Phantasm.MOD.makeID("polished_obsidian_bricks"));
        // Polished Obisidian Pillar
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_OBSIDIAN_PILLAR, 2)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.POLISHED_OBSIDIAN_BRICKS)
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN_BRICKS), has(ModBlocks.POLISHED_OBSIDIAN_BRICKS))
                .group("polished_obsidian_pillar").save(exporter, Phantasm.MOD.makeID("polished_obsidian_pillar"));
        // Chiseled Obsidian
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_OBSIDIAN)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB)
                .unlockedBy(getHasName(ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB), has(ModBlocks.POLISHED_OBSIDIAN_BRICK_SLAB))
                .group("chiseled_obsidian").save(exporter, Phantasm.MOD.makeID("chiseled_obsidian"));


        // Crystal Tiles
        offerTilesRecipe(exporter, ModBlocks.CRYSTAL_TILES, 2, ModBlocks.CRYSTAL_SHARD, Blocks.END_STONE);
        // Crystal Block
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRYSTAL_BLOCK, ModBlocks.CRYSTAL_SHARD);
        // Crystal Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CRYSTAL_PILLAR, ModBlocks.CRYSTAL_TILE_SLAB);
        // Crystal Glass
        offerTilesRecipe(exporter, ModBlocks.CRYSTAL_GLASS, 2, ModBlocks.CRYSTAL_SHARD, Blocks.GLASS);

        // Void Crystal Tiles
        offerTilesRecipe(exporter, ModBlocks.VOID_CRYSTAL_TILES, 2, ModBlocks.VOID_CRYSTAL_SHARD, Blocks.END_STONE);
        // Void Crystal Block
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_CRYSTAL_BLOCK, ModBlocks.VOID_CRYSTAL_SHARD);
        // Void Crystal Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.VOID_CRYSTAL_PILLAR, ModBlocks.VOID_CRYSTAL_TILE_SLAB);
        // Void Crystal Glass
        offerTilesRecipe(exporter, ModBlocks.VOID_CRYSTAL_GLASS, 2, ModBlocks.VOID_CRYSTAL_SHARD, Blocks.GLASS);


        // Crystalline Sword
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.CRYSTALLINE_SWORD)
                .pattern("C")
                .pattern("V")
                .pattern("S")
                .define('C', ModBlocks.CRYSTAL_BLOCK).define('V', ModBlocks.VOID_CRYSTAL_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK), has(ModBlocks.VOID_CRYSTAL_BLOCK))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_sword").save(exporter, Phantasm.MOD.makeID("crystalline_sword"));
        // Crystalline Shovel
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_SHOVEL)
                .pattern("V")
                .pattern("S")
                .pattern("S")
                .define('V', ModBlocks.VOID_CRYSTAL_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK), has(ModBlocks.VOID_CRYSTAL_BLOCK))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_shovel").save(exporter, Phantasm.MOD.makeID("crystalline_shovel"));
        // Crystalline Pickaxe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_PICKAXE)
                .pattern("CVC")
                .pattern(" S ")
                .pattern(" S ")
                .define('C', ModBlocks.CRYSTAL_BLOCK).define('V', ModBlocks.VOID_CRYSTAL_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK), has(ModBlocks.VOID_CRYSTAL_BLOCK))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_pickaxe").save(exporter, Phantasm.MOD.makeID("crystalline_pickaxe"));
        // Crystalline Axe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_AXE)
                .pattern("CV")
                .pattern("CS")
                .pattern(" S")
                .define('C', ModBlocks.CRYSTAL_BLOCK).define('V', ModBlocks.VOID_CRYSTAL_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK), has(ModBlocks.VOID_CRYSTAL_BLOCK))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_axe").save(exporter, Phantasm.MOD.makeID("crystalline_axe"));
        // Crystalline Hoe
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CRYSTALLINE_HOE)
                .pattern("CV")
                .pattern(" S")
                .pattern(" S")
                .define('C', ModBlocks.CRYSTAL_BLOCK).define('V', ModBlocks.VOID_CRYSTAL_BLOCK)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.VOID_CRYSTAL_BLOCK), has(ModBlocks.VOID_CRYSTAL_BLOCK))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .group("crystalline_hoe").save(exporter, Phantasm.MOD.makeID("crystalline_hoe"));

        // Delayer
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.DELAYER)
                .pattern("RCT")
                .pattern("SSS")
                .define('C', ModBlocks.CRYSTAL_BLOCK)
                .define('T', Items.REDSTONE_TORCH)
                .define('R', Items.REDSTONE)
                .define('S', Items.STONE)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .group("delayer").save(exporter, Phantasm.MOD.makeID("delayer"));
        // Splitter
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.SPLITTER)
                .pattern(" T ")
                .pattern("TCT")
                .pattern("SSS")
                .define('C', ModBlocks.CRYSTAL_BLOCK)
                .define('T', Items.REDSTONE_TORCH)
                .define('S', Items.STONE)
                .unlockedBy(getHasName(ModBlocks.CRYSTAL_BLOCK), has(ModBlocks.CRYSTAL_BLOCK))
                .group("splitter").save(exporter, Phantasm.MOD.makeID("splitter"));

        // Pream Planks
        planksFromLogs(exporter, ModBlocks.PREAM_PLANKS, ModTags.Items.PREAM_LOGS, 4);
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PREAM_WOOD,
                Ingredient.of(ModBlocks.PREAM_LOG))
                .unlockedBy(getHasName(ModBlocks.PREAM_LOG), has(ModBlocks.PREAM_LOG))
                .group("pream_wood").save(exporter, Phantasm.MOD.makeID("pream_wood"));
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STRIPPED_PREAM_WOOD,
                Ingredient.of(ModBlocks.STRIPPED_PREAM_LOG))
                .unlockedBy(getHasName(ModBlocks.STRIPPED_PREAM_LOG), has(ModBlocks.STRIPPED_PREAM_LOG))
                .group("stripped_pream_wood").save(exporter, Phantasm.MOD.makeID("stripped_pream_wood"));

        // Pream Hanging Sign
        hangingSign(exporter, ModItems.PREAM_HANGING_SIGN, ModBlocks.STRIPPED_PREAM_LOG);
        // Pream Door
        doorBuilder(ModBlocks.PREAM_DOOR, Ingredient.of(ModBlocks.PREAM_PLANKS))
                .unlockedBy(getHasName(ModBlocks.PREAM_PLANKS), has(ModBlocks.PREAM_PLANKS))
                .save(exporter);
        //Pream Trapdoor
        trapdoorBuilder(ModBlocks.PREAM_TRAPDOOR, Ingredient.of(ModBlocks.PREAM_PLANKS))
                .unlockedBy(getHasName(ModBlocks.PREAM_PLANKS), has(ModBlocks.PREAM_PLANKS))
                .save(exporter);

        // Raw Purpur Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_BRICKS,
                Ingredient.of(ModBlocks.RAW_PURPUR))
                .unlockedBy(getHasName(ModBlocks.RAW_PURPUR), has(ModBlocks.RAW_PURPUR))
                .group("raw_purpur_bricks").save(exporter, Phantasm.MOD.makeID("raw_purpur_bricks"));
        // Raw Purpur Tiles
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_TILES, 4)
                .pattern("AB").pattern("BA")
                .define('A', ModBlocks.RAW_PURPUR).define('B', Blocks.END_STONE)
                .unlockedBy(getHasName(ModBlocks.RAW_PURPUR), has(ModBlocks.RAW_PURPUR))
                .unlockedBy(getHasName(Blocks.END_STONE), has(Blocks.END_STONE))
                .group("raw_purpur_tiles").save(exporter, Phantasm.MOD.makeID("raw_purpur_tiles"));
        // Raw Purpur Pillar
        mosaicBuilder(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_PURPUR_PILLAR, ModBlocks.RAW_PURPUR_BRICK_SLAB);

        // Purpur Wall
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_WALL, 6)
                .define('#', Blocks.PURPUR_BLOCK)
                .pattern("###").pattern("###")
                .group("purpur_wall")
                .unlockedBy(getHasName(Blocks.PURPUR_BLOCK),has(Blocks.PURPUR_BLOCK))
                .save(exporter);
        // Purpur Lamp
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_LAMP, 3)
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
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.OBLIVION, ModBlocks.OBLIVINE);

        // Chorus Fruit Salad
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CHORUS_FRUIT_SALAD)
                .requires(ModItems.PREAM_BERRY)
                .requires(ModItems.OBLIFRUIT)
                .requires(Items.CHORUS_FRUIT, 2)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModItems.PREAM_BERRY), has(ModItems.PREAM_BERRY))
                .unlockedBy(getHasName(ModItems.OBLIFRUIT), has(ModItems.OBLIFRUIT))
                .group("chorus_fruit_salad").save(exporter, Phantasm.MOD.makeID("chorus_fruit_salad"));

        // Crystal Flowers to Shards
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.CRYSTAL_SHARD)
                .requires(Ingredient.of(ModTags.Items.CRYSTAL_FLOWERS))
                .unlockedBy("has_crystal_flower", has(ModTags.Items.CRYSTAL_FLOWERS))
                .group("crystal_flower").save(exporter, Phantasm.MOD.makeID("crystal_flower"));

        // Behemoth Meat Cooking
        simpleCookingRecipe(exporter, "furnace", SimpleCookingSerializer.SMELTING_RECIPE, 200,
                ModItems.BEHEMOTH_MEAT, ModItems.BEHEMOTH_STEAK, 5);
        simpleCookingRecipe(exporter, "smoker", SimpleCookingSerializer.SMOKING_RECIPE, 100,
                ModItems.BEHEMOTH_MEAT, ModItems.BEHEMOTH_STEAK, 5);
        simpleCookingRecipe(exporter, "campfire", SimpleCookingSerializer.CAMPFIRE_COOKING_RECIPE, 500,
                ModItems.BEHEMOTH_MEAT, ModItems.BEHEMOTH_STEAK, 5);

        // Pomb
        threeByThreePacker(exporter, RecipeCategory.FOOD, ModBlocks.POMB, ModItems.POMB_SLICE);
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ModBlocks.POMB)
                .pattern("AAA")
                .pattern("A#A")
                .pattern("AAA")
                .define('A', ModBlocks.ACIDIC_MASS)
                .define('#', Ingredient.of(Items.MELON, Items.PUMPKIN))
                .unlockedBy(getHasName(ModBlocks.ACIDIC_MASS), has(ModBlocks.ACIDIC_MASS))
                .group("pomb").save(exporter, Phantasm.MOD.makeID("pomb_from_acidic_mass"));

        // Pop Rock Candy
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.POP_ROCK_CANDY, 2)
                .requires(ModItems.POMB_SLICE)
                .requires(ModBlocks.CIRITE)
                .requires(ModBlocks.ACIDIC_MASS)
                .requires(Items.SUGAR)
                .unlockedBy(getHasName(ModItems.POMB_SLICE), has(ModItems.POMB_SLICE))
                .group("pop_rock_candy").save(exporter, Phantasm.MOD.makeID("pop_rock_candy"));

        // Cirite Bricks
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CIRITE_BRICKS,
                Ingredient.of(ModBlocks.CIRITE))
                .unlockedBy(getHasName(ModBlocks.CIRITE), has(ModBlocks.CIRITE))
                .group("cirite_bricks").save(exporter, Phantasm.MOD.makeID("cirite_bricks"));
        // Cirite Pillar
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CIRITE_PILLAR, 2)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.CIRITE_BRICKS)
                .unlockedBy(getHasName(ModBlocks.CIRITE_BRICKS), has(ModBlocks.CIRITE_BRICKS))
                .group("cirite_pillar").save(exporter, Phantasm.MOD.makeID("cirite_pillar"));
        // Chiseled Cirite
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_CIRITE)
                .pattern("O")
                .pattern("O")
                .define('O', ModBlocks.CIRITE_BRICK_SLAB)
                .unlockedBy(getHasName(ModBlocks.CIRITE_BRICK_SLAB), has(ModBlocks.CIRITE_BRICK_SLAB))
                .group("chiseled_cirite").save(exporter, Phantasm.MOD.makeID("chiseled_cirite"));

        // Cirite Iron Ore
        simpleCookingRecipe(exporter, "furnace", SimpleCookingSerializer.SMELTING_RECIPE, 200,
                ModBlocks.CIRITE_IRON_ORE, Items.IRON_INGOT, 5);
        simpleCookingRecipe(exporter, "blast_furnace", SimpleCookingSerializer.BLASTING_RECIPE, 100,
                ModBlocks.CIRITE_IRON_ORE, Items.IRON_INGOT, 5);

        // Dralgae to Acidic Mass or Obsidian
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ACIDIC_MASS, ModBlocks.DRALGAE);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.OBSIDIAN, 2)
                .pattern("###")
                .pattern("#O#")
                .pattern("###")
                .define('#', ModBlocks.DRALGAE)
                .define('O', Blocks.OBSIDIAN)
                .unlockedBy(getHasName(ModBlocks.DRALGAE), has(ModBlocks.DRALGAE))
                .unlockedBy(getHasName(Blocks.OBSIDIAN), has(Blocks.OBSIDIAN))
                .group("obsidian").save(exporter, Phantasm.MOD.makeID("obsidian"));

        // Choral Blocks
        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHORAL_BLOCK, ModBlocks.CHORAL_FAN);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.SUBWOOFER_BLOCK)
                .pattern("F##")
                .pattern("FO#")
                .pattern("F##")
                .define('#', ModBlocks.CHORAL_BLOCK)
                .define('F', ModBlocks.CHORAL_FAN)
                .define('O', Blocks.NOTE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CHORAL_BLOCK), has(ModBlocks.CHORAL_BLOCK))
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN), has(ModBlocks.CHORAL_FAN))
                .group("subwoofer_block").save(exporter, Phantasm.MOD.makeID("subwoofer_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.JUKEBOX)
                .pattern("###")
                .pattern("#C#")
                .pattern("###")
                .define('C', ModBlocks.CHORAL_BLOCK)
                .define('#', ItemTags.PLANKS)
                .unlockedBy(getHasName(ModBlocks.CHORAL_BLOCK), has(ModBlocks.CHORAL_BLOCK))
                .group("jukebox").save(exporter, Phantasm.MOD.makeID("jukebox"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.NOTE_BLOCK)
                .pattern("###")
                .pattern("#C#")
                .pattern("###")
                .define('C', ModBlocks.CHORAL_FAN)
                .define('#', ItemTags.PLANKS)
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN), has(ModBlocks.CHORAL_FAN))
                .group("note_block").save(exporter, Phantasm.MOD.makeID("note_block"));

        // Choral Arrow
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.CHORAL_ARROW, 6)
                .pattern(" I ")
                .pattern(" F ")
                .pattern(" F ")
                .define('I', Items.IRON_INGOT)
                .define('F', ModBlocks.CHORAL_FAN)
                .unlockedBy(getHasName(ModBlocks.CHORAL_FAN), has(ModBlocks.CHORAL_FAN))
                .group("choral_arrow").save(exporter, Phantasm.MOD.makeID("choral_arrow"));

        // Eggs Nihilo
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.EGGS_NIHILO)
                .requires(ModItems.OBLIFRUIT, 5)
                .requires(Items.DRAGON_EGG)
                .requires(ModBlocks.FALLEN_STAR)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(Items.DRAGON_EGG), has(Items.DRAGON_EGG))
                .group("eggs_nihilo").save(exporter, Phantasm.MOD.makeID("eggs_nihilo"));
    }
}
