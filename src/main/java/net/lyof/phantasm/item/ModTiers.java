package net.lyof.phantasm.item;

import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.config.ConfigEntries;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;

public enum ModTiers implements Tier {
    CRYSTALLINE(Tiers.IRON.getLevel(), ConfigEntries.crystallineDurability, 8f, 1f, 17,
            Ingredient.of(ModBlocks.CRYSTAL_SHARD.get(), ModBlocks.VOID_CRYSTAL_SHARD.get()))/*,
    RELIC(MiningLevels.NETHERITE, 3145, 10f, 4f, 0,
            Ingredient.empty())*/
    ;

    private final int durability;
    private final float speed;
    private final float damage;
    private final int miningLevel;
    private final int enchantability;
    private final Ingredient repair;

    ModTiers(int miningLevel, int durability, float speed, float damage, int enchantability, Ingredient repair) {
        this.durability = durability;
        this.speed = speed;
        this.damage = damage;
        this.miningLevel = miningLevel;
        this.enchantability = enchantability;
        this.repair = repair;
    }

    @Override
    public int getUses() {
        return this.durability;
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.damage;
    }

    @Override
    public int getLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repair;
    }
}
