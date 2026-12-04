/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.recipe.*;
import io.github.pouffy.agrestic.core.recipe.ShapelessNoReturnRecipe;
import io.github.pouffy.agrestic.core.recipe.SimpleRecipeSerializer;
import io.github.pouffy.agrestic.core.recipe.SimpleRecipeType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AgresticRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> HELPER = Agrestic.getRegistryHelper().createRegister(Registries.RECIPE_TYPE);

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<CrushingTubRecipe>> CRUSHING_TUB = HELPER.register("crushing_tub", () -> registerRecipeType("crushing_tub"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<EvaporatingBasinRecipe>> EVAPORATING_BASIN = HELPER.register("evaporating_basin", () -> registerRecipeType("evaporating_basin"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<BrewingBarrelRecipe>> BREWING_BARREL = HELPER.register("brewing_barrel", () -> registerRecipeType("brewing_barrel"));

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<BasicCondensingRecipe>> CONDENSING = HELPER.register("condensing", () -> registerRecipeType("condensing"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<AdvancedCondensingRecipe>> ADVANCED_CONDENSING = HELPER.register("advanced_condensing", () -> registerRecipeType("advanced_condensing"));

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<CraftingRecipe>> OLIVE_OILING = HELPER.register("olive_oiling", () -> registerRecipeType("olive_oiling"));

    public static void staticInit() {
        Serializers.staticInit();
    }

    public static <T extends Recipe<?>> SimpleRecipeType<T> registerRecipeType(final String identifier) {
        return new SimpleRecipeType<>(Agrestic.location(identifier));
    }

    public static class Serializers {
        public static final DeferredRegister<RecipeSerializer<?>> HELPER = Agrestic.getRegistryHelper().createRegister(Registries.RECIPE_SERIALIZER);

        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<CrushingTubRecipe>> CRUSHING_TUB = HELPER.register("crushing_tub", () -> new SimpleRecipeSerializer<>(CrushingTubRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<EvaporatingBasinRecipe>> EVAPORATING_BASIN = HELPER.register("evaporating_basin", () -> new SimpleRecipeSerializer<>(EvaporatingBasinRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<BrewingBarrelRecipe>> BREWING_BARREL = HELPER.register("brewing_barrel", () -> new SimpleRecipeSerializer<>(BrewingBarrelRecipe.CODEC));

        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<BasicCondensingRecipe>> CONDENSING = HELPER.register("condensing", () -> new SimpleRecipeSerializer<>(BasicCondensingRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<AdvancedCondensingRecipe>> ADVANCED_CONDENSING = HELPER.register("advanced_condensing", () -> new SimpleRecipeSerializer<>(AdvancedCondensingRecipe.CODEC));
        // Crafting sub-types
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<ShapelessNoReturnRecipe>> SHAPELESS_NO_RETURN = HELPER.register("shapeless_no_return", () -> new SimpleRecipeSerializer<>(ShapelessNoReturnRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<OliveOilingRecipe>> OLIVE_OILING = HELPER.register("olive_oiling", () -> new SimpleCraftingRecipeSerializer<>(OliveOilingRecipe::new));

        public static void staticInit() {}
    }
}
