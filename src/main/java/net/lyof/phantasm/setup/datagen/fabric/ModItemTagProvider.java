package net.lyof.phantasm.setup.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.lyof.phantasm.setup.ModRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {/*
        for (TagKey<Item> tag : ModRegistry.ITEM_TAGS.keySet()) {
            FabricTagProvider<Item>.FabricTagBuilder builder = tag(tag);
            for (Item item : ModRegistry.ITEM_TAGS.get(tag)) {
                builder.add(item);
            }
        }*/
    }
}
