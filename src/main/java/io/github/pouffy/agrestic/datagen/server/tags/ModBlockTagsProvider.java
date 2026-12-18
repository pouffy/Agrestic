/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.tags;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.compat.nomansland.NoMansLandIntegration;
import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Agrestic.MODID, existingFileHelper);
    }

    @SuppressWarnings("unchecked")
    protected void addTags(HolderLookup.Provider provider) {
        for(DeferredHolder<Block, ? extends Block> holder : AgresticBlocks.getBlocks()) {
            if (holder.get() instanceof FlowerBlock) {
                this.tag(BlockTags.SMALL_FLOWERS).add(holder.get());
            }

            if (holder.get() instanceof WallBlock) {
                this.tag(BlockTags.WALLS).add(holder.get());
            }

            if (holder.get() instanceof SaplingBlock) {
                this.tag(BlockTags.SAPLINGS).add(holder.get());
            }

            if (holder.get() instanceof LeavesBlock) {
                this.tag(BlockTags.LEAVES).add(holder.get());
            }

            if (holder.get() instanceof SlabBlock) {
                this.tag(BlockTags.SLABS).add(holder.get());
            }

            if (holder.get() instanceof StairBlock) {
                this.tag(BlockTags.STAIRS).add(holder.get());
            }
        }

        for(AgresticBlocks.Woodset woodset : AgresticBlocks.WOODSETS) {
            this.tag(BlockTags.STANDING_SIGNS).add(woodset.sign().get());
            this.tag(BlockTags.WALL_SIGNS).add(woodset.wallSign().get());
            this.tag(BlockTags.CEILING_HANGING_SIGNS).add(woodset.hangingSign().get());
            this.tag(BlockTags.WALL_HANGING_SIGNS).add(woodset.hangingWallSign().get());
            this.tag(BlockTags.PLANKS).add(woodset.planks().get());
            this.tag(Tags.Blocks.FENCE_GATES_WOODEN).add(woodset.fenceGate().get());
            this.tag(BlockTags.FENCE_GATES).add(woodset.fenceGate().get());
            this.tag(Tags.Blocks.FENCES_WOODEN).add(woodset.fence().get());
            this.tag(BlockTags.WOODEN_FENCES).add(woodset.fence().get());
            this.tag(BlockTags.WOODEN_STAIRS).add(woodset.stairs().get());
            this.tag(BlockTags.WOODEN_BUTTONS).add(woodset.button().get());
            this.tag(BlockTags.WOODEN_DOORS).add(woodset.door().get());
            this.tag(BlockTags.WOODEN_SLABS).add(woodset.slab().get());
            this.tag(BlockTags.WOODEN_PRESSURE_PLATES).add(woodset.pressurePlate().get());
            this.tag(BlockTags.WOODEN_TRAPDOORS).add(woodset.trapdoor().get());
            this.tag(BlockTags.LOGS).add(woodset.log().get());
            this.tag(Tags.Blocks.STRIPPED_LOGS).add(woodset.strippedLog().get());
            this.tag(Tags.Blocks.STRIPPED_WOODS).add(woodset.strippedWood().get());

            mineable(BlockTags.MINEABLE_WITH_AXE,
                    woodset.sign(), woodset.wallSign(),
                    woodset.hangingSign(), woodset.hangingWallSign(),
                    woodset.planks(), woodset.stairs(), woodset.slab(),
                    woodset.fenceGate(), woodset.fence(),
                    woodset.door(), woodset.trapdoor(),
                    woodset.pressurePlate(), woodset.button(),
                    woodset.strippedLog(), woodset.strippedWood(),
                    woodset.log(), woodset.wood()
            );
            mineable(BlockTags.MINEABLE_WITH_HOE, woodset.leaves());
            if (CompatManager.NOMANSLAND.isLoaded()) {
                String woodType = woodset.sign().get().type().name().replace("agrestic:", "");
                this.tag(BlockTags.MINEABLE_WITH_AXE)
                        .addOptional(Agrestic.location(woodType + "_bookshelf"))
                        .addOptional(Agrestic.location("trimmed_" + woodType + "_planks"));

                this.tag(AgresticTags.BOOKSHELVES.blockTag()).addOptional(Agrestic.location(woodType + "_bookshelf"));
                this.tag(AgresticTags.TRIMMED_PLANKS.blockTag()).addOptional(Agrestic.location("trimmed_" + woodType + "_planks"));
            }
        }

        this.tag(AgresticTags.OLIVE_LOGS.blockTag()).add(AgresticBlocks.OLIVE.log().get(), AgresticBlocks.OLIVE.wood().get(), AgresticBlocks.OLIVE.strippedLog().get(), AgresticBlocks.OLIVE.strippedWood().get());
        this.tag(AgresticTags.IRONWOOD_LOGS.blockTag()).add(AgresticBlocks.IRONWOOD.log().get(), AgresticBlocks.IRONWOOD.wood().get(), AgresticBlocks.IRONWOOD.strippedLog().get(), AgresticBlocks.IRONWOOD.strippedWood().get());
        this.tag(BlockTags.LOGS_THAT_BURN).addTags(AgresticTags.OLIVE_LOGS.blockTag(), AgresticTags.IRONWOOD_LOGS.blockTag());
        this.tag(BlockTags.OVERWORLD_NATURAL_LOGS).addTags(AgresticTags.OLIVE_LOGS.blockTag(), AgresticTags.IRONWOOD_LOGS.blockTag());

        this.tag(AgresticTags.HERBS_CAN_SURVIVE_ON).addTags(Tags.Blocks.VILLAGER_FARMLANDS).add(Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL);

        mineable(BlockTags.MINEABLE_WITH_PICKAXE,
                AgresticBlocks.EVAPORATING_BASIN,
                AgresticBlocks.BASIC_CONDENSER, AgresticBlocks.BASIC_RETORT,
                AgresticBlocks.ADVANCED_CONDENSER, AgresticBlocks.ADVANCED_RETORT
        );

        mineable(BlockTags.MINEABLE_WITH_AXE,
                AgresticBlocks.CRUSHING_TUB, AgresticBlocks.FLUID_BARREL, AgresticBlocks.BREWING_BARREL
        );

        mineable(BlockTags.MINEABLE_WITH_HOE,
                AgresticBlocks.APPLE_LEAVES,
                AgresticBlocks.ALOE_VERA, AgresticBlocks.BLOOD_ORCHID, AgresticBlocks.CHAMOMILE,
                AgresticBlocks.CLOUDSBLUFF, AgresticBlocks.COHOSH, AgresticBlocks.CORE_ROOT,
                AgresticBlocks.DEATHSTALK, AgresticBlocks.GINSENG, AgresticBlocks.HORSETAIL,
                AgresticBlocks.MARSH_MALLOW, AgresticBlocks.MOONCAP, AgresticBlocks.VANTA_LILY,
                AgresticBlocks.WIND_THISTLE, AgresticBlocks.CHILLI_PEPPERS
        );
    }

    @SafeVarargs
    protected final void mineable(TagKey<Block> tag, Supplier<? extends Block>... blocks) {
        List.of(blocks).forEach(block -> this.tag(tag).add(block.get()));
    }

    @SafeVarargs
    protected final void addToTags(Block block, TagKey<Block>... blockTags) {
        List.of(blockTags).forEach((blockTag) -> this.tag(blockTag).add(block));
    }

    @SafeVarargs
    protected final void addToTags(TagKey<Block> block, TagKey<Block>... blockTags) {
        List.of(blockTags).forEach((blockTag) -> this.tag(blockTag).addTag(block));
    }
}
