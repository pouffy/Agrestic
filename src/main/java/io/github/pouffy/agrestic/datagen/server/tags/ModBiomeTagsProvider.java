/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.tags;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBiomeTagsProvider extends BiomeTagsProvider {

    public ModBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, Agrestic.MODID, existingFileHelper);
    }

    @SuppressWarnings("unchecked")
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(AgresticTags.FeatureAddition.HAS_IRONWOOD_TREES).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST, Tags.Biomes.IS_SWAMP, Tags.Biomes.IS_HILL, Tags.Biomes.IS_JUNGLE).remove(Tags.Biomes.IS_DRY);
        this.tag(AgresticTags.FeatureAddition.HAS_OLIVE_TREES).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST, Tags.Biomes.IS_HILL).remove(Tags.Biomes.IS_SNOWY);

        this.tag(AgresticTags.FeatureAddition.HAS_ALOE_VERA).addTags(Tags.Biomes.IS_SANDY, Tags.Biomes.IS_SAVANNA, Tags.Biomes.IS_BADLANDS);
        this.tag(AgresticTags.FeatureAddition.HAS_BLOOD_ORCHID).addTags(Tags.Biomes.IS_JUNGLE);
        this.tag(AgresticTags.FeatureAddition.HAS_CHAMOMILE).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST, Tags.Biomes.IS_SWAMP).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_CLOUDSBLUFF).addTags(Tags.Biomes.IS_MOUNTAIN).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_COHOSH).addTags(Tags.Biomes.IS_FOREST).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_DEATHSTALK).addTags(Tags.Biomes.IS_NETHER).remove(Biomes.BASALT_DELTAS);
        this.tag(AgresticTags.FeatureAddition.HAS_CORE_ROOT).addTags(Tags.Biomes.IS_OVERWORLD, Tags.Biomes.IS_CAVE);
        this.tag(AgresticTags.FeatureAddition.HAS_GINSENG).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_HORSETAIL).addTags(Tags.Biomes.IS_JUNGLE, Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST, Tags.Biomes.IS_SWAMP).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_MARSH_MALLOW).addTags(Tags.Biomes.IS_JUNGLE, Tags.Biomes.IS_SWAMP).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_SURFACE_MOONCAP).addTags(Tags.Biomes.IS_JUNGLE);
        this.tag(AgresticTags.FeatureAddition.HAS_CAVE_MOONCAP).addTags(Tags.Biomes.IS_OVERWORLD, Tags.Biomes.IS_CAVE);
        this.tag(AgresticTags.FeatureAddition.HAS_VANTA_LILY).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_FOREST).remove(Tags.Biomes.IS_SNOWY);
        this.tag(AgresticTags.FeatureAddition.HAS_WIND_THISTLE).addTags(Tags.Biomes.IS_PLAINS, Tags.Biomes.IS_MOUNTAIN).remove(Tags.Biomes.IS_SNOWY);
    }
}
