/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic;

import io.github.pouffy.agrestic.common.item.ElixirItem;
import io.github.pouffy.agrestic.compat.nomansland.NoMansLandIntegration;
import io.github.pouffy.agrestic.compat.CompatManager;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticDataComponents;
import io.github.pouffy.agrestic.init.AgresticFluids;
import io.github.pouffy.agrestic.init.AgresticItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class AgresticCreativeTab {
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Agrestic.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AGRICULTURE = registerTab("agriculture", () -> AgresticItems.OLIVES, AgresticCreativeTab::popAgriculture, (a) -> {});

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DECORATION = registerTab("decoration", AgresticBlocks.OLIVE::planks, AgresticCreativeTab::popDecoration, (a) -> {});

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ALCHEMY = registerTab("alchemy", () -> AgresticBlocks.ALOE_VERA, AgresticCreativeTab::popAlchemy, (a) -> {});

    public static void init(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }

    private static void popAgriculture(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        Consumer<ItemStack> consumer = output::accept;
        ///consumer.accept(AgresticItems.CATALOG.stack());
        ///consumer.accept(AgresticBlocks.FERTILE_SOIL.stack());

        for (AgresticBlocks.Woodset woodset : AgresticBlocks.WOODSETS) {
            consumer.accept(woodset.log().toStack());
            consumer.accept(woodset.wood().toStack());
            consumer.accept(woodset.strippedLog().toStack());
            consumer.accept(woodset.strippedWood().toStack());
            consumer.accept(woodset.leaves().toStack());
        }
        consumer.accept(AgresticBlocks.APPLE_LEAVES.toStack());
        consumer.accept(AgresticBlocks.APPLE_SAPLING.toStack());
        consumer.accept(AgresticBlocks.OLIVE_SAPLING.toStack());
        consumer.accept(AgresticBlocks.IRONWOOD_SAPLING.toStack());
        consumer.accept(AgresticBlocks.CRUSHING_TUB.toStack());
        consumer.accept(AgresticBlocks.EVAPORATING_BASIN.toStack());
        consumer.accept(AgresticBlocks.FLUID_BARREL.toStack());
        ///consumer.accept(AgresticBlocks.UNFIRED_DRYING_BASIN.stack());
        ///consumer.accept(AgresticBlocks.STAKE.stack());
        ///consumer.accept(AgresticBlocks.ROPE.stack());
        //Seeds
        consumer.accept(AgresticItems.CHILLI_PEPPER_SEEDS.toStack());
        ///consumer.accept(AgresticItems.TOMATO_SEEDS.stack());
        ///consumer.accept(AgresticItems.GRAPE_SEEDS.stack());
        consumer.accept(AgresticBlocks.APPLE_SEEDS.toStack());
        //Crops
        consumer.accept(AgresticItems.OLIVES.toStack());
        consumer.accept(AgresticItems.IRONBERRIES.toStack());
        consumer.accept(AgresticItems.GRAPES.toStack());
        consumer.accept(AgresticItems.TOMATO.toStack());
        consumer.accept(AgresticItems.CHILLI_PEPPER.toStack());
        consumer.accept(AgresticItems.GHOST_PEPPER.toStack());
        //Ingredients
        consumer.accept(AgresticItems.TALLOW.toStack());
        consumer.accept(AgresticItems.GOLD_DUST.toStack());
        consumer.accept(AgresticItems.TINY_GOLD_DUST.toStack());
        consumer.accept(AgresticItems.IRON_DUST.toStack());
        consumer.accept(AgresticItems.TINY_IRON_DUST.toStack());
        ///consumer.accept(AgresticItems.TINY_GLOWSTONE_DUST.stack());
        //Drinks
        consumer.accept(AgresticItems.IRONBERRY_JUICE_BOTTLE.toStack());
        consumer.accept(AgresticItems.VANTA_OIL_BOTTLE.toStack());
        consumer.accept(AgresticItems.ALE_WORT_BOTTLE.toStack());
        consumer.accept(AgresticItems.OLIVE_OIL_BOTTLE.toStack());
        consumer.accept(AgresticItems.GOLDEN_APPLE_JUICE_BOTTLE.toStack());
        consumer.accept(AgresticItems.APPLE_JUICE_BOTTLE.toStack());
        consumer.accept(AgresticItems.SWEET_BERRY_JUICE_BOTTLE.toStack());
        consumer.accept(AgresticItems.GRAPE_JUICE_BOTTLE.toStack());
        //Buckets
        consumer.accept(AgresticFluids.IRONBERRY_JUICE.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.VANTA_OIL.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.ALE_WORT.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.OLIVE_OIL.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.GOLDEN_APPLE_JUICE.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.APPLE_JUICE.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.SWEET_BERRY_JUICE.getBucket().getDefaultInstance());
        consumer.accept(AgresticFluids.GRAPE_JUICE.getBucket().getDefaultInstance());
        consumer.accept(AgresticBlocks.BREWING_BARREL.toStack());
        generateBooze(output, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY);
    }

    private static void popDecoration(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        Consumer<ItemStack> consumer = output::accept;
        for (AgresticBlocks.Woodset woodset : AgresticBlocks.WOODSETS) {
            consumer.accept(woodset.planks().toStack());
            consumer.accept(woodset.stairs().toStack());
            consumer.accept(woodset.slab().toStack());
            if (CompatManager.NOMANSLAND.isLoaded()) {
                consumer.accept(NoMansLandIntegration.trimmedPlanks(woodset));
            }
            consumer.accept(woodset.fence().toStack());
            consumer.accept(woodset.fenceGate().toStack());
            consumer.accept(woodset.door().toStack());
            consumer.accept(woodset.trapdoor().toStack());
            if (CompatManager.NOMANSLAND.isLoaded()) {
                consumer.accept(NoMansLandIntegration.bookshelf(woodset));
            }
            consumer.accept(woodset.pressurePlate().toStack());
            consumer.accept(woodset.button().toStack());
        }
        consumer.accept(AgresticBlocks.OLIVE.button().toStack());
        consumer.accept(AgresticItems.OLIVE_SIGN.toStack());
        consumer.accept(AgresticItems.OLIVE_HANGING_SIGN.toStack());
        consumer.accept(AgresticItems.OLIVE_BOAT.toStack());
        consumer.accept(AgresticItems.OLIVE_CHEST_BOAT.toStack());
        consumer.accept(AgresticBlocks.IRONWOOD.button().toStack());
        consumer.accept(AgresticItems.IRONWOOD_SIGN.toStack());
        consumer.accept(AgresticItems.IRONWOOD_HANGING_SIGN.toStack());
        consumer.accept(AgresticItems.IRONWOOD_BOAT.toStack());
        consumer.accept(AgresticItems.IRONWOOD_CHEST_BOAT.toStack());
    }

    private static void popAlchemy(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        Consumer<ItemStack> consumer = output::accept;
        consumer.accept(AgresticBlocks.ALOE_VERA.toStack());
        consumer.accept(AgresticBlocks.BLOOD_ORCHID.toStack());
        consumer.accept(AgresticBlocks.CHAMOMILE.toStack());
        consumer.accept(AgresticItems.CLOUDSBLUFF.toStack());
        consumer.accept(AgresticBlocks.COHOSH.toStack());
        consumer.accept(AgresticBlocks.HORSETAIL.toStack());
        consumer.accept(AgresticBlocks.VANTA_LILY.toStack());
        consumer.accept(AgresticBlocks.WIND_THISTLE.toStack());
        consumer.accept(AgresticItems.CORE_ROOT.toStack());
        consumer.accept(AgresticItems.GINSENG.toStack());
        consumer.accept(AgresticItems.MARSH_MALLOW.toStack());
        consumer.accept(AgresticBlocks.MOONCAP.toStack());
        consumer.accept(AgresticBlocks.DEATHSTALK.toStack());
        consumer.accept(AgresticBlocks.BASIC_CONDENSER.toStack());
        consumer.accept(AgresticBlocks.BASIC_RETORT.toStack());
        consumer.accept(AgresticBlocks.ADVANCED_CONDENSER.toStack());
        consumer.accept(AgresticBlocks.ADVANCED_RETORT.toStack());
        ElixirItem.getElixirs().forEach(consumer);
    }

    private static void generateBooze(CreativeModeTab.Output output, CreativeModeTab.TabVisibility tabVisibility) {
        Set<ItemStack> set = ItemStackLinkedSet.createTypeAndComponentsSet();
        var ironWine = new ItemStack(AgresticItems.IRON_WINE_BOTTLE.asItem());
        ironWine.set(AgresticDataComponents.QUALITY, 0.75f);
        var ale = new ItemStack(AgresticItems.ALE_BOTTLE.asItem());
        ale.set(AgresticDataComponents.QUALITY, 0.75f);
        var cider = new ItemStack(AgresticItems.CIDER_BOTTLE.asItem());
        cider.set(AgresticDataComponents.QUALITY, 0.75f);
        var mead = new ItemStack(AgresticItems.MEAD_BOTTLE.asItem());
        mead.set(AgresticDataComponents.QUALITY, 0.75f);
        var ambrosia = new ItemStack(AgresticItems.AMBROSIA_BOTTLE.asItem());
        ambrosia.set(AgresticDataComponents.QUALITY, 0.75f);
        var sweetBerryWine = new ItemStack(AgresticItems.SWEET_BERRY_WINE_BOTTLE.asItem());
        sweetBerryWine.set(AgresticDataComponents.QUALITY, 0.75f);
        var wine = new ItemStack(AgresticItems.WINE_BOTTLE.asItem());
        wine.set(AgresticDataComponents.QUALITY, 0.75f);
        set.add(ironWine);
        set.add(ale);
        set.add(cider);
        set.add(mead);
        set.add(ambrosia);
        set.add(sweetBerryWine);
        set.add(wine);
        output.acceptAll(set, tabVisibility);
    }

    public static DeferredHolder<CreativeModeTab, CreativeModeTab> registerTab(String name, Supplier<ItemLike> icon, BiConsumer<CreativeModeTab.ItemDisplayParameters, CreativeModeTab.Output> displayItems, Consumer<CreativeModeTab.Builder> additionalProperties) {
        return TABS.register(name, (id) -> {
            CreativeModeTab.Builder builder = CreativeModeTab.builder();
            CreativeModeTab.Builder var10000 = builder.title(Component.translatable(id.toLanguageKey("itemGroup"))).icon(() -> new ItemStack(icon.get()));
            Objects.requireNonNull(displayItems);
            var10000.displayItems(displayItems::accept);
            additionalProperties.accept(builder);
            return builder.build();
        });
    }
}
