package net.lyof.phantasm.setup;

import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.lcc.sollib.api.common.data.reload.IReloadListener;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.challenge.Challenge;
import net.lyof.phantasm.block.challenge.ChallengeRegistry;
import net.lyof.phantasm.entity.custom.PolyppieEntity;
import net.lyof.phantasm.entity.custom.PolyppieVariant;
import net.lyof.phantasm.screen.DiscVisuals;
import net.lyof.phantasm.world.biome.EndDataCompat;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.util.Map;

public class ReloadListener implements IReloadListener {
    @Override
    public void reload(ResourceManager manager) {}

    @Override
    public void preload(ResourceManager manager) {
        EndDataCompat.clear();
        ChallengeRegistry.clear();
        PolyppieVariant.clear();

        for (Map.Entry<ResourceLocation, Resource> entry : manager.listResources("worldgen/end_biomes",
                path -> path.toString().endsWith(".json")).entrySet()) {
            JsonObject json = IReloadListener.open(entry);
            if (json == null) continue;

            EndDataCompat.read(json);
        }

        FileToIdConverter finder = FileToIdConverter.json("challenges");
        for (Map.Entry<ResourceLocation, Resource> entry : finder.listMatchingResources(manager).entrySet()) {
            JsonObject json = IReloadListener.open(entry);
            if (json == null) continue;

            Challenge.read(finder.fileToId(entry.getKey()), json);
        }

        finder = FileToIdConverter.json("entities/variant/" + Phantasm.MOD_ID + "/polyppie");
        for (Map.Entry<ResourceLocation, Resource> entry : finder.listMatchingResources(manager).entrySet()) {
            JsonObject json = IReloadListener.open(entry);
            if (json == null) continue;

            PolyppieVariant.read(finder.fileToId(entry.getKey()), json);
        }
    }



    @Environment(EnvType.CLIENT)
    public static class Client implements IReloadListener {
        public static void preload() {
            PolyppieVariant.clear();
            DiscVisuals.load();
        }

        @Override
        public void reload(ResourceManager manager) {
            DiscVisuals.clear();

            FileToIdConverter finder = FileToIdConverter.json("disc_visuals");
            for (Map.Entry<ResourceLocation, Resource> entry : finder.listMatchingResources(manager).entrySet()) {
                JsonObject json = IReloadListener.open(entry);
                if (json == null) continue;

                DiscVisuals.read(json);
            }
        }
    }
}
