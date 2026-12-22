/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.tags;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.item.DrinkableItem;
import io.github.pouffy.agrestic.compat.CompatManager;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticFluids;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.Nullable;
import slimeknights.mantle.registration.object.FluidObject;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Agrestic.MODID, existingFileHelper);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for(DeferredHolder<Block, ? extends Block> holder : AgresticBlocks.getBlocks()) {
            if (holder.get().asItem() != Items.AIR) {
                if (holder.get() instanceof FlowerBlock) {
                    this.tag(ItemTags.SMALL_FLOWERS).add(holder.get().asItem());
                }

                if (holder.get() instanceof WallBlock) {
                    this.tag(ItemTags.WALLS).add(holder.get().asItem());
                }

                if (holder.get() instanceof SaplingBlock) {
                    this.tag(ItemTags.SAPLINGS).add(holder.get().asItem());
                }

                if (holder.get() instanceof LeavesBlock) {
                    this.tag(ItemTags.LEAVES).add(holder.get().asItem());
                }

                if (holder.get() instanceof SlabBlock) {
                    this.tag(ItemTags.SLABS).add(holder.get().asItem());
                }
            }
        }

        for(DeferredHolder<Item, ? extends Item> holder : AgresticItems.getItems()) {
            if (holder.get() instanceof BoatItem) {
                this.tag(ItemTags.BOATS).add(holder.get());
            }
        }

        for(AgresticBlocks.Woodset woodset : AgresticBlocks.WOODSETS) {
            this.tag(ItemTags.SIGNS).add(woodset.sign().asItem());
            this.tag(ItemTags.HANGING_SIGNS).add(woodset.hangingSign().asItem());
            this.tag(ItemTags.PLANKS).add(woodset.planks().asItem());
            this.tag(Tags.Items.FENCE_GATES_WOODEN).add(woodset.fenceGate().asItem());
            this.tag(Tags.Items.FENCES_WOODEN).add(woodset.fence().asItem());
            this.tag(ItemTags.WOODEN_FENCES).add(woodset.fence().asItem());
            this.tag(ItemTags.WOODEN_STAIRS).add(woodset.stairs().asItem());
            this.tag(ItemTags.WOODEN_BUTTONS).add(woodset.button().asItem());
            this.tag(ItemTags.WOODEN_DOORS).add(woodset.door().asItem());
            this.tag(ItemTags.WOODEN_SLABS).add(woodset.slab().asItem());
            this.tag(ItemTags.WOODEN_PRESSURE_PLATES).add(woodset.pressurePlate().asItem());
            this.tag(ItemTags.WOODEN_TRAPDOORS).add(woodset.trapdoor().asItem());
            this.tag(ItemTags.LOGS).add(woodset.log().asItem());
            this.tag(Tags.Items.STRIPPED_LOGS).add(woodset.strippedLog().asItem());
            this.tag(Tags.Items.STRIPPED_WOODS).add(woodset.strippedWood().asItem());

            if (CompatManager.NOMANSLAND.isLoaded()) {
                String woodType = woodset.sign().get().type().name().replace("agrestic:", "");

                this.tag(AgresticTags.BOOKSHELVES.itemTag()).addOptional(Agrestic.location(woodType + "_bookshelf"));
                this.tag(AgresticTags.TRIMMED_PLANKS.itemTag()).addOptional(Agrestic.location("trimmed_" + woodType + "_planks"));
            }
        }

        this.tag(AgresticTags.OLIVE_LOGS.itemTag()).add(AgresticBlocks.OLIVE.log().asItem(), AgresticBlocks.OLIVE.wood().asItem(), AgresticBlocks.OLIVE.strippedLog().asItem(), AgresticBlocks.OLIVE.strippedWood().asItem());
        this.tag(AgresticTags.IRONWOOD_LOGS.itemTag()).add(AgresticBlocks.IRONWOOD.log().asItem(), AgresticBlocks.IRONWOOD.wood().asItem(), AgresticBlocks.IRONWOOD.strippedLog().asItem(), AgresticBlocks.IRONWOOD.strippedWood().asItem());
        this.tag(ItemTags.LOGS_THAT_BURN).addTags(AgresticTags.OLIVE_LOGS.itemTag(), AgresticTags.IRONWOOD_LOGS.itemTag());

        this.tag(AgresticTags.OLIVE_OILING_WHITELIST).addTags(
                Tags.Items.FOODS_BERRY,
                Tags.Items.FOODS_VEGETABLE,
                Tags.Items.FOODS_BREAD,
                Tags.Items.FOODS_SOUP,
                Tags.Items.FOODS_FRUIT,
                Tags.Items.FOODS_RAW_FISH,
                Tags.Items.FOODS_COOKED_FISH,
                Tags.Items.FOODS_RAW_MEAT,
                Tags.Items.FOODS_COOKED_MEAT
        ).remove(
                Items.CHORUS_FRUIT,
                Items.ENCHANTED_GOLDEN_APPLE
        ).addOptional(Agrestic.location("nomansland:hardtack"))
         .addOptional(Agrestic.location("nomansland:grilled_mushrooms"))
         .addOptional(Agrestic.location("nomansland:mashed_potatoes_with_mushrooms"))
         .addOptional(Agrestic.location("nomansland:pine_nuts"))
         .addOptional(Agrestic.location("nomansland:walnuts"))
         .addOptional(Agrestic.location("nomansland:trail_mix"))
        ;

        this.tag(AgresticTags.VANTA_OILING_WHITELIST).addTags(
                ItemTags.SWORDS,
                ItemTags.AXES
        ).add(
                Items.TRIDENT, Items.MACE
        );

        this.tag(AgresticTags.MAKES_RESIN_OIL)
                .add(AgresticItems.TALLOW.get());

        this.tag(Tags.Items.FOODS_BERRY).add(
                AgresticItems.GRAPES.get(),
                AgresticItems.IRONBERRIES.get(),
                AgresticItems.CHILLI_PEPPER.get(),
                AgresticItems.GHOST_PEPPER.get()
        );
        this.tag(Tags.Items.FOODS_FRUIT).add(
                AgresticItems.OLIVES.get()
        );
        this.tag(Tags.Items.SEEDS).add(
                AgresticBlocks.APPLE_SEEDS.asItem(),
                AgresticItems.CHILLI_PEPPER_SEEDS.get()
        );
        this.tag(Tags.Items.POTION_BOTTLE).add(
                AgresticItems.ELIXIR.get()
        );

        AgresticFluids.REGISTERED_FLUIDS.forEach(this::bucketTag);
        AgresticItems.getItems().forEach(this::drinkTag);
    }

    @SafeVarargs
    protected final void addToTags(Item item, TagKey<Item>... itemTags) {
        List.of(itemTags).forEach((itemTag) -> this.tag(itemTag).add(item));
    }

    @SafeVarargs
    protected final void addToTags(TagKey<Item> item, TagKey<Item>... itemTags) {
        List.of(itemTags).forEach((itemTag) -> this.tag(itemTag).addTag(item));
    }

    protected final void bucketTag(FluidObject<?> fluidObject) {
        if (fluidObject.getBucket() == null) return;
        TagKey<Item> bucketTag = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "buckets/" + fluidObject.id().getPath()));
        this.tag(bucketTag).add(fluidObject.getBucket());
        this.tag(Tags.Items.BUCKETS).add(fluidObject.getBucket());
    }

    protected final void drinkTag(DeferredHolder<Item, ? extends Item> holder) {
        if (!(holder.get() instanceof DrinkableItem)) return;
        String noBottle = holder.getKey().location().getPath().replace("_bottle", "");
        TagKey<Item> drinksTag = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "drinks/" + noBottle));
        this.tag(drinksTag).add(holder.get());
        this.tag(Tags.Items.DRINKS).add(holder.get());
        this.tag(Tags.Items.FOODS).add(holder.get());
    }
}
