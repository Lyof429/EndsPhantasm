package net.lyof.phantasm.setup;

import com.google.gson.JsonElement;
import net.lcc.sollib.api.common.config.ConfigEntry;
import net.lcc.sollib.api.common.config.builder.IJsonBuilder;

import java.util.ArrayList;
import java.util.List;

public class ModConfig {
    public static void build(IJsonBuilder builder) {
        builder.addObject("generation", generation -> generation
                .addObject("raw_purpur", purpur -> purpur
                        .comment("Should Raw Purpur stripes generate on the side of islands")
                        .add("enable", true).bind(doRawPurpur)
                        .comment("y level for the lowest stripe")
                        .add("first_stripe", 29).bind(rawPurpurStart)
                )
                .addObject("fallen_stars", stars -> stars
                        .add("enable", true).bind(doFallenStars)
                )
        )
        .addObject("general", general -> general
                .comment("If true, End Portals will teleport you to the outer end instead of the Dragon's island")
                .comment("  Use a gateway to fight her")
                .add("outer_end_before_dragon", true).bind(outerEndFirst)
                .comment("If true, a credits-like cutscene will be played the first time a player gets to the End")
                .comment("  Has no effect if the above is false")
                .comment("The text is stored at phantasm:assets/texts/begin.txt and the background texture at phantasm:assets/textures/gui/credits_background.png")
                .add("show_cutscene", true).bind(beginCutscene)
                .comment()
                .comment("Should the End be rendered dark (like if it were actually night)")
                .add("dark_end", false).bind(darkEnd)
                .comment()
                .addObject("challenge", challenge -> challenge
                        .comment("Use a see through, dynamic runic barrier texture for challenge boundaries")
                        .comment("  If false, the End portal's static texture will be used. Looks better, but might be confusing if you have motion sickness")
                        .add("accessibility_barrier", false).bind(altChallengeBarrier)
                        .comment("Radius (in blocks) for challenges. Leaving the area will be considered a defeat")
                        .add("radius", 16).bind(challengeRadius)
                )
                .comment()
                .addObject("dragon_fight", dragon -> dragon
                        .comment("Should the Dragon's Fireballs create a firey explosion on impact")
                        .add("explosive_fireballs", true).bind(explosiveFireballs)
                        .comment("Should Endermen not be angered when looked at during the fight")
                        .add("passive_endermen", false).bind(passiveEndermen)
                        .comment()
                        .addObject("obsidian_towers", towers -> towers
                                .comment("Should the main island's obsidian towers be prettified with crying obsidian and obsidian bricks")
                                .add("beautify", true).bind(prettyTowers)
                                .comment("Should the main island's obsidian towers never have iron bars around the End Crystal")
                                .add("no_crystal_cages", false).bind(noCrystalCage)
                                .comment("Height to be added to the towers, mostly useful in case of datapacks raising the main island level")
                                .comment("Set to 0 to have them be the same height as they are in vanilla")
                                .add("extra_height", 0).bind(extraTowerHeight)
                        )
                )
                .comment()
                .addObject("equipment", equipment -> equipment
                        .addObject("elytra", elytra -> elytra
                                .comment("Advancement needed to enable elytra boosting. Leave blank \"\" to disable the need for one")
                                .add("boost_advancement", "minecraft:end/kill_dragon").bind(elytraBoostAdvancement)
                                .comment("Should the item frame in End City Ships be replaced by a Challenge Rune")
                                .add("has_challenge", true).bind(elytraChallenge)
                                .comment("Offset to place the Challenge Rune in End City Ships. Doeesn't need to be modified unless you're using")
                                .comment("  a mod or datapack that alters this structure")
                                .addArray("challenge_rune_offset", List.of(0, 2, 8)).bind(elytraChallengeOffset)
                        )
                        .comment()
                        .addObject("shattered_pendant", pendant -> pendant
                                .add("durability", 6).bind(shatteredPendantDurability)
                        )
                )
        )
        .addObject("dreaming_den", dreaming_den -> dreaming_den
                .addObject("entities", entities -> entities
                        .addObject("behemoth", behemoth -> behemoth
                                .comment("Distance (in blocks) at which walking close to a Behemoth will anger it")
                                .add("detection_range", 6).bind(behemothDetectionRange)
                                .comment("Distance (in blocks) at which walking close to a Behemoth while sneaking will anger it")
                                .add("sneaking_detection_range", 0).bind(behemothSneakDetectionRange)
                                .comment("Snoring sound volume multiplier")
                                .add("snoring_volume", 1).bind(behemothSnoringVolume)
                        )
                )
                .comment()
                .addObject("equipment", equipment -> equipment
                        .addObject("chorus_fruit_salad", chorus -> chorus
                                .comment("Should eating a Chorus Fruit Salad teleport in/out of the End")
                                .add("teleportation", true).bind(chorusSaladTeleportation)
                                .comment("Max stack size")
                                .add("stack_size", 4).bind(chorusSaladStack)
                        )
                        .comment()
                        .addObject("crystalline_tools", crystalline -> crystalline
                                .add("durability", 712).bind(crystallineDurability)
                                .comment("Strength of the xp efficiency boost. Set to 0 to disable the feature")
                                .add("efficiency_boost", 3).bind(crystallineXpBoost)
                        )
                )
        )
        .addObject("acidburnt_abysses", acidburnt_abysses -> acidburnt_abysses
                .addObject("equipment", equipment -> equipment
                        .addObject("choral_arrow", choral_arrow -> choral_arrow
                                .comment("Range (in blocks) for the beam of Choral Arrows shot from a Crossbow")
                                .add("crossbow_range", 10).bind(choralArrowCrossbowRange)
                                .comment("Duration (in ticks) for the Charm effect from Choral Arrows shot from a Bow")
                                .add("charm_duration", 40).bind(choralArrowCharm)
                                .comment("Duration (in ticks) for the Charm effect on players from Choral Arrows shot from a Bow")
                                .add("player_charm_duration", 20).bind(choralArrowCharmPlayer)
                        )
                        .comment()
                        .addObject("subwoofer", subwoofer -> subwoofer
                                .comment("Range (in blocks) for the beam of Subwoofer Blocks")
                                .add("range", 8).bind(subwooferRange)
                        )
                        .comment()
                        .addObject("corrosion", corrosion -> corrosion
                                .comment("Extra damage multiplier per level. 0.2 means +20% per level")
                                .add("damage_multiplier", 0.2).bind(corrosionMultiplier)
                                .comment()
                                .addObject("corrosive_food", food -> food
                                    .comment("Duration (in ticks) for which hitting entities after eating a Pomb Slice/Pop Rock Candy will inflict them with Corrosion")
                                    .add("pomb_slice", 60).bind(pombSliceCorrosive)
                                    .add("pop_rock_candy", 120).bind(popRockCandyCorrosive)
                                    .comment("Duration (in ticks) for the inflicted Corrosion")
                                    .add("duration", 80).bind(corrosiveDuration)
                                    .comment("Amplifier for the inflicted Corrosion")
                                    .add("amplifier", 0).bind(corrosiveAmplifier)
                                )
                        )
                        .comment()
                        .addObject("falling_pomb", pomb -> pomb
                                .comment("Damage taken when caught in the explosion of a falling Pomb")
                                .add("damage", 5).bind(fallingPombDamage)
                                .comment("Duration (in ticks) for the inflicted Corrosion")
                                .add("duration", 200).bind(fallingPombDuration)
                                .comment("Amplifier for the inflicted Corrosion")
                                .add("amplifier", 0).bind(fallingPombAmplifier)
                        )
                )
        );
    }

    public static final ConfigEntry<Boolean> doRawPurpur = new ConfigEntry<>(true);
    public static final ConfigEntry<Integer> rawPurpurStart = new ConfigEntry<>(27);

    public static final ConfigEntry<Boolean> doFallenStars = new ConfigEntry<>(true);

    public static final ConfigEntry<Boolean> outerEndFirst = new ConfigEntry<>(true);
    public static final ConfigEntry<Boolean> beginCutscene = new ConfigEntry<>(true);

    public static final ConfigEntry<Boolean> darkEnd = new ConfigEntry<>(false);

    public static final ConfigEntry<Boolean> altChallengeBarrier = new ConfigEntry<>(false);
    public static final ConfigEntry<Integer> challengeRadius = new ConfigEntry<>(16);

    public static final ConfigEntry<Boolean> explosiveFireballs = new ConfigEntry<>(true);
    public static final ConfigEntry<Boolean> passiveEndermen = new ConfigEntry<>(false);

    public static final ConfigEntry<Boolean> prettyTowers = new ConfigEntry<>(true);
    public static final ConfigEntry<Boolean> noCrystalCage = new ConfigEntry<>(false);
    public static final ConfigEntry<Integer> extraTowerHeight = new ConfigEntry<>(0);

    public static final ConfigEntry<String> elytraBoostAdvancement = new ConfigEntry<>("minecraft:end/kill_dragon");
    public static final ConfigEntry<Boolean> elytraChallenge = new ConfigEntry<>(true);
    public static final ConfigEntry<List<Integer>> elytraChallengeOffset = new ConfigEntry<>(List.of(0, 2, 8)).withProcessor(json -> {
        List<Integer> r = new ArrayList<>();
        for (JsonElement e : json.getAsJsonArray())
            r.add(e.getAsInt());
        if (r.size() != 3)
            throw new IllegalArgumentException("offset must have 3 elements!");
        return r;
    });

    public static final ConfigEntry<Integer> shatteredPendantDurability = new ConfigEntry<>(6);

    public static final ConfigEntry<Integer> behemothDetectionRange = new ConfigEntry<>(6);
    public static final ConfigEntry<Integer> behemothSneakDetectionRange = new ConfigEntry<>(0);
    public static final ConfigEntry<Double> behemothSnoringVolume = new ConfigEntry<>(1d);

    public static final ConfigEntry<Boolean> chorusSaladTeleportation = new ConfigEntry<>(true);
    public static final ConfigEntry<Integer> chorusSaladStack = new ConfigEntry<>(4);

    public static final ConfigEntry<Integer> crystallineDurability = new ConfigEntry<>(712);
    public static final ConfigEntry<Double> crystallineXpBoost = new ConfigEntry<>(3d);

    public static final ConfigEntry<Integer> choralArrowCrossbowRange = new ConfigEntry<>(10);
    public static final ConfigEntry<Integer> choralArrowCharm = new ConfigEntry<>(40);
    public static final ConfigEntry<Integer> choralArrowCharmPlayer = new ConfigEntry<>(20);

    public static final ConfigEntry<Integer> subwooferRange = new ConfigEntry<>(8);

    public static final ConfigEntry<Double> corrosionMultiplier = new ConfigEntry<>(0.2);

    public static final ConfigEntry<Integer> pombSliceCorrosive = new ConfigEntry<>(60);
    public static final ConfigEntry<Integer> popRockCandyCorrosive = new ConfigEntry<>(200);
    public static final ConfigEntry<Integer> corrosiveDuration = new ConfigEntry<>(80);
    public static final ConfigEntry<Integer> corrosiveAmplifier = new ConfigEntry<>(0);

    public static final ConfigEntry<Double> fallingPombDamage = new ConfigEntry<>(5d);
    public static final ConfigEntry<Integer> fallingPombDuration = new ConfigEntry<>(200);
    public static final ConfigEntry<Integer> fallingPombAmplifier = new ConfigEntry<>(0);
}
