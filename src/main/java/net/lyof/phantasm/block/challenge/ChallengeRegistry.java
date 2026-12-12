package net.lyof.phantasm.block.challenge;

import com.google.common.collect.ImmutableSet;
import net.lyof.phantasm.Phantasm;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChallengeRegistry {
    private static final Map<ResourceLocation, Challenge> REGISTRY = new HashMap<>();
    public static final Challenge EMPTY = register(Phantasm.MOD.makeID("/empty"),
            new Challenge(Phantasm.MOD.makeID("/empty"), Phantasm.MOD.makeID("/empty"), List.of(), 0, 0, false));

    public static Challenge register(ResourceLocation id, Challenge data) {
        REGISTRY.putIfAbsent(id, data);
        return data;
    }

    public static Challenge get(ResourceLocation id) {
        if (!REGISTRY.containsKey(id)) Phantasm.log("Requesting ChallengeData for a non registered id: " + id, 2);
        return REGISTRY.getOrDefault(id, EMPTY);
    }

    public static void clear() {
        ImmutableSet.copyOf(REGISTRY.entrySet()).stream()
                .filter(e -> e.getValue().dataDriven)
                .forEach(e -> REGISTRY.remove(e.getKey()));
    }
}
