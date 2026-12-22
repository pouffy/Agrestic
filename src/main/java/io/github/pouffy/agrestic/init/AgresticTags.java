/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.core.SharedTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.material.Fluid;

public class AgresticTags {
    public static final SharedTag OLIVE_LOGS = createSharedTag("olive_logs");
    public static final SharedTag IRONWOOD_LOGS = createSharedTag("ironwood_logs");
    public static final TagKey<Item> RENDER_UPRIGHT = createItemTag("render_upright");
    public static final SharedTag FERTILE_SOILS = createSharedTag("fertile_soils");

    public static final TagKey<Item> OLIVE_OILING_WHITELIST = createItemTag("olive_oiling_whitelist");
    public static final TagKey<Item> VANTA_OILING_WHITELIST = createItemTag("vanta_oiling_whitelist");

    public static final TagKey<Block> HERBS_CAN_SURVIVE_ON = createBlockTag("herbs_can_survive_on");
    public static final TagKey<Block> EVAPORATION_BOOSTERS = createBlockTag("evaporation_boosters");

    public static final TagKey<Fluid> APPLE_JUICE = createFluidTag("apple_juice");
    public static final TagKey<Fluid> GOLDEN_APPLE_JUICE = createFluidTag("golden_apple_juice");
    public static final TagKey<Fluid> GRAPE_JUICE = createFluidTag("grape_juice");
    public static final TagKey<Fluid> SWEET_BERRY_JUICE = createFluidTag("sweet_berry_juice");
    public static final TagKey<Fluid> IRONBERRY_JUICE = createFluidTag("ironberry_juice");
    public static final TagKey<Fluid> ALE_WORT = createFluidTag("ale_wort");
    public static final TagKey<Fluid> OLIVE_OIL = createFluidTag("olive_oil");
    public static final TagKey<Fluid> VANTA_OIL = createFluidTag("vanta_oil");

    public static final TagKey<Fluid> ALE = createFluidTag("ale");
    public static final TagKey<Fluid> CIDER = createFluidTag("cider");
    public static final TagKey<Fluid> IRON_WINE = createFluidTag("iron_wine");
    public static final TagKey<Fluid> MEAD = createFluidTag("mead");
    public static final TagKey<Fluid> SWEET_BERRY_WINE = createFluidTag("sweet_berry_wine");
    public static final TagKey<Fluid> WINE = createFluidTag("wine");
    public static final TagKey<Fluid> AMBROSIA = createFluidTag("ambrosia");

    public static final TagKey<Fluid> RESIN_OIL = createFluidTag("nomansland:resin_oil");
    public static final TagKey<Fluid> RESIN_OIL_C = createFluidTag("c:resin_oil");
    public static final TagKey<Item> MAKES_RESIN_OIL = createItemTag("nomansland:makes_resin_oil");

    public static final SharedTag BOOKSHELVES = createSharedTag("nomansland", "bookshelves");
    public static final SharedTag TRIMMED_PLANKS = createSharedTag("nomansland", "trimmed_planks");

    public static final TagKey<EntityType<?>> DENSE_HERB_UNAFFECTED = createEntityTag("dense_herb_unaffected");
    public static final TagKey<EntityType<?>> PRICKLY_HERB_UNAFFECTED = createEntityTag("prickly_herb_unaffected");

    public AgresticTags() {
    }

    private static SharedTag createSharedTag(String name) {
        return new SharedTag(name);
    }

    private static SharedTag createSharedTag(String namespace, String name) {
        return new SharedTag(namespace, name);
    }

    private static TagKey<Item> createItemTag(String name) {
        return TagKey.create(Registries.ITEM, Agrestic.location(name));
    }

    private static TagKey<Block> createBlockTag(String name) {
        return TagKey.create(Registries.BLOCK, Agrestic.location(name));
    }

    private static TagKey<Fluid> createFluidTag(String name) {
        return TagKey.create(Registries.FLUID, Agrestic.location(name));
    }

    private static TagKey<Biome> createBiomeTag(String name) {
        return TagKey.create(Registries.BIOME, Agrestic.location(name));
    }

    private static TagKey<EntityType<?>> createEntityTag(String name) {
        return TagKey.create(Registries.ENTITY_TYPE, Agrestic.location(name));
    }

    private static TagKey<DamageType> createDamageTypeTag(String name) {
        return TagKey.create(Registries.DAMAGE_TYPE, Agrestic.location(name));
    }

    private static TagKey<Structure> createStructureTag(String name) {
        return TagKey.create(Registries.STRUCTURE, Agrestic.location(name));
    }

    public static class FeatureAddition {
        public static final TagKey<Biome> HAS_IRONWOOD_TREES = createBiomeTag("feature_addition/has_ironwood_trees");
        public static final TagKey<Biome> HAS_OLIVE_TREES = createBiomeTag("feature_addition/has_olive_trees");

        public static final TagKey<Biome> HAS_ALOE_VERA = createBiomeTag("feature_addition/has_aloe_vera");
        public static final TagKey<Biome> HAS_BLOOD_ORCHID = createBiomeTag("feature_addition/has_blood_orchid");
        public static final TagKey<Biome> HAS_CHAMOMILE = createBiomeTag("feature_addition/has_chamomile");
        public static final TagKey<Biome> HAS_CLOUDSBLUFF = createBiomeTag("feature_addition/has_cloudsbluff");
        public static final TagKey<Biome> HAS_COHOSH = createBiomeTag("feature_addition/has_cohosh");
        public static final TagKey<Biome> HAS_DEATHSTALK = createBiomeTag("feature_addition/has_deathstalk");
        public static final TagKey<Biome> HAS_CORE_ROOT = createBiomeTag("feature_addition/has_core_root");
        public static final TagKey<Biome> HAS_GINSENG = createBiomeTag("feature_addition/has_ginseng");
        public static final TagKey<Biome> HAS_HORSETAIL = createBiomeTag("feature_addition/has_horsetail");
        public static final TagKey<Biome> HAS_MARSH_MALLOW = createBiomeTag("feature_addition/has_marsh_mallow");
        public static final TagKey<Biome> HAS_SURFACE_MOONCAP = createBiomeTag("feature_addition/has_mooncap/surface");
        public static final TagKey<Biome> HAS_CAVE_MOONCAP = createBiomeTag("feature_addition/has_mooncap/cave");
        public static final TagKey<Biome> HAS_VANTA_LILY = createBiomeTag("feature_addition/has_vanta_lily");
        public static final TagKey<Biome> HAS_WIND_THISTLE = createBiomeTag("feature_addition/has_wind_thistle");

        public FeatureAddition() {
        }
    }

    public static class FeatureRemoval {

        public FeatureRemoval() {
        }
    }
}
