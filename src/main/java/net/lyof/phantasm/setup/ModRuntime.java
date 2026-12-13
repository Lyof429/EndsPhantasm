package net.lyof.phantasm.setup;

import com.google.gson.*;
import com.mojang.datafixers.util.Pair;
import net.fabricmc.loader.api.FabricLoader;
import net.lcc.sollib.api.common.SolRegistries;
import net.lcc.sollib.api.common.config.builder.JsonBuilder;
import net.lcc.sollib.core.Identifier;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.setup.ModConfig;
import net.lyof.phantasm.world.biome.EndDataCompat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;

import java.util.List;

public class ModRuntime {
    public static void load() {
        //SolRegistries.Data.RUNTIME.addJson(Identifier.of("minecraft", "dimension/the_end.json"),
        //        Common::changeBiomeSource);

        // Huge thanks to Ice (https://linktr.ee/icycrystal) for these noise values
        SolRegistries.Data.RUNTIME.addJson(Identifier.of("minecraft", "worldgen/noise_settings/end.json"),
                Common::changeNoiseRouter);

        SolRegistries.Data.RUNTIME.addJson(Phantasm.MOD.makeID("loot_tables/chests/challenges/elytra.json"),
                Common::changeElytraChallengeLoot,
                () -> FabricLoader.getInstance().isModLoaded("grindy-elytras"));

        SolRegistries.Data.RUNTIME.addJson(Identifier.of("minecraft", "advancements/end/elytra.json"),
                Common::changeElytraParent,
                ModConfig.elytraChallenge);
    }

    public static void loadClient() {
        SolRegistries.Data.RUNTIME.addJson(Phantasm.MOD.makeID("models/item/crystalline_knife.json"),
                Client::changeKnifeModel,
                () -> FabricLoader.getInstance().isModLoaded("kitchenprojectiles") && Phantasm.isFarmersDelightLoaded());
    }


    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    protected static JsonElement getJson(String string) {
        return gson.fromJson(string, JsonElement.class);
    }

    private static class Common {
        public static JsonObject changeBiomeSource(JsonObject json) {/*
            if (json == null) {
                json = getJson("""
                        { "type": "minecraft:the_end", "generator": { "type": "minecraft:noise", "biome_source":
                        { "type": "minecraft:the_end" }, "settings": "minecraft:end" } }""").getAsJsonObject();
            }

            // Replaces the End's hardcoded biome source with a multinoise
            if (EndDataCompat.getCompatibilityMode() != EndDataCompat.Mode.VANILLA
                    && json.getAsJsonObject().get("generator")
                    .getAsJsonObject().get("biome_source")
                    .getAsJsonObject().get("type")
                    .getAsString().equals("minecraft:the_end")) {

                json.get("generator").getAsJsonObject().asMap().replace("biome_source", getJson("""
                     {
                       "biomes": [
                         {
                           "biome": "minecraft:end_highlands",
                           "parameters": {
                             "continentalness": 0,
                             "depth": 0,
                             "erosion": [0.25, 1],
                             "humidity": 0,
                             "offset": 0,
                             "temperature": 0,
                             "weirdness": 0
                           }
                         },
                         {
                           "biome": "minecraft:end_midlands",
                           "parameters": {
                             "continentalness": 0,
                             "depth": 0,
                             "erosion": [-0.0625, 0.25],
                             "humidity": 0,
                             "offset": 0,
                             "temperature": 0,
                             "weirdness": 0
                           }
                         },
                         {
                           "biome": "minecraft:end_barrens",
                           "parameters": {
                             "continentalness": 0,
                             "depth": 0,
                             "erosion": [-0.21875, -0.0625],
                             "humidity": 0,
                             "offset": 0,
                             "temperature": 0,
                             "weirdness": 0
                           }
                         },
                         {
                           "biome": "minecraft:small_end_islands",
                           "parameters": {
                             "continentalness": 0,
                             "depth": 0,
                             "erosion": [-1, -0.21875],
                             "humidity": 0,
                             "offset": 0,
                             "temperature": 0,
                             "weirdness": 0
                           }
                         },
                         {
                           "biome": "minecraft:the_end",
                           "parameters": {
                             "continentalness": 0,
                             "depth": 1,
                             "erosion": 0,
                             "humidity": 0,
                             "offset": 0,
                             "temperature": 0,
                             "weirdness": 0
                           }
                         }
                       ],
                       "type": "minecraft:multi_noise"
                     }"""));
            }

            if (json.getAsJsonObject("generator")
                    .getAsJsonObject("biome_source")
                    .get("type").getAsString().equals("minecraft:multi_noise")) {

                // Adds custom biomes to the biome source
                List<JsonElement> entries = json.getAsJsonObject("generator")
                        .getAsJsonObject("biome_source").getAsJsonArray("biomes").asList();
                JsonArray endEntries = new JsonArray();
                JsonObject highlands = null;

                for (JsonElement e : entries) {
                    if (e.getAsJsonObject().get("biome").getAsString().equals(Biomes.END_HIGHLANDS.location().toString())) {
                        highlands = e.getAsJsonObject().getAsJsonObject("parameters");
                        break;
                    }
                }

                // Adds biomes which already have noise parameters
                for (JsonObject biome : EndDataCompat.getNoiseBiomes().stream().map(Pair::getSecond).toList())
                    endEntries.add(biome);

                // Calculate the other biomes
                int customCount = EndDataCompat.getEnabledWeightedBiomes().size();

                if (highlands != null && customCount > 0) {
                    String noise = EndDataCompat.getCompatibilityMode() == EndDataCompat.Mode.NULLSCAPE ? "weirdness" : "temperature";
                    JsonElement point = highlands.get(noise);
                    double pMin = point.isJsonArray() ? point.getAsJsonArray().get(0).getAsDouble() : -1;
                    double pMax = point.isJsonArray() ? point.getAsJsonArray().get(1).getAsDouble() : 1;

                    double customStep = 0;
                    for (Pair<ResourceLocation, Double> entry : EndDataCompat.getEnabledWeightedBiomes())
                        customStep += entry.getSecond();
                    double highlandsRange = (pMax - pMin) * (ModConfig.endHighlandsWeight / (customStep + ModConfig.endHighlandsWeight));
                    double highlandsStep = customCount == 1 ? highlandsRange : highlandsRange / (customCount - 1);
                    double customRange = (pMax - pMin) * (customStep / (customStep + ModConfig.endHighlandsWeight));


                    double min = pMin;
                    double max = pMin;

                    // hook the custom biomes in
                    int j = 1;
                    for (Pair<ResourceLocation, Double> entry : EndDataCompat.getEnabledWeightedBiomes()) {
                        ResourceLocation biome = entry.getFirst();
                        Phantasm.log("Adding " + biome + " to the End biome source at slice " + j + " out of " + customCount, 0);

                        max += customRange * entry.getSecond() / customStep;
                        endEntries.add(EndDataCompat.splitHypercube(biome, highlands, noise, min, max));
                        min = max;

                        if (j != customCount || customCount == 1) {
                            max += highlandsStep;
                            endEntries.add(EndDataCompat.splitHypercube(Biomes.END_HIGHLANDS.location(), highlands, noise, min, max));
                            min = max;
                        }

                        j++;
                    }

                    // add all the default biomes
                    endEntries.asList().addAll(entries.stream()
                            .filter(p -> !p.getAsJsonObject().get("biome").getAsString().equals(Biomes.END_HIGHLANDS.location().toString())
                                    && !EndDataCompat.contains(new ResourceLocation(p.getAsJsonObject().get("biome").getAsString()))).toList());

                    json.getAsJsonObject("generator")
                            .getAsJsonObject("biome_source")
                            .asMap().replace("biomes", endEntries);
                }
            }
*/
            return json;
        }

        public static JsonObject changeNoiseRouter(JsonObject json) {/*
            if (json.getAsJsonObject("noise_router").get("temperature").isJsonPrimitive()) {

                JsonElement temperature = getJson("""
                        {
                          "type": "minecraft:cache_2d",
                          "argument": {
                            "type": "minecraft:noise",
                            "noise": "minecraft:temperature",
                            "y_scale": 0
                          }
                        }""");
                temperature.getAsJsonObject().getAsJsonObject("argument")
                        .addProperty("xz_scale", ModConfig.noiseScale > 0 ? 1 / ModConfig.noiseScale : 1);

                json.getAsJsonObject().getAsJsonObject("noise_router")
                        .asMap().replace("temperature", temperature);
            }
            */


            if (EndDataCompat.getCompatibilityMode() == EndDataCompat.Mode.CUSTOM) {
                json.asMap().replace("noise", getJson("""
                        { "min_y": 0, "height": 256, "size_horizontal": 2, "size_vertical": 1 }"""));

                json.getAsJsonObject("noise_router")
                        .asMap().replace("depth", new JsonPrimitive("phantasm:is_center"));

                json.getAsJsonObject("noise_router")
                        .asMap().replace("initial_density_without_jaggedness", new JsonPrimitive("phantasm:initial_density_without_jaggedness"));
                json.getAsJsonObject("noise_router")
                        .asMap().replace("final_density", new JsonPrimitive("phantasm:final_density"));
            }

            /*
            JsonObject baseRules = json.getAsJsonObject("surface_rule");
            JsonArray sequence = new JsonArray();
            for (Pair<ResourceLocation, JsonObject> biome : EndDataCompat.getCustomRules()) {
                JsonObject condition = getJson("""
                        {
                          "type": "minecraft:condition",
                          "if_true": {
                            "type": "minecraft:biome",
                            "biome_is": []
                          }
                        }""").getAsJsonObject();
                condition.getAsJsonObject("if_true").getAsJsonArray("biome_is").add(biome.getFirst().toString());
                condition.add("then_run", biome.getSecond());

                sequence.add(condition);
            }
            sequence.add(baseRules);

            JsonObject rules = getJson("""
                    {
                      "type": "minecraft:sequence"
                    }""").getAsJsonObject();
            rules.add("sequence", sequence);
            json.asMap().replace("surface_rule", rules);
            */
            return json;
        }

        public static JsonObject changeElytraChallengeLoot(JsonObject json) {
            return getJson(gson.toJson(json).replace("minecraft:elytra", "grindy-elytras:elytra_fragment")).getAsJsonObject();
        }

        public static JsonObject changeElytraParent(JsonObject json) {
            json.asMap().replace("parent", new JsonPrimitive(Phantasm.MOD.makeID("beat_challenge").toString()));
            return json;
        }
    }

    private static class Client {
        public static JsonObject changeKnifeModel(JsonObject json) {
            if (json == null) return null;

            if (!json.has("overrides") || !json.get("overrides").isJsonArray())
                json.add("overrides", new JsonArray());

            JsonArray overrides = json.getAsJsonArray("overrides");
            overrides.add(new JsonBuilder()
                    .addObject("predicate", predicate -> predicate
                        .add("kitchenprojectiles:throwing", 1))
                    .add("model", "phantasm:item/crystalline_knife_throwing").toJson());

            json.add("overrides", overrides);
            return json;
        }
    }
}
