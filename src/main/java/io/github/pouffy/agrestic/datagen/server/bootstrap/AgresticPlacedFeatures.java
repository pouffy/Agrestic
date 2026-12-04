/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.bootstrap;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class AgresticPlacedFeatures {
    public static final ResourceKey<PlacedFeature> IRONWOOD_TREE = makeKey("ironwood_tree");
    public static final ResourceKey<PlacedFeature> OLIVE_TREE = makeKey("olive_tree");

    public static final ResourceKey<PlacedFeature> ALOE_VERA = makeKey("aloe_vera");
    public static final ResourceKey<PlacedFeature> BLOOD_ORCHID = makeKey("blood_orchid");
    public static final ResourceKey<PlacedFeature> CHAMOMILE = makeKey("chamomile");
    public static final ResourceKey<PlacedFeature> CLOUDSBLUFF = makeKey("cloudsbluff");
    public static final ResourceKey<PlacedFeature> COHOSH = makeKey("cohosh");
    public static final ResourceKey<PlacedFeature> DEATHSTALK = makeKey("deathstalk");
    public static final ResourceKey<PlacedFeature> CORE_ROOT = makeKey("core_root");
    public static final ResourceKey<PlacedFeature> GINSENG = makeKey("ginseng");
    public static final ResourceKey<PlacedFeature> HORSETAIL = makeKey("horsetail");
    public static final ResourceKey<PlacedFeature> MARSH_MALLOW = makeKey("marsh_mallow");
    public static final ResourceKey<PlacedFeature> MOONCAP_SURFACE = makeKey("mooncap_surface");
    public static final ResourceKey<PlacedFeature> MOONCAP_CAVE = makeKey("mooncap_cave");
    public static final ResourceKey<PlacedFeature> VANTA_LILY = makeKey("vanta_lily");
    public static final ResourceKey<PlacedFeature> WIND_THISTLE = makeKey("wind_thistle");

    private static ResourceKey<PlacedFeature> makeKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Agrestic.location(name));
    }

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> featureLookup = context.lookup(Registries.CONFIGURED_FEATURE);

        // Ironwood Tree
        register(context, IRONWOOD_TREE, featureLookup.getOrThrow(AgresticConfiguredFeatures.IRONWOOD_TREE), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 1), AgresticBlocks.IRONWOOD_SAPLING.block()));

        // Olive Tree
        register(context, OLIVE_TREE, featureLookup.getOrThrow(AgresticConfiguredFeatures.OLIVE_TREE), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.05f, 1), AgresticBlocks.OLIVE_SAPLING.block()));

        //Herbs
        register(context, ALOE_VERA, featureLookup.getOrThrow(AgresticConfiguredFeatures.ALOE_VERA), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, BLOOD_ORCHID, featureLookup.getOrThrow(AgresticConfiguredFeatures.BLOOD_ORCHID), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, CHAMOMILE, featureLookup.getOrThrow(AgresticConfiguredFeatures.CHAMOMILE), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, CLOUDSBLUFF, featureLookup.getOrThrow(AgresticConfiguredFeatures.CLOUDSBLUFF), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, COHOSH, featureLookup.getOrThrow(AgresticConfiguredFeatures.COHOSH), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, DEATHSTALK, featureLookup.getOrThrow(AgresticConfiguredFeatures.DEATHSTALK), RarityFilter.onAverageOnceEvery(7), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(0), VerticalAnchor.belowTop(0)), BiomeFilter.biome());
        register(context, CORE_ROOT, featureLookup.getOrThrow(AgresticConfiguredFeatures.CORE_ROOT), RarityFilter.onAverageOnceEvery(10), InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(256), VerticalAnchor.aboveBottom(0)), EnvironmentScanPlacement.scanningFor(Direction.UP, BlockPredicate.solid(), 12), RandomOffsetPlacement.of(ConstantInt.of(0), ConstantInt.of(1)), BiomeFilter.biome());
        register(context, GINSENG, featureLookup.getOrThrow(AgresticConfiguredFeatures.GINSENG), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, HORSETAIL, featureLookup.getOrThrow(AgresticConfiguredFeatures.HORSETAIL), RarityFilter.onAverageOnceEvery(8), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, MARSH_MALLOW, featureLookup.getOrThrow(AgresticConfiguredFeatures.MARSH_MALLOW), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, MOONCAP_SURFACE, featureLookup.getOrThrow(AgresticConfiguredFeatures.MOONCAP), RarityFilter.onAverageOnceEvery(42), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, MOONCAP_CAVE, featureLookup.getOrThrow(AgresticConfiguredFeatures.MOONCAP), RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(35), VerticalAnchor.belowTop(-64)), BiomeFilter.biome());
        register(context, VANTA_LILY, featureLookup.getOrThrow(AgresticConfiguredFeatures.VANTA_LILY), RarityFilter.onAverageOnceEvery(12), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
        register(context, WIND_THISTLE, featureLookup.getOrThrow(AgresticConfiguredFeatures.WIND_THISTLE), RarityFilter.onAverageOnceEvery(5), InSquarePlacement.spread(), HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING), BiomeFilter.biome());
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }
}
