package net.lyof.phantasm.entity.custom;

import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PolyppieVariant {
    public static final ResourceLocation DEFAULT_ID = Phantasm.MOD.makeID("/default");
    private static PolyppieVariant DEFAULT = null;
    private static final Map<ResourceLocation, PolyppieVariant> instances = new HashMap<>();

    public final ResourceLocation id;
    public final Item coral;
    public final ResourceLocation texture;

    public static PolyppieVariant getDefault() {
        if (DEFAULT == null)
            DEFAULT = new PolyppieVariant(DEFAULT_ID, ModBlocks.CHORAL_BLOCK.get().asItem(), Phantasm.MOD.makeID("textures/entity/polyppie/polyppie.png"));
        return DEFAULT;
    }

    protected PolyppieVariant(ResourceLocation id, Item coral, ResourceLocation texture) {
        this.id = id;
        this.coral = coral;
        this.texture = texture;
    }

    public static void read(ResourceLocation id, JsonObject json) {
        if (json.has("coral") && json.has("texture")) {
            Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(json.get("coral").getAsString()));
            if (item != Items.AIR)
                instances.putIfAbsent(id, new PolyppieVariant(id, item, new ResourceLocation(json.get("texture").getAsString())));
        }
    }

    public static void clear() {
        instances.clear();
    }

    public static PolyppieVariant get(ResourceLocation id) {
        return instances.getOrDefault(id, getDefault());
    }

    public static PolyppieVariant get(ItemStack stack) {
        if (stack.is(getDefault().coral))
            return DEFAULT;
        for (Map.Entry<ResourceLocation, PolyppieVariant> entry : instances.entrySet()) {
            if (stack.is(entry.getValue().coral))
                return entry.getValue();
        }
        return null;
    }

    public static void read(FriendlyByteBuf packet) {
        ResourceLocation id = packet.readResourceLocation();
        Item coral = BuiltInRegistries.ITEM.get(packet.readResourceLocation());
        ResourceLocation texture = packet.readResourceLocation();

        instances.putIfAbsent(id, new PolyppieVariant(id, coral, texture));
    }

    public static void write(List<FriendlyByteBuf> packets) {
        for (Map.Entry<ResourceLocation, PolyppieVariant> entry : instances.entrySet()) {
            FriendlyByteBuf packet = PacketByteBufs.create();
            packet.writeInt(1);

            packet.writeResourceLocation(entry.getKey());
            packet.writeResourceLocation(BuiltInRegistries.ITEM.getKey(entry.getValue().coral));
            packet.writeResourceLocation(entry.getValue().texture);

            packets.add(packet);
        }
    }
}
