/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.bootstrap;

import com.pouffydev.krystal_core.foundation.registry.definition.block.BlockDefinition;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.block.HerbBlock;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.neoforged.neoforge.common.Tags;

import java.util.Arrays;

public class AgresticConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> IRONWOOD_TREE = makeKey("ironwood_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OLIVE_TREE = makeKey("olive_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> APPLE_TREE = makeKey("apple_tree");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ALOE_VERA = makeKey("aloe_vera");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOD_ORCHID = makeKey("blood_orchid");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CHAMOMILE = makeKey("chamomile");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CLOUDSBLUFF = makeKey("cloudsbluff");
    public static final ResourceKey<ConfiguredFeature<?, ?>> COHOSH = makeKey("cohosh");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DEATHSTALK = makeKey("deathstalk");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CORE_ROOT = makeKey("core_root");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GINSENG = makeKey("ginseng");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HORSETAIL = makeKey("horsetail");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MARSH_MALLOW = makeKey("marsh_mallow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOONCAP = makeKey("mooncap");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VANTA_LILY = makeKey("vanta_lily");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WIND_THISTLE = makeKey("wind_thistle");

    private static ResourceKey<ConfiguredFeature<?, ?>> makeKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Agrestic.location(name));
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        // Ironwood Tree
        register(context, IRONWOOD_TREE, Feature.TREE, createStraightBlobTree(AgresticBlocks.IRONWOOD.log().block(), AgresticBlocks.IRONWOOD.leaves().block(), 6, 7, 0, 2).ignoreVines().build());

        // Olive Tree
        register(context, OLIVE_TREE, Feature.TREE, createStraightBlobTree(AgresticBlocks.OLIVE.log().block(), AgresticBlocks.OLIVE.leaves().block(), 4, 3, 0, 2).ignoreVines().build());

        // Apple Tree
        register(context, APPLE_TREE, Feature.TREE, createStraightBlobTree(Blocks.OAK_LOG, AgresticBlocks.APPLE_LEAVES.block(), 4, 2, 0, 2).ignoreVines().build());


        // Herbs
        register(context, ALOE_VERA, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.ALOE_VERA, BlockTags.DIRT, BlockTags.SAND));
        register(context, BLOOD_ORCHID, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.BLOOD_ORCHID, BlockTags.DIRT));
        register(context, CHAMOMILE, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.CHAMOMILE, BlockTags.DIRT));
        register(context, CLOUDSBLUFF, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.CLOUDSBLUFF, BlockTags.DIRT));
        register(context, COHOSH, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.COHOSH, BlockTags.DIRT));
        register(context, DEATHSTALK, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.DEATHSTALK, BlockTags.BASE_STONE_NETHER, Tags.Blocks.GRAVELS));
        register(context, CORE_ROOT, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.CORE_ROOT, 10, 7, 3, Tags.Blocks.STONES, Tags.Blocks.GRAVELS));
        register(context, GINSENG, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.GINSENG, BlockTags.DIRT));
        register(context, HORSETAIL, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.HORSETAIL, BlockTags.DIRT));
        register(context, MARSH_MALLOW, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.MARSH_MALLOW, BlockTags.DIRT));
        register(context, MOONCAP, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.MOONCAP, 8, 7, 3, Tags.Blocks.STONES, BlockTags.DIRT));
        register(context, VANTA_LILY, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.VANTA_LILY, BlockTags.DIRT));
        register(context, WIND_THISTLE, Feature.RANDOM_PATCH, createHerb(AgresticBlocks.WIND_THISTLE, BlockTags.DIRT));

    }

    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(
            Block logBlock, Block leavesBlock, int baseHeight, int heightRandA, int heightRandB, int radius
    ) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(logBlock),
                new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB),
                BlockStateProvider.simple(leavesBlock),
                new BlobFoliagePlacer(ConstantInt.of(radius), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        );
    }

    @SafeVarargs
    private static RandomPatchConfiguration createHerb(BlockDefinition<HerbBlock> block, TagKey<Block>... supportTags) {
        BlockPredicate[] supports = Arrays.stream(supportTags).map((t) -> BlockPredicate.matchesTag(Direction.DOWN.getNormal(), t)).toArray(BlockPredicate[]::new);
        return new RandomPatchConfiguration(96, 7, 3,
                PlacementUtils.filtered(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(block.block().defaultBlockState().setValue(HerbBlock.AGE, 6)))),
                        BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.anyOf(supports))));
    }

    @SafeVarargs
    private static RandomPatchConfiguration createHerb(BlockDefinition<HerbBlock> block, int tries, int xzSpread, int ySpread, TagKey<Block>... supportTags) {
        BlockPredicate[] supports = Arrays.stream(supportTags).map((t) -> BlockPredicate.matchesTag(Direction.DOWN.getNormal(), t)).toArray(BlockPredicate[]::new);
        return new RandomPatchConfiguration(tries, xzSpread, ySpread,
                PlacementUtils.filtered(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder().add(block.block().defaultBlockState().setValue(HerbBlock.AGE, 6)))),
                        BlockPredicate.allOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.anyOf(supports))));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }


}
