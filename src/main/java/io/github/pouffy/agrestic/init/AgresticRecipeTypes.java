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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AgresticRecipeTypes {
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, Agrestic.MODID);

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<CrushingTubRecipe>> CRUSHING_TUB = TYPES.register("crushing_tub", () -> registerRecipeType("crushing_tub"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<EvaporatingBasinRecipe>> EVAPORATING_BASIN = TYPES.register("evaporating_basin", () -> registerRecipeType("evaporating_basin"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<BrewingBarrelRecipe>> BREWING_BARREL = TYPES.register("brewing_barrel", () -> registerRecipeType("brewing_barrel"));

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<BasicCondensingRecipe>> CONDENSING = TYPES.register("condensing", () -> registerRecipeType("condensing"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<AdvancedCondensingRecipe>> ADVANCED_CONDENSING = TYPES.register("advanced_condensing", () -> registerRecipeType("advanced_condensing"));

    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<CraftingRecipe>> OLIVE_OILING = TYPES.register("olive_oiling", () -> registerRecipeType("olive_oiling"));
    public static final DeferredHolder<RecipeType<?>, SimpleRecipeType<CraftingRecipe>> VANTA_OILING = TYPES.register("vanta_oiling", () -> registerRecipeType("vanta_oiling"));

    public static void init(IEventBus modEventBus) {
        TYPES.register(modEventBus);
        Serializers.init(modEventBus);
    }

    public static <T extends Recipe<?>> SimpleRecipeType<T> registerRecipeType(final String identifier) {
        return new SimpleRecipeType<>(Agrestic.location(identifier));
    }

    public static class Serializers {
        public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Agrestic.MODID);

        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<CrushingTubRecipe>> CRUSHING_TUB = SERIALIZERS.register("crushing_tub", () -> new SimpleRecipeSerializer<>(CrushingTubRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<EvaporatingBasinRecipe>> EVAPORATING_BASIN = SERIALIZERS.register("evaporating_basin", () -> new SimpleRecipeSerializer<>(EvaporatingBasinRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<BrewingBarrelRecipe>> BREWING_BARREL = SERIALIZERS.register("brewing_barrel", () -> new SimpleRecipeSerializer<>(BrewingBarrelRecipe.CODEC));

        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<BasicCondensingRecipe>> CONDENSING = SERIALIZERS.register("condensing", () -> new SimpleRecipeSerializer<>(BasicCondensingRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<AdvancedCondensingRecipe>> ADVANCED_CONDENSING = SERIALIZERS.register("advanced_condensing", () -> new SimpleRecipeSerializer<>(AdvancedCondensingRecipe.CODEC));
        // Crafting sub-types
        public static final DeferredHolder<RecipeSerializer<?>, SimpleRecipeSerializer<ShapelessNoReturnRecipe>> SHAPELESS_NO_RETURN = SERIALIZERS.register("shapeless_no_return", () -> new SimpleRecipeSerializer<>(ShapelessNoReturnRecipe.CODEC));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<OliveOilingRecipe>> OLIVE_OILING = SERIALIZERS.register("olive_oiling", () -> new SimpleCraftingRecipeSerializer<>(OliveOilingRecipe::new));
        public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<VantaOilingRecipe>> VANTA_OILING = SERIALIZERS.register("vanta_oiling", () -> new SimpleCraftingRecipeSerializer<>(VantaOilingRecipe::new));

        public static void init(IEventBus modEventBus) {
            SERIALIZERS.register(modEventBus);
        }
    }
}
