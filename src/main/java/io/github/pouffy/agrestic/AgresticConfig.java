/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic;

import io.github.pouffy.agrestic.core.data.BooleanConfigCondition;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgresticConfig {
    private final static String CATEGORY_GENERAL = "general";
    private final static String CATEGORY_RECIPES = "recipes";
    private final static String CATEGORY_DEBUG = "debug";
    private final static String CATEGORY_BLOCKS = "blocks";
    private final static String CATEGORY_WORLD = "world";
    private final static String CATEGORY_COMPAT = "compat";

    public static class Server {
        public final ModConfigSpec.ConfigValue<Integer> minBrewQualityChange;
        public final ModConfigSpec.ConfigValue<Integer> maxBrewQualityChange;

        Server(ModConfigSpec.Builder builder) {
            builder.push(CATEGORY_GENERAL);
            minBrewQualityChange = builder.comment("the minimum amount of increase that booze culture will provide to the new brew, in percent").defineInRange("minQualityChange", -1, -50, 50);
            maxBrewQualityChange = builder.comment("the maximum amount of increase that booze culture will provide to the new brew, in percent").defineInRange("maxQualityChange", 4, -50, 50);
        }
    }

    public static class Client {
        public final ModConfigSpec.BooleanValue foodEffectTooltips;

        public final ModConfigSpec.BooleanValue loginMessage;
        public final ModConfigSpec.BooleanValue displayContainedFluids;

        public final ModConfigSpec.BooleanValue disableRetortOutline;

        Client(ModConfigSpec.Builder builder) {
            builder.push(CATEGORY_GENERAL);
            foodEffectTooltips = builder.define("foodEffectTooltips", true);
            builder.pop();
            builder.push(CATEGORY_DEBUG);
            loginMessage = builder.define("loginMessage", true);
            displayContainedFluids = builder.define("displayContainedFluids", false);
            builder.pop();
            builder.push(CATEGORY_BLOCKS);
            disableRetortOutline = builder.define("disableRetortOutline", false);
            builder.pop();
        }
    }

    public static class Common {
        public static final List<String> RECIPE_KEYS = List.of(
                "rotten_flesh_tallow_cooking", "olive_oiling", "vanta_oiling"
        );
        public final Map<String, ModConfigSpec.BooleanValue> RECIPES = new HashMap<>();

        public final ModConfigSpec.BooleanValue honeyRegeneration;
        public final ModConfigSpec.BooleanValue potionImprovements;

        Common(ModConfigSpec.Builder builder) {
            builder.push(CATEGORY_GENERAL);
            honeyRegeneration = builder.define("honeyRegeneration", true);
            potionImprovements = builder.define("potionImprovements", true);
            builder.pop();
            builder.push(CATEGORY_RECIPES);
            builder.worldRestart();
            for (String recipe : RECIPE_KEYS) {
                RECIPES.put(recipe, builder.define(recipe, true));
            }
            builder.pop();
        }
    }

    public static class Startup {

        Startup(ModConfigSpec.Builder builder) {

        }
    }

    public static final ModConfigSpec serverSpec;
    public static final Server SERVER;
    public static final ModConfigSpec clientSpec;
    public static final Client CLIENT;
    public static final ModConfigSpec commonSpec;
    public static final Common COMMON;
    public static final ModConfigSpec startupSpec;
    public static final Startup STARTUP;

    static {
        final Pair<Server, ModConfigSpec> server = new ModConfigSpec.Builder().configure(Server::new);
        serverSpec = server.getRight();
        SERVER = server.getLeft();
        final Pair<Client, ModConfigSpec> client = new ModConfigSpec.Builder().configure(Client::new);
        clientSpec = client.getRight();
        CLIENT = client.getLeft();
        final Pair<Common, ModConfigSpec> common = new ModConfigSpec.Builder().configure(Common::new);
        commonSpec = common.getRight();
        COMMON = common.getLeft();
        final Pair<Startup, ModConfigSpec> startup = new ModConfigSpec.Builder().configure(Startup::new);
        startupSpec = startup.getRight();
        STARTUP = startup.getLeft();

        COMMON.RECIPES.forEach((recipe, value) -> BooleanConfigCondition.OPTIONS.put(recipe, value::get));
    }
}
