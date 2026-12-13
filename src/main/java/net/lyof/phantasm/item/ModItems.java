package net.lyof.phantasm.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalItemTags;
import net.lcc.sollib.api.common.registry.holder.ItemHolder;
import net.lcc.sollib.core.Identifier;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.setup.ModConfig;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.entity.custom.ChoralArrowEntity;
import net.lyof.phantasm.item.custom.*;
import net.lyof.phantasm.setup.compat.FarmersDelightCompat;
import net.lyof.phantasm.sound.ModSounds;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.Optional;
import java.util.function.Supplier;

public class ModItems {
    public static void register() {
        DispenserBlock.registerBehavior(CHORAL_ARROW.get(), new AbstractProjectileDispenseBehavior() {
            protected Projectile getProjectile(Level world, Position position, ItemStack stack) {
                Arrow arrowEntity = ChoralArrowEntity.create(world, position.x(), position.y(), position.z());
                arrowEntity.pickup = AbstractArrow.Pickup.ALLOWED;
                return arrowEntity;
            }
        });

        if (Phantasm.isFarmersDelightLoaded())
            FarmersDelightCompat.register();
    }

    private static ItemHolder register(String name, Supplier<Item> item) {
        return Phantasm.MOD.register(ItemHolder.class, name, item);
    }


    public static final ItemHolder PREAM_BERRY = register("pream_berry",
            () -> new DescribedItem(new FabricItemSettings().food(ModFoods.PREAM_BERRY)))
            .withTags(ConventionalItemTags.FOODS).withModel(ModelTemplates.FLAT_ITEM);
    public static final ItemHolder OBLIFRUIT = register("oblifruit",
            () -> new DescribedItem(new FabricItemSettings().food(ModFoods.OBLIFRUIT)))
            .withTags(ConventionalItemTags.FOODS).withModel(ModelTemplates.FLAT_ITEM);

    public static final ItemHolder CRYSTALLINE_SHOVEL = register("crystalline_shovel",
            () -> new ShovelItem(ModTiers.CRYSTALLINE, 2, -3f, new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_HANDHELD_ITEM).withTags(ItemTags.SHOVELS);
    public static final ItemHolder CRYSTALLINE_PICKAXE = register("crystalline_pickaxe",
            () -> new PickaxeItem(ModTiers.CRYSTALLINE, 2, -2.8f, new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_HANDHELD_ITEM).withTags(ItemTags.PICKAXES);
    public static final ItemHolder CRYSTALLINE_AXE = register("crystalline_axe",
            () -> new AxeItem(ModTiers.CRYSTALLINE, 7, -3f, new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_HANDHELD_ITEM).withTags(ItemTags.AXES);
    public static final ItemHolder CRYSTALLINE_HOE = register("crystalline_hoe",
            () -> new HoeItem(ModTiers.CRYSTALLINE, 0, -3f, new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_HANDHELD_ITEM).withTags(ItemTags.HOES);
    public static final ItemHolder CRYSTALLINE_SWORD = register("crystalline_sword",
            () -> new SwordItem(ModTiers.CRYSTALLINE, 4, -2.4f, new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_HANDHELD_ITEM).withTags(ItemTags.SWORDS);

    public static ItemHolder CRYSTALLINE_KNIFE = null;

    public static final ItemHolder CHORUS_FRUIT_SALAD = register("chorus_fruit_salad",
            () -> new ChorusFruitSaladItem(new FabricItemSettings().food(ModFoods.CHORUS_SALAD).craftRemainder(Items.BOWL)
                    .stacksTo(ModConfig.chorusSaladStack.get())))
            .withTags(ConventionalItemTags.FOODS)
            .withModel(ModelTemplates.FLAT_ITEM);

    public static final ItemHolder BEHEMOTH_MEAT = register("behemoth_meat",
            () -> new Item(new FabricItemSettings().food(ModFoods.BEHEMOTH_MEAT)))
            .withTags(ConventionalItemTags.FOODS)
            .withModel(ModelTemplates.FLAT_ITEM);
    public static final ItemHolder BEHEMOTH_STEAK = register("behemoth_steak",
            () -> new Item(new FabricItemSettings().food(ModFoods.BEHEMOTH_STEAK)))
            .withTags(ConventionalItemTags.FOODS)
            .withModel(ModelTemplates.FLAT_ITEM);

    public static final ItemHolder SHATTERED_PENDANT = register("shattered_pendant",
            () -> new ShatteredPendantItem(new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_ITEM);

    public static final ItemHolder POMB_SLICE = register("pomb_slice",
            () -> new CorrosiveFoodItem(ModConfig.pombSliceCorrosive.get(), new FabricItemSettings().food(ModFoods.POMB_SLICE)))
            .withTags(ConventionalItemTags.FOODS).withModel(ModelTemplates.FLAT_ITEM);
    public static final ItemHolder POP_ROCK_CANDY = register("pop_rock_candy",
            () -> new CorrosiveFoodItem(ModConfig.popRockCandyCorrosive.get(), new FabricItemSettings().food(ModFoods.POP_ROCK_CANDY)))
            .withTags(ConventionalItemTags.FOODS).withModel(ModelTemplates.FLAT_ITEM);

    public static final ItemHolder MUSIC_DISC_ABRUPTION = register("music_disc_abruption",
            () -> new RecordItem(4, ModSounds.MUSIC_DISC_ABRUPTION, new FabricItemSettings().stacksTo(1).rarity(Rarity.RARE), 239))
            .withModel(ModelTemplates.FLAT_ITEM).withTags(ItemTags.MUSIC_DISCS);

    public static final ItemHolder CHORAL_ARROW = register("choral_arrow",
            () -> new ChoralArrowItem(new FabricItemSettings()))
            .withModel(ModelTemplates.FLAT_ITEM).withTags(ItemTags.ARROWS);

    public static final ItemHolder EGGS_NIHILO = register("eggs_nihilo",
            () -> new EggsNihiloBlockItem(ModBlocks.EGGS_NIHILO.get(), new FabricItemSettings().food(ModFoods.EGGS_NIHILO).rarity(Rarity.EPIC)))
            .withModel(ModelTemplates.FLAT_ITEM);


    private static final ModelTemplate SPAWN_EGG = new ModelTemplate(Optional.of(Identifier.of("minecraft", "item/template_spawn_egg")), Optional.empty());

    public static final ItemHolder CRYSTIE_SPAWN_EGG = register("crystie_spawn_egg",
            () -> new SpawnEggItem((EntityType<? extends Mob>) ModEntities.CRYSTIE.get(), 0xB7C6E2, 0x5E58A0, new FabricItemSettings()))
            .withModel(SPAWN_EGG);
    public static final ItemHolder BEHEMOTH_SPAWN_EGG = register("behemoth_spawn_egg",
            () -> new SpawnEggItem((EntityType<? extends Mob>) ModEntities.BEHEMOTH.get(), 0x60548D, 0x1C1947, new FabricItemSettings()))
            .withModel(SPAWN_EGG);
    public static final ItemHolder POLYPPIE_SPAWN_EGG = register("polyppie_spawn_egg",
            () -> new SpawnEggItem((EntityType<? extends Mob>) ModEntities.POLYPPIE.get(), 0xCD98BC, 0xF6EAEA, new FabricItemSettings()))
            .withModel(SPAWN_EGG);
    public static final ItemHolder SOUR_SLUDGE_SPAWN_EGG = register("sour_sludge_spawn_egg",
            () -> new SpawnEggItem((EntityType<? extends Mob>) ModEntities.SOUR_SLUDGE.get(), 0xca2656, 0x5d2a4d, new FabricItemSettings()))
            .withModel(SPAWN_EGG);
}
