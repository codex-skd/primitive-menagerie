// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.config;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.skd.primitivemenagerie.PrimitiveMenagerie;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Common configuration of the mod, merging the original {@code PrimitiveMobsConfig},
 * {@code PrimitiveMobsConfigMobs} and {@code PrimitiveMobsConfigSpecial}. Fabric has no config
 * spec/system, so the options are stored in a JSON file in {@code config/primitive_menagerie.json}
 * with the same option names and defaults as the NeoForge spec.
 *
 * <p>Values must not be read while registries are being filled; the getters below are only meant
 * for use after the configuration has been loaded.</p>
 *
 * @author Daveyx0
 */
public final class PMConfig {

    public static final String CATEGORY_MOBS = "Mob Activation Settings";
    public static final String CATEGORY_SPECIAL = "Mob Specific Settings";

    private static final String COMMENT_PREFIX = "_comment_";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final Map<String, Object> DEFAULTS = new LinkedHashMap<>();
    private static final Map<String, String> COMMENTS = new LinkedHashMap<>();
    private static final Map<String, Object> VALUES = new LinkedHashMap<>();

    static {
        define(CATEGORY_MOBS, "Enable Chameleon", true, "Enable/Disable the Chameleon");
        define(CATEGORY_MOBS, "Enable Treasure Slime", true, "Enable/Disable the Treasure Slime");
        define(CATEGORY_MOBS, "Enable Haunted Tool", true, "Enable/Disable the Haunted Tool");
        define(CATEGORY_MOBS, "Enable Grove Sprite", true, "Enable/Disable the Grove Sprite");
        define(CATEGORY_MOBS, "Enable Bewitched Tome", true, "Enable/Disable the Bewitched Tome");
        define(CATEGORY_MOBS, "Enable Filch Lizard", true, "Enable/Disable the Filch Lizard");
        define(CATEGORY_MOBS, "Enable Brain Slime", true, "Enable/Disable the Brain Slime");
        define(CATEGORY_MOBS, "Enable Rocket Creeper", true, "Enable/Disable the Rocket Creeper");
        define(CATEGORY_MOBS, "Enable Festive Creeper", true, "Enable/Disable the Festive Creeper");
        define(CATEGORY_MOBS, "Enable Support Creeper", true, "Enable/Disable the Support Creeper");
        define(CATEGORY_MOBS, "Enable Skeleton Warrior", true, "Enable/Disable the Skeleton Warrior");
        define(CATEGORY_MOBS, "Enable Blazing Juggernaut", true, "Enable/Disable the Blazing Juggernaut");
        define(CATEGORY_MOBS, "Enable Lily Lurker", true, "Enable/Disable the Lily lurker");
        define(CATEGORY_MOBS, "Enable Spider Family", true, "Enable/Disable the Spider Family");
        define(CATEGORY_MOBS, "Enable Troll", true, "Enable/Disable the Trollager");
        define(CATEGORY_MOBS, "Enable Lost Miner", true, "Enable/Disable the Lost Miner");
        define(CATEGORY_MOBS, "Enable Traveling Merchant", true, "Enable/Disable the Traveling Merchant");
        define(CATEGORY_MOBS, "Enable Dodo", true, "Enable/Disable the Dodo");
        define(CATEGORY_MOBS, "Enable Mimic", true, "Enable/Disable the Mimic");
        define(CATEGORY_MOBS, "Enable Sheepman", true, "Enable/Disable the Sheepman");
        define(CATEGORY_MOBS, "Enable Goblin", true, "Enable/Disable the Goblin");
        define(CATEGORY_MOBS, "Enable Harpy", true, "Enable/Disable the Harpy");
        define(CATEGORY_MOBS, "Enable Flame Spewer", true, "Enable/Disable the Flame Spewer");
        define(CATEGORY_MOBS, "Enable Void Eye", true, "Enable/Disable the Void Eye");

        define(CATEGORY_SPECIAL, "The Miner profession spawns in villages", false,
                "Enable/Disable if the Miner Villager profession should also spawn naturally in villages");
        define(CATEGORY_SPECIAL, "Festive Creeper tnt harms terrain", true,
                "Enable/Disable if the Festive Creeper throws tnt that harms the terrain");
        define(CATEGORY_SPECIAL, "Max Spider Family Size", 6,
                "Set the maximum amount of Baby Spiders that can potentially spawn with a Mother Spider");
        define(CATEGORY_SPECIAL, "Lost Miner makes villager sounds", true,
                "Enable/Disable if the Lost Miner should make villager sounds");
        define(CATEGORY_SPECIAL, "Trollager can destroy terrain", true,
                "Enable/Disable if the Trollager can destroy terrain with its attack");
        define(CATEGORY_SPECIAL, "Chance that a tameable Treasure Slime spawns", 5,
                "Set the chance that a tameable Treasure Slime can spawn in percentage");
        define(CATEGORY_SPECIAL, "Chance that a Filch Lizard spawns holding loot", 25,
                "Set the chance that a Filch Lizard spawns holding loot in percentage");
        define(CATEGORY_SPECIAL, "Traveling Merchant can settle", true,
                "Enable/Disable if the Traveling Merchant can settle after being bribed with an Emerald Block");
        define(CATEGORY_SPECIAL, "Mimic chests generate in caves", true,
                "Enable/Disable if the Mimic chests should generate in caves, instead of spawn like mobs");
        define(CATEGORY_SPECIAL, "Dodos convert Grass into Mycelium", true,
                "Enable/Disable if Dodos should convert Grass into Mycelium blocks overtime");
        define(CATEGORY_SPECIAL, "Traveling Merchant enters houses", true,
                "Enable/Disable if the Traveling Merchant should enter houses");
        define(CATEGORY_SPECIAL, "Rocket Creepers always jump, even without adequate room", false,
                "Enable/Disable if rocket creepers should always jump at the player, even if they would hit the ceiling");
        define(CATEGORY_SPECIAL, "Lost Miner emerald loot range", List.of(2, 2),
                "Change the amount of emeralds you receive when saving a Lost Miner. First number = minimum. Second number = variable addition");
        define(CATEGORY_SPECIAL, "Haunted Tool drop full durability", false,
                "Enable/Disable if Haunted Tools should drop full durability items.");
        define(CATEGORY_SPECIAL, "Spawn Rate of Mimics", 25,
                "How often a Mimic chest generates. Higher number = rarer. 0 = no mimics chests.");
        define(CATEGORY_SPECIAL, "Grove Sprites plant saplings", true,
                "Enable/Disable if Grove Sprites should plant sapling they hold.");
    }

    private static void define(String category, String key, Object defaultValue, String comment) {
        DEFAULTS.put(key, defaultValue);
        COMMENTS.put(key, category + ": " + comment);
    }

    private PMConfig() {}

    /** Loads the JSON configuration, creating or completing the file with default values. */
    public static void load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("primitive_menagerie.json");
        JsonObject root = null;
        boolean rewrite = !Files.exists(file);

        if (!rewrite) {
            try (Reader reader = Files.newBufferedReader(file)) {
                JsonElement parsed = JsonParser.parseReader(reader);
                if (parsed != null && parsed.isJsonObject()) {
                    root = parsed.getAsJsonObject();
                } else {
                    rewrite = true;
                }
            } catch (Exception e) {
                PrimitiveMenagerie.LOGGER.error("Failed to read Primitive Menagerie config {}, using defaults", file, e);
                rewrite = true;
            }
        }

        if (root == null) {
            root = new JsonObject();
        }

        VALUES.clear();

        for (Map.Entry<String, Object> entry : DEFAULTS.entrySet()) {
            String key = entry.getKey();
            Object fallback = entry.getValue();
            Object parsed = readValue(root, key, fallback);

            if (parsed == null) {
                parsed = fallback;
                rewrite = true;
            }

            VALUES.put(key, parsed);
        }

        if (rewrite) {
            try {
                Files.createDirectories(file.getParent());
                JsonObject out = new JsonObject();
                for (Map.Entry<String, Object> entry : VALUES.entrySet()) {
                    out.addProperty(COMMENT_PREFIX + entry.getKey(), COMMENTS.get(entry.getKey()));
                    out.add(entry.getKey(), toJson(entry.getValue()));
                }
                try (Writer writer = Files.newBufferedWriter(file)) {
                    GSON.toJson(out, writer);
                }
            } catch (Exception e) {
                PrimitiveMenagerie.LOGGER.error("Failed to write Primitive Menagerie config {}", file, e);
            }
        }
    }

    private static Object readValue(JsonObject root, String key, Object fallback) {
        if (!root.has(key)) {
            return null;
        }

        JsonElement element = root.get(key);

        try {
            if (fallback instanceof Boolean) {
                return element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean() ? element.getAsBoolean() : null;
            } else if (fallback instanceof Integer) {
                return element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber() ? element.getAsInt() : null;
            } else if (fallback instanceof List<?>) {
                if (!element.isJsonArray()) {
                    return null;
                }
                List<Integer> list = new ArrayList<>();
                for (JsonElement item : element.getAsJsonArray()) {
                    list.add(item.getAsInt());
                }
                return list;
            }
        } catch (Exception e) {
            return null;
        }

        return null;
    }

    private static JsonElement toJson(Object value) {
        if (value instanceof Boolean bool) {
            return com.google.gson.JsonParser.parseString(bool.toString());
        }
        if (value instanceof Integer number) {
            return com.google.gson.JsonParser.parseString(number.toString());
        }
        JsonArray array = new JsonArray();
        if (value instanceof List<?> list) {
            for (Object item : list) {
                array.add((Integer) item);
            }
        }
        return array;
    }

    private static boolean bool(String key) {
        Object value = VALUES.get(key);
        return value instanceof Boolean b ? b : (Boolean) DEFAULTS.get(key);
    }

    private static int integer(String key) {
        Object value = VALUES.get(key);
        return value instanceof Integer i ? i : (Integer) DEFAULTS.get(key);
    }

    @SuppressWarnings("unchecked")
    private static List<Integer> intList(String key) {
        Object value = VALUES.get(key);
        return value instanceof List<?> ? (List<Integer>) value : (List<Integer>) DEFAULTS.get(key);
    }

    // ---------------------------------------------------------------------------------------------
    // Mob Activation getters
    // ---------------------------------------------------------------------------------------------
    public static boolean getEnableChameleon() { return bool("Enable Chameleon"); }
    public static boolean getEnableTreasureSlime() { return bool("Enable Treasure Slime"); }
    public static boolean getEnableHauntedTool() { return bool("Enable Haunted Tool"); }
    public static boolean getEnableGroveSprite() { return bool("Enable Grove Sprite"); }
    public static boolean getEnableEnchantedBook() { return bool("Enable Bewitched Tome"); }
    public static boolean getEnableFilchLizard() { return bool("Enable Filch Lizard"); }
    public static boolean getEnableBrainSlime() { return bool("Enable Brain Slime"); }
    public static boolean getEnableRocketCreeper() { return bool("Enable Rocket Creeper"); }
    public static boolean getEnableFestiveCreeper() { return bool("Enable Festive Creeper"); }
    public static boolean getEnableSupportCreeper() { return bool("Enable Support Creeper"); }
    public static boolean getEnableSkeletonWarrior() { return bool("Enable Skeleton Warrior"); }
    public static boolean getEnableBlazingJuggernaut() { return bool("Enable Blazing Juggernaut"); }
    public static boolean getEnableLilyLurker() { return bool("Enable Lily Lurker"); }
    public static boolean getEnableSpiderFamily() { return bool("Enable Spider Family"); }
    public static boolean getEnableTrollager() { return bool("Enable Troll"); }
    public static boolean getEnableLostMiner() { return bool("Enable Lost Miner"); }
    public static boolean getEnableMerchant() { return bool("Enable Traveling Merchant"); }
    public static boolean getEnableDodo() { return bool("Enable Dodo"); }
    public static boolean getEnableMimic() { return bool("Enable Mimic"); }
    public static boolean getEnableSheepman() { return bool("Enable Sheepman"); }
    public static boolean getEnableGoblin() { return bool("Enable Goblin"); }
    public static boolean getEnableHarpy() { return bool("Enable Harpy"); }
    public static boolean getEnableFlameSpewer() { return bool("Enable Flame Spewer"); }
    public static boolean getEnableVoidWatcher() { return bool("Enable Void Eye"); }

    // ---------------------------------------------------------------------------------------------
    // Mob Specific getters (names kept from the original PrimitiveMobsConfigSpecial)
    // ---------------------------------------------------------------------------------------------
    public static boolean getMinerInVillage() { return bool("The Miner profession spawns in villages"); }
    public static boolean getFestiveCreeperDestruction() { return bool("Festive Creeper tnt harms terrain"); }
    public static int getMaxSpiderFamilySize() { return integer("Max Spider Family Size"); }
    public static boolean getLostMinerSounds() { return bool("Lost Miner makes villager sounds"); }
    public static boolean getTrollDestruction() { return bool("Trollager can destroy terrain"); }
    public static int getTameableSlimeChance() { return integer("Chance that a tameable Treasure Slime spawns"); }
    public static int getFilchLizardLootChance() { return integer("Chance that a Filch Lizard spawns holding loot"); }
    public static boolean getMerchantCanSettle() { return bool("Traveling Merchant can settle"); }
    public static boolean getMimicGeneratesInCaves() { return bool("Mimic chests generate in caves"); }
    public static boolean getDodoMycelium() { return bool("Dodos convert Grass into Mycelium"); }
    public static boolean getTravelerVisit() { return bool("Traveling Merchant enters houses"); }
    public static boolean getRocketCreeperAlwaysJump() { return bool("Rocket Creepers always jump, even without adequate room"); }
    public static int getMimicRarity() { return integer("Spawn Rate of Mimics"); }
    public static boolean getHauntedToolDurability() { return bool("Haunted Tool drop full durability"); }
    public static boolean getGroveSpritesPlant() { return bool("Grove Sprites plant saplings"); }

    public static int[] getLostMinerLootRange() {
        List<Integer> values = intList("Lost Miner emerald loot range");
        int[] result = new int[values.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = values.get(i);
        }
        return result;
    }
}
