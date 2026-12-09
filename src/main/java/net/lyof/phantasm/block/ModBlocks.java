package net.lyof.phantasm.block;

import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import net.lcc.sollib.api.common.registry.data.block.BlockModel;
import net.lcc.sollib.api.common.registry.holder.BlockHolder;
import net.lcc.sollib.api.common.registry.holder.ItemHolder;
import net.lcc.sollib.api.common.registry.holder.WoodSetHolder;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.custom.*;
import net.lyof.phantasm.block.custom.DirectionalBlock;
import net.lyof.phantasm.item.ModItems;
import net.lyof.phantasm.setup.ModTags;
import net.lyof.phantasm.world.feature.custom.tree.PreamSaplingGenerator;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

public class ModBlocks {
    public static void register() {
        CRYSTAL_GLASS.getBlockSet().put(BlockModel.PANE, CRYSTAL_GLASS_PANE);
        VOID_CRYSTAL_GLASS.getBlockSet().put(BlockModel.PANE, VOID_CRYSTAL_GLASS_PANE);

        PREAM.getLog().getBlockSet().put(BlockModel.WOOD, PREAM.getWood());
        PREAM.getStrippedLog().getBlockSet().put(BlockModel.WOOD, PREAM.getStrippedWood());
    }

    private static BlockHolder register(String name, Supplier<Block> block) {
        return Phantasm.MOD.register(BlockHolder.class, name, block);
    }

    // Block Settings
    private static FabricBlockSettings copy(FabricBlockSettings original) {
        return FabricBlockSettings.copyOf(original);
    }

    private static FabricBlockSettings copy(Block original) {
        return FabricBlockSettings.copyOf(original);
    }


    private static final FabricBlockSettings crystalMaterial =
            copy(Blocks.DIAMOND_ORE).luminance(4).emissiveLighting((a, b, c) -> true)
                    .nonOpaque();
    private static final FabricBlockSettings crystalGlassMaterial =
            FabricBlockSettings.of().emissiveLighting(Blocks::always).strength(0.75f).luminance(4)
            .nonOpaque().mapColor(MapColor.COLOR_LIGHT_BLUE).sounds(SoundType.GLASS)
            .allowsSpawning(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never).solidBlock(Blocks::never);

    private static final FabricBlockSettings polishedObsidianMaterial =
            copy(Blocks.OBSIDIAN).strength(7);

    private static final FabricBlockSettings preamWoodMaterial =
            copy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_BROWN);
    private static final FabricBlockSettings preamPlankMaterial =
            copy(Blocks.OAK_PLANKS).mapColor(MapColor.TERRACOTTA_YELLOW);
    private static final FabricBlockSettings preamPassableMaterial =
            copy(Blocks.OAK_SIGN).mapColor(MapColor.TERRACOTTA_YELLOW);
    private static final FabricBlockSettings preamLeafMaterial =
            copy(Blocks.OAK_LEAVES).mapColor(MapColor.COLOR_PURPLE);

    private static final FabricBlockSettings rawPurpurMaterial =
            copy(Blocks.BLACKSTONE).mapColor(MapColor.TERRACOTTA_PURPLE);

    private static final FabricBlockSettings oblivionMaterial =
            copy(Blocks.MOSS_BLOCK).mapColor(MapColor.COLOR_BLACK);

    public static final BlockSetType preamSetType = new BlockSetType("pream");
    public static final WoodType preamWoodType = new WoodTypeBuilder().register(Phantasm.MOD.makeID("pream"), preamSetType);
    //


    public static final BlockHolder FALLEN_STAR = register("fallen_star",
            () -> new Block(copy(Blocks.DIAMOND_BLOCK).mapColor(MapColor.CLAY).luminance(15)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.WITHER_IMMUNE, BlockTags.NEEDS_STONE_TOOL, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withModel(BlockModel.CUBE)
            .withItem();

    // Polished Obsidian Blockset
    public static final BlockHolder POLISHED_OBSIDIAN = register("polished_obsidian",
            () -> new Block(polishedObsidianMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, ModTags.Blocks.END_CRYSTAL_PLACEABLE_ON, BlockTags.NEEDS_IRON_TOOL, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem().withModel(BlockModel.CUBE);
    // TODO: stairs and slabs are no longer cutout, is that an issue?
    public static final BlockHolder POLISHED_OBSIDIAN_BRICKS = register("polished_obsidian_bricks",
            () -> new Block(polishedObsidianMaterial))
            .withItem()
            .withSetPrefix("polished_obsidian_brick").withStairs().withSlab()
            .propagate(it -> it.dropsSelf().withTags(BlockTags.DRAGON_IMMUNE, ModTags.Blocks.END_CRYSTAL_PLACEABLE_ON, BlockTags.NEEDS_IRON_TOOL, BlockTags.MINEABLE_WITH_PICKAXE));
    public static final BlockHolder POLISHED_OBSIDIAN_PILLAR = register("polished_obsidian_pillar",
            () -> new RotatedPillarBlock(polishedObsidianMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, ModTags.Blocks.END_CRYSTAL_PLACEABLE_ON, BlockTags.NEEDS_IRON_TOOL, BlockTags.MINEABLE_WITH_PICKAXE)
            .withModel(BlockModel.PILLAR)
            .dropsSelf().withItem();
    public static final BlockHolder CHISELED_OBSIDIAN = register("chiseled_obsidian",
            () -> new FacingBlock(polishedObsidianMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, ModTags.Blocks.END_CRYSTAL_PLACEABLE_ON, BlockTags.NEEDS_IRON_TOOL, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem();

    public static final BlockHolder CHALLENGE_RUNE = register("challenge_rune",
            () -> new ChallengeRuneBlock(FabricBlockSettings.of().mapColor(DyeColor.GRAY)
                    .pushReaction(PushReaction.BLOCK)
                    .strength(100, 1200)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem();

    public static final BlockHolder CRYSTAL_SHARD = register("crystal_shard",
            () -> new CrystalShardBlock(copy(crystalMaterial).luminance(7).sound(SoundType.GLASS)))
            .withItem(it -> it.withModel(ModelTemplates.FLAT_ITEM)
                    .withTags(ConventionalItemTags.GEMS))
            .withTags(BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().cutout();
    public static final BlockHolder VOID_CRYSTAL_SHARD = register("void_crystal_shard",
            () -> new CrystalShardBlock(copy(crystalMaterial).sound(SoundType.GLASS)))
            .withItem(it -> it.withModel(ModelTemplates.FLAT_ITEM)
                    .withTags(ConventionalItemTags.GEMS))
            .withTags(BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().cutout();

    // Crystal Blockset
    public static final BlockHolder CRYSTAL_BLOCK = register("crystal_block",
            () -> new Block(crystalMaterial))
            .withModel(BlockModel.CUBE).withTags(BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem();
    public static final BlockHolder CRYSTAL_TILES = register("crystal_tiles",
            () -> new Block(crystalMaterial))
            .withItem()
            .withSetPrefix("crystal_tile").withStairs().withSlab()
            .propagate(it -> it.dropsSelf().withTags(BlockTags.MINEABLE_WITH_PICKAXE));
    public static final BlockHolder CRYSTAL_PILLAR = register("crystal_pillar",
            () -> new RotatedPillarBlock(crystalMaterial))
            .withTags(BlockTags.MINEABLE_WITH_PICKAXE).dropsSelf().withItem();

    public static final BlockHolder CRYSTAL_GLASS = register("crystal_glass",
            () -> new GlassBlock(crystalGlassMaterial))
            .withTags(ConventionalBlockTags.GLASS_BLOCKS)
            .withItem(it -> it.withTags(ConventionalItemTags.GLASS_BLOCKS))
            .cutout().dropsSelf();
    public static final BlockHolder CRYSTAL_GLASS_PANE = register("crystal_glass_pane",
            () -> new IronBarsBlock(crystalGlassMaterial))
            .withTags(ConventionalBlockTags.GLASS_BLOCKS)
            .withItem(it -> it.withTags(ConventionalItemTags.GLASS_BLOCKS))
            .cutout().dropsSelf();

    // Void Crystal Blockset
    public static final BlockHolder VOID_CRYSTAL_BLOCK = register("void_crystal_block",
            () -> new Block(crystalMaterial))
            .withModel(BlockModel.CUBE).withTags(BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem();
    public static final BlockHolder VOID_CRYSTAL_TILES = register("void_crystal_tiles",
            () -> new Block(crystalMaterial))
            .withItem()
            .withSetPrefix("void_crystal_tile").withStairs().withSlab()
            .propagate(it -> it.dropsSelf().withTags(BlockTags.MINEABLE_WITH_PICKAXE));
    public static final BlockHolder VOID_CRYSTAL_PILLAR = register("void_crystal_pillar",
            () -> new RotatedPillarBlock(crystalMaterial))
            .withTags(BlockTags.MINEABLE_WITH_PICKAXE).dropsSelf().withItem();

    public static final BlockHolder VOID_CRYSTAL_GLASS = register("void_crystal_glass",
            () -> new GlassBlock(crystalGlassMaterial))
            .withTags(ConventionalBlockTags.GLASS_BLOCKS)
            .withItem(it -> it.withTags(ConventionalItemTags.GLASS_BLOCKS))
            .cutout().dropsSelf();
    public static final BlockHolder VOID_CRYSTAL_GLASS_PANE = register("void_crystal_glass_pane",
            () -> new IronBarsBlock(crystalGlassMaterial))
            .withTags(ConventionalBlockTags.GLASS_BLOCKS)
            .withItem(it -> it.withTags(ConventionalItemTags.GLASS_BLOCKS))
            .cutout().dropsSelf();

    // Crystal Redstone Components
    public static final BlockHolder DELAYER = register("delayer",
            () -> new DelayerBlock(copy(Blocks.REPEATER)))
            .cutout().dropsSelf().withItem(it -> it.withModel(ModelTemplates.FLAT_ITEM));

    public static final BlockHolder SPLITTER = register("splitter",
            () -> new SplitterBlock(copy(Blocks.REPEATER)))
            .cutout().dropsSelf().withItem(it -> it.withModel(ModelTemplates.FLAT_ITEM));

    // Pream Blockset
    public static final WoodSetHolder PREAM = Phantasm.MOD.register(WoodSetHolder.class, "pream",
            WoodSetHolder.of(preamSetType, preamWoodType, preamWoodMaterial, preamPlankMaterial, preamPassableMaterial, ModTags.Items.PREAM_LOGS));

    public static final BlockHolder PREAM_LEAVES = register("pream_leaves",
            () -> new LeavesBlock(preamLeafMaterial))
            .withTags(BlockTags.LEAVES, ModTags.Blocks.HANGING_PREAM_LEAVES_GROWABLE_ON, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.LEAVES))
            .withFlammability(5, 30)
            .withModel(BlockModel.CUBE).cutout();
    public static final BlockHolder HANGING_PREAM_LEAVES = register("hanging_pream_leaves",
            () -> new HangingFruitBlock(copy(preamLeafMaterial).collidable(false).breakInstantly(),
                    ModItems.PREAM_BERRY::get,
                    ModTags.Blocks.HANGING_PREAM_LEAVES_GROWABLE_ON,
                    Block.box(0, 8, 0, 16, 16, 16)))
            .withTags(BlockTags.LEAVES, BlockTags.MINEABLE_WITH_HOE)
            .withItem(it -> it.withTags(ItemTags.FLOWERS).withModel(ModelTemplates.FLAT_ITEM))
            .withFlammability(5, 30).cutout();

    public static final BlockHolder PREAM_SAPLING = register("pream_sapling",
            () -> new SaplingBlock(new PreamSaplingGenerator(), copy(Blocks.OAK_SAPLING).mapColor(MapColor.COLOR_PURPLE)))
            .withModel(BlockModel.CROSS).cutout()
            .withTags(BlockTags.SAPLINGS, ModTags.Blocks.END_PLANTS)
            .withItem(it -> it.withTags(ItemTags.SAPLINGS))
            .dropsSelf();

    public static final BlockHolder POTTED_PREAM_SAPLING = register("potted_pream_sapling",
            () -> Blocks.flowerPot(PREAM_SAPLING.get()))
            .withModel(BlockModel.CROSS_POTTED).cutout()
            .withTags(BlockTags.FLOWER_POTS);

    public static BlockHolder PREAM_CABINET = null;

    // Vivid Nihilium
    public static final BlockHolder VIVID_NIHILIUM = register("vivid_nihilium",
            () -> new NihiliumBlock(copy(Blocks.END_STONE).mapColor(MapColor.WARPED_NYLIUM).randomTicks()))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE, ModTags.Blocks.END_PLANTS_GROWABLE_ON)
            .cutout().withItem();

    public static final BlockHolder TALL_VIVID_NIHILIS = register("tall_vivid_nihilis",
            () -> new DoublePlantBlock(copy(Blocks.WARPED_ROOTS).mapColor(MapColor.WARPED_NYLIUM).replaceable()))
            .withTags(ModTags.Blocks.END_PLANTS)
            .cutout().withItem();
    public static final BlockHolder VIVID_NIHILIS = register("vivid_nihilis",
            () -> new NihilisBlock(TALL_VIVID_NIHILIS.get(), copy(Blocks.WARPED_ROOTS).mapColor(MapColor.WARPED_NYLIUM).replaceable()))
            .withModel(BlockModel.CROSS).withTags(ModTags.Blocks.END_PLANTS)
            .cutout().withItem(ItemHolder::withBlockModel);

    public static final BlockHolder STARFLOWER = register("starflower",
            () -> new FlowerBlock(MobEffects.NIGHT_VISION, 100, copy(Blocks.WARPED_ROOTS).mapColor(MapColor.COLOR_LIGHT_BLUE).breakInstantly().luminance(5).emissiveRendering(Blocks::always)))
            .dropsSelf().cutout()
            .withItem(it -> it.withTags(ModTags.Items.CRYSTAL_FLOWERS, ItemTags.SMALL_FLOWERS).withBlockModel())
            .withTags(ModTags.Blocks.END_PLANTS);

    // Raw Purpur
    public static final BlockHolder RAW_PURPUR = register("raw_purpur",
            () -> new Block(rawPurpurMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem(it -> it.withTags(ItemTags.STONE_CRAFTING_MATERIALS, ItemTags.STONE_TOOL_MATERIALS))
            .dropsSelf().withModel(BlockModel.CUBE);
    public static final BlockHolder RAW_PURPUR_COAL_ORE = register("raw_purpur_coal_ore",
            () -> new Block(copy(rawPurpurMaterial).mapColor(MapColor.DEEPSLATE)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.COAL_ORES, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem(it -> it.withTags(ItemTags.COAL_ORES))
            .withModel(BlockModel.CUBE);

    public static final BlockHolder RAW_PURPUR_BRICKS = register("raw_purpur_bricks",
            () -> new Block(polishedObsidianMaterial))
            .withItem()
            .withSetPrefix("raw_purpur_brick").withStairs().withSlab().withWall()
            .propagate(it -> it.dropsSelf().withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE));

    public static final BlockHolder RAW_PURPUR_TILES = register("raw_purpur_tiles",
            () -> new Block(rawPurpurMaterial))
            .withModel(BlockModel.CUBE)
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem();
    public static final BlockHolder RAW_PURPUR_PILLAR = register("raw_purpur_pillar",
            () -> new RotatedPillarBlock(rawPurpurMaterial))
            .withModel(BlockModel.PILLAR)
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem();

    public static final BlockHolder PURPUR_WALL = register("purpur_wall",
            () -> new WallBlock(copy(Blocks.PURPUR_BLOCK)))
            .withTags(BlockTags.WALLS, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem(it -> it.withTags(ItemTags.WALLS))
            .dropsSelf();
    public static final BlockHolder PURPUR_LAMP = register("purpur_lamp",
            () -> new Block(copy(Blocks.PURPUR_BLOCK).luminance(15)))
            .withTags(BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().withItem(ItemHolder::withBlockModel);

    // Oblivion
    public static final BlockHolder OBLIVION = register("oblivion",
            () -> new Block(oblivionMaterial))
            .withTags(ModTags.Blocks.OBLIVINE_GROWABLE_ON, ModTags.Blocks.END_PLANTS_GROWABLE_ON, BlockTags.MINEABLE_WITH_HOE)
            .dropsSelf().withItem()
            .withModel(BlockModel.CUBE);

    public static final BlockHolder OBLIVINE = register("oblivine",
            () -> new HangingFruitBlock(copy(oblivionMaterial).breakInstantly().collidable(false),
                    ModItems.OBLIFRUIT::get,
                    ModTags.Blocks.OBLIVINE_GROWABLE_ON,
                    Block.box(2, 0, 2, 14, 16, 14)))
            .withTags(ModTags.Blocks.OBLIVINE_GROWABLE_ON, BlockTags.CLIMBABLE)
            .dropsSelf().withItem().cutout();

    public static final BlockHolder CRYSTALILY = register("crystalily",
            () -> new HangingPlantBlock(copy(oblivionMaterial).mapColor(MapColor.COLOR_LIGHT_BLUE).breakInstantly().luminance(7).emissiveRendering((a, b, c) -> true),
                    ModTags.Blocks.OBLIVINE_GROWABLE_ON,
                    Block.box(0, 8, 0, 16, 16, 16)))
            .dropsSelf().cutout()
            .withTags(ModTags.Blocks.END_PLANTS)
            .withItem(it -> it.withBlockModel().withTags(ModTags.Items.CRYSTAL_FLOWERS, ItemTags.FLOWERS));


    private static final FabricBlockSettings acidicMassMaterial =
            copy(Blocks.MOSS_BLOCK).mapColor(MapColor.WARPED_HYPHAE).strength(1.8f);

    private static final FabricBlockSettings pombMaterial =
            copy(Blocks.MELON).mapColor(MapColor.WARPED_HYPHAE).strength(1.5f);

    private static final FabricBlockSettings ciriteMaterial =
            copy(Blocks.SANDSTONE).strength(2f).resistance(0.2f).slipperiness(1);

    // Acidic Nihilium
    public static final BlockHolder ACIDIC_NIHILIUM = register("acidic_nihilium",
            () -> new NihiliumBlock(copy(Blocks.END_STONE).mapColor(MapColor.TERRACOTTA_PINK).randomTicks()))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE, ModTags.Blocks.END_PLANTS_GROWABLE_ON)
            .cutout().withItem();

    public static final BlockHolder TALL_ACIDIC_NIHILIS = register("tall_acidic_nihilis",
            () -> new DoublePlantBlock(copy(Blocks.WARPED_ROOTS).mapColor(MapColor.TERRACOTTA_PINK).replaceable()))
            .withTags(ModTags.Blocks.END_PLANTS)
            .cutout().withItem();
    public static final BlockHolder ACIDIC_NIHILIS = register("acidic_nihilis",
            () -> new NihilisBlock(TALL_ACIDIC_NIHILIS.get(), copy(Blocks.WARPED_ROOTS).mapColor(MapColor.TERRACOTTA_PINK).replaceable()))
            .withModel(BlockModel.CROSS).withTags(ModTags.Blocks.END_PLANTS)
            .cutout().withItem(ItemHolder::withBlockModel);

    public static final BlockHolder DRAGON_MINT = register("dragon_mint",
            () -> new DragonMintBlock(copy(Blocks.WARPED_ROOTS).mapColor(MapColor.CRIMSON_STEM).sound(SoundType.CHERRY_LEAVES)
                    .offsetType(BlockBehaviour.OffsetType.NONE)
                    .lightLevel(state -> state.getValue(HangingFruitBlock.HAS_FRUIT) ? 9 : 0).randomTicks()))
            .withItem(it -> it.withTags(ItemTags.FLOWERS))
            .withTags(ModTags.Blocks.END_PLANTS)
            .cutout();

    public static final BlockHolder ACIDIC_MASS = register("acidic_mass",
            () -> new AcidicMassBlock(acidicMassMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_HOE, ModTags.Blocks.END_PLANTS_GROWABLE_ON)
            .withModel(BlockModel.ROTATABLE).dropsSelf().withItem();

    public static final BlockHolder DRALGAE = register("dralgae",
            () -> new PillaringPlantBlock(FabricBlockSettings.of().noCollission().instabreak().sound(SoundType.ROOTS).pushReaction(PushReaction.DESTROY).mapColor(MapColor.CRIMSON_HYPHAE),
                    ModTags.Blocks.DRALGAE_GROWABLE_ON,
                    Block.box(5, 0, 5, 11, 16, 11)))
            .withModel(BlockModel.CROSS).dropsSelf()
            .withTags(ModTags.Blocks.DRALGAE_GROWABLE_ON, BlockTags.CLIMBABLE)
            .cutout().withItem();
    public static final BlockHolder POMB = register("pomb",
            () -> new PombBlock(pombMaterial))
            .withTags(BlockTags.SWORD_EFFICIENT, BlockTags.MINEABLE_WITH_AXE).withItem(ItemHolder::withBlockModel);

    public static final BlockHolder CIRITE = register("cirite",
            () -> new Block(ciriteMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem(it -> it.withTags(ItemTags.STONE_CRAFTING_MATERIALS, ItemTags.STONE_TOOL_MATERIALS))
            .dropsSelf().withModel(BlockModel.CUBE);
    public static final BlockHolder CIRITE_IRON_ORE = register("cirite_iron_ore",
            () -> new DropExperienceBlock(ciriteMaterial, UniformInt.of(1, 4)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.IRON_ORES, BlockTags.NEEDS_STONE_TOOL, BlockTags.MINEABLE_WITH_PICKAXE)
            .withItem(it -> it.withTags(ItemTags.IRON_ORES))
            .withModel(BlockModel.CUBE);
    public static final BlockHolder CIRITE_BRICKS = register("cirite_bricks",
            () -> new Block(polishedObsidianMaterial))
            .withItem()
            .withSetPrefix("cirite_brick").withStairs().withSlab().withWall()
            .propagate(it -> it.dropsSelf().withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE));
    public static final BlockHolder CIRITE_PILLAR = register("cirite_pillar",
            () -> new RotatedPillarBlock(ciriteMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withModel(BlockModel.PILLAR)
            .dropsSelf().withItem();
    public static final BlockHolder CHISELED_CIRITE = register("chiseled_cirite",
            () -> new Block(ciriteMaterial))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withModel(BlockModel.CUBE).dropsSelf().withItem();

    // Choral
    public static final BlockHolder CHORAL_BLOCK = register("choral_block",
            () -> new Block(copy(Blocks.BRAIN_CORAL_BLOCK).mapColor(MapColor.SNOW)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .withModel(BlockModel.CUBE).dropsSelf().withItem();
    public static final BlockHolder CHORAL_FAN = register("choral_fan",
            () -> new DirectionalBlock(copy(Blocks.BRAIN_CORAL_FAN).mapColor(MapColor.SNOW)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().cutout().withItem();
    public static final BlockHolder DORMANT_POLYPPIE = register("dormant_polyppie",
            () -> new DormantPolyppieBlock(copy(Blocks.BRAIN_CORAL_BLOCK).mapColor(MapColor.SNOW)))
            .withTags(BlockTags.DRAGON_IMMUNE, BlockTags.MINEABLE_WITH_PICKAXE)
            .dropsSelf().cutout().withItem(ItemHolder::withBlockModel);

    public static final BlockHolder SUBWOOFER_BLOCK = register("subwoofer_block",
            () -> new SubwooferBlock(copy(Blocks.NOTE_BLOCK).mapColor(MapColor.SNOW)))
            .withTags(BlockTags.MINEABLE_WITH_AXE).dropsSelf().withItem(ItemHolder::withBlockModel);

    public static final BlockHolder EGGS_NIHILO = register("eggs_nihilo",
            () -> new EggsNihiloBlock(copy(Blocks.CAKE).strength(10, -1).mapColor(MapColor.COLOR_BLACK).randomTicks()))
            .cutout();
}
