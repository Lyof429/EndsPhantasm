package net.lyof.phantasm.setup;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.lyof.phantasm.Phantasm;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Tuple;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModRegistry {
    public static class BlockBuilder {
        protected BlockBuilder(ResourceLocation id, Block block, Supplier<Item> item) {
            this.id = id;
            this.block = Registry.register(BuiltInRegistries.BLOCK, id, block);
            if (item != null)
                ModRegistry.ofItem(id.getPath(), item.get()).build();
        }

        public Block build() {
            BLOCKS.add(this.block);
            return this.block;
        }

        protected ResourceLocation id;
        protected Block block;

        public BlockBuilder drop() {
            return this.drop(this.block);
        }

        public BlockBuilder drop(ItemLike loot) {
            BLOCK_DROPS.putIfAbsent(this.block, loot);
            return this;
        }
        /*
        public BlockBuilder drop_silk(ItemConvertible loot) {
            BLOCK_SILK_DROPS.putIfAbsent(this.block, loot);
            return this;
        }

        public BlockBuilder drop_shears(ItemConvertible loot) {
            BLOCK_SHEARS_DROPS.putIfAbsent(this.block, loot);
            return this;
        }*/

        public BlockBuilder tag(TagKey<Block> tagname) {
            BLOCK_TAGS.putIfAbsent(tagname, new ArrayList<>());
            BLOCK_TAGS.get(tagname).add(this.block);
            return this;
        }

        @SafeVarargs
        public final BlockBuilder tag(TagKey<Block>... tags) {
            for (TagKey<Block> tagname : tags) {
                this.tag(tagname);
            }
            return this;
        }

        public BlockBuilder tagItem(TagKey<Item> tagname) {
            ITEM_TAGS.putIfAbsent(tagname, new ArrayList<>());
            ITEM_TAGS.get(tagname).add(this.block.asItem());
            return this;
        }

        @SafeVarargs
        public final BlockBuilder tagItem(TagKey<Item>... tags) {
            for (TagKey<Item> tagname : tags) {
                this.tagItem(tagname);
            }
            return this;
        }

        public BlockBuilder tool(String tool_material) {
            String[] needed = tool_material.split("_");

            if (needed[0].equals("stone")) this.tag(BlockTags.NEEDS_STONE_TOOL);
            if (needed[0].equals("iron")) this.tag(BlockTags.NEEDS_IRON_TOOL);
            if (needed[0].equals("diamond")) this.tag(BlockTags.NEEDS_DIAMOND_TOOL);

            if (needed[1].equals("pickaxe")) this.tag(BlockTags.MINEABLE_WITH_PICKAXE);
            if (needed[1].equals("axe")) this.tag(BlockTags.MINEABLE_WITH_AXE);
            if (needed[1].equals("shovel")) this.tag(BlockTags.MINEABLE_WITH_SHOVEL);
            if (needed[1].equals("hoe")) this.tag(BlockTags.MINEABLE_WITH_HOE);
            if (needed[1].equals("sword")) this.tag(BlockTags.SWORD_EFFICIENT);

            return this;
        }

        public BlockBuilder endPlant() {
            return this.tag(ModTags.Blocks.END_PLANTS);
        }

        public BlockBuilder endSoil() {
            return this.tag(ModTags.Blocks.END_PLANTS_GROWABLE_ON);
        }

        public BlockBuilder model() {
            return this.model(Models.CUBE);
        }

        public BlockBuilder model(Models model) {
            BLOCK_MODELS.putIfAbsent(model, new ArrayList<>());
            BLOCK_MODELS.get(model).add(this.block);
            return this;
        }

        public BlockBuilder model(ModelTemplate model) {
            ITEM_MODELS.put(this.block.asItem(), model);
            return this;
        }

        public BlockBuilder cutout() {
            BLOCK_CUTOUT.add(this.block);
            return this;
        }

        public BlockBuilder fuel(int duration) {
            ITEM_BURNABLE.put(this.block, duration);
            return this;
        }

        public BlockBuilder flammable(int duration, int spread) {
            BLOCK_FLAMMABLE.put(this.block, new Tuple<>(duration, spread));
            return this;
        }

        public BlockBuilder strip(Block stripped) {
            BLOCK_STRIPPED.putIfAbsent(this.block, stripped);
            return this;
        }
    }


    public static class ItemBuilder {
        protected ItemBuilder(ResourceLocation id, Item item) {
            this.id = id;
            this.item = Registry.register(BuiltInRegistries.ITEM, id, item);
        }

        public Item build() {
            ITEMS.add(this.item);
            return this.item;
        }

        protected ResourceLocation id;
        protected Item item;

        public ItemBuilder tag(TagKey<Item> tagname) {
            ITEM_TAGS.putIfAbsent(tagname, new ArrayList<>());
            ITEM_TAGS.get(tagname).add(this.item);
            return this;
        }

        @SafeVarargs
        public final ItemBuilder tag(TagKey<Item>... tags) {
            for (TagKey<Item> tagname : tags) {
                this.tag(tagname);
            }
            return this;
        }

        public ItemBuilder model() {
            return this.model(net.minecraft.data.models.model.ModelTemplates.FLAT_ITEM);
        }

        public ItemBuilder model(ModelTemplate model) {
            ITEM_MODELS.put(this.item, model);
            return this;
        }

        public ItemBuilder fuel(int duration) {
            ITEM_BURNABLE.put(this.item, duration);
            return this;
        }
    }


    public enum Models {
        CUBE,
        CROSS,
        PILLAR,
        WOOD,
        STAIRS,
        SLAB,
        BUTTON,
        PRESSURE_PLATE,
        FENCE,
        FENCE_GATE,
        DOOR,
        TRAPDOOR,
        SIGN,
        WALL_SIGN,
        HANGING_SIGN,
        WALL_HANGING_SIGN,
        PANE,
        ROTATABLE,
        WALL
    }

    public static class Foods {
        public static final FoodProperties PREAM_BERRY = new FoodProperties.Builder().alwaysEat()
                .saturationMod(1).nutrition(4)
                .effect(new MobEffectInstance(MobEffects.HEAL, 1, 1, true, false), 1)
                .build();

        public static final FoodProperties OBLIFRUIT = new FoodProperties.Builder()
                .nutrition(6).saturationMod(1)
                .build();

        public static final FoodProperties CHORUS_SALAD = new FoodProperties.Builder().alwaysEat()
                .nutrition(6).saturationMod(1.5f)
                .build();

        public static final FoodProperties BEHEMOTH_MEAT = new FoodProperties.Builder().alwaysEat()
                .nutrition(6).saturationMod(0.5f)
                .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0, true, true), 1)
                .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1, true, true), 1)
                .meat()
                .build();

        public static final FoodProperties BEHEMOTH_STEAK = new FoodProperties.Builder().alwaysEat().nutrition(10).saturationMod(0.8f)
                .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 0, true, true), 1)
                .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 1, true, true), 1)
                .meat()
                .build();

        public static final FoodProperties POMB_SLICE = new FoodProperties.Builder().alwaysEat()
                .nutrition(4).saturationMod(1.3f)
                .build();

        public static final FoodProperties POP_ROCK_CANDY = new FoodProperties.Builder().alwaysEat()
                .nutrition(3).saturationMod(2f)
                .fast()
                .build();

        public static FoodProperties EGGS_NIHILO = new FoodProperties.Builder().nutrition(5).saturationMod(0.8f)
                .build();
    }


    public static BlockBuilder ofBlock(String id, Block block) {
        return ModRegistry.ofBlock(id, block, () -> new BlockItem(block, new FabricItemSettings()));
    }

    public static BlockBuilder ofBlock(String id, Block block, Supplier<Item> item) {
        return new BlockBuilder(Phantasm.makeID(id), block, item);
    }

    public static ItemBuilder ofItem(String id, Item item) {
        return new ItemBuilder(Phantasm.makeID(id), item);
    }


    public static List<Block> getModelList(Models key) {
        return BLOCK_MODELS.getOrDefault(key, new ArrayList<>());
    }


    public static void registerStairsAndSlab(Block parent, Block stairs, Block slab) {
        registerSet(parent, Map.of(
                Models.STAIRS, stairs,
                Models.SLAB, slab
        ));
    }

    public static void registerGlass(Block parent, Block pane) {
        registerSet(parent, Map.of(
                Models.PANE, pane
        ));
    }

    public static void registerSet(Block parent, Map<Models, Block> set) {
        BLOCK_SETS.putIfAbsent(parent, set);
        for (Models model : set.keySet()) {
            BLOCK_MODELS.putIfAbsent(model, new ArrayList<>());
            BLOCK_MODELS.get(model).add(set.get(model));
        }
    }

    public static void addDrop(Block block, ItemLike loot) {
        BLOCK_DROPS.putIfAbsent(block, loot);
    }


    public static List<Block> BLOCKS = new ArrayList<>();
    public static Map<TagKey<Block>, List<Block>> BLOCK_TAGS = new HashMap<>();

    public static Map<Block, ItemLike> BLOCK_DROPS = new HashMap<>();
    //public static Map<Block, ItemConvertible> BLOCK_SILK_DROPS = new HashMap<>();
    //public static Map<Block, ItemConvertible> BLOCK_SHEARS_DROPS = new HashMap<>();

    public static Map<Block, Block> BLOCK_STRIPPED = new HashMap<>();
    public static Map<Block, Map<Models, Block>> BLOCK_SETS = new HashMap<>();

    public static Map<Models, List<Block>> BLOCK_MODELS = new HashMap<>();
    public static List<Block> BLOCK_CUTOUT = new ArrayList<>();

    public static Map<Block, Tuple<Integer, Integer>> BLOCK_FLAMMABLE = new HashMap<>();


    public static List<Item> ITEMS = new ArrayList<>();
    public static Map<TagKey<Item>, List<Item>> ITEM_TAGS = new HashMap<>();
    public static Map<Item, ModelTemplate> ITEM_MODELS = new HashMap<>();
    public static Map<ItemLike, Integer> ITEM_BURNABLE = new HashMap<>();

    public static void clear() {
        BLOCKS.clear();
        BLOCK_TAGS.clear();
        BLOCK_DROPS.clear();
        BLOCK_STRIPPED.clear();
        BLOCK_SETS.clear();
        BLOCK_MODELS.clear();
        //BLOCK_CUTOUT.clear();
        BLOCK_FLAMMABLE.clear();

        ITEMS.clear();
        ITEM_TAGS.clear();
        ITEM_MODELS.clear();
        ITEM_BURNABLE.clear();
    }
}
