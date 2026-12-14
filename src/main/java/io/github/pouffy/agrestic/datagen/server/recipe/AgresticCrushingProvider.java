/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.recipe;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.compat.nomansland.NoMansLandIntegration;
import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.core.recipe.RollableResult;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.AgresticRecipeProvider;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.CrushingTubRecipeBuilder;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticFluids;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.fluids.FluidStack;
import slimeknights.mantle.fluid.MantleFluids;

import java.util.concurrent.CompletableFuture;

public class AgresticCrushingProvider extends AgresticRecipeProvider {
    public AgresticCrushingProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected String type() {
        return "Tub Crushing";
    }

    protected void buildRecipes(RecipeOutput output) {
        recipe(new FluidStack(AgresticFluids.OLIVE_OIL.get(), 250), Ingredient.of(AgresticItems.OLIVES), output, "olives");
        recipe(new FluidStack(AgresticFluids.IRONBERRY_JUICE.get(), 250), Ingredient.of(AgresticItems.IRONBERRIES), output, "ironberries");
        recipe(new FluidStack(Fluids.WATER, 250), Ingredient.of(Items.SUGAR_CANE), new RollableResult(new ItemStack(Items.SUGAR, 2), 1), output, "sugar_cane");
        recipe(new FluidStack(AgresticFluids.SWEET_BERRY_JUICE.get(), 250), Ingredient.of(Items.SWEET_BERRIES), output, "sweet_berries");
        recipe(new FluidStack(AgresticFluids.GRAPE_JUICE.get(), 250), Ingredient.of(AgresticItems.GRAPES), output, "grapes");
        recipe(new FluidStack(AgresticFluids.APPLE_JUICE.get(), 250), Ingredient.of(Items.APPLE), new RollableResult(new ItemStack(AgresticBlocks.APPLE_SEEDS), 0.5f), output, "apple");
        recipe(new FluidStack(MantleFluids.honey.getStill(), 250), Ingredient.of(Items.HONEYCOMB), output, "honeycomb");
        recipe(new FluidStack(AgresticFluids.GOLDEN_APPLE_JUICE.get(), 100), Ingredient.of(Items.GOLDEN_APPLE), new RollableResult(new ItemStack(AgresticBlocks.APPLE_SEEDS), 0.75f), output, "golden_apple");
        recipe(new FluidStack(AgresticFluids.VANTA_OIL.get(), 250), Ingredient.of(AgresticBlocks.VANTA_LILY), output, "vanta_lily");
        if (CompatManager.NOMANSLAND.isLoaded()) {
            new CrushingTubRecipeBuilder(Ingredient.of(NoMansLandIntegration.MAPLE_LOGS), new FluidStack(NoMansLandIntegration.MAPLE_SYRUP.get(), 50))
                    .save(output.withConditions(CompatManager.NOMANSLAND.condition()), Agrestic.location("crushing_tub/nomansland/maple_logs"));
        }
    }

    public void recipe(FluidStack output, Ingredient ingredient, RecipeOutput recipeOutput, String path) {
        recipe(output, ingredient, RollableResult.EMPTY, recipeOutput, path);
    }

    public void recipe(FluidStack output, Ingredient ingredient, RollableResult byproduct, RecipeOutput recipeOutput, String path) {
        var builder = new CrushingTubRecipeBuilder(ingredient, output);
        if (byproduct != RollableResult.EMPTY) builder.byproduct(byproduct);
        builder.save(recipeOutput, Agrestic.location("crushing_tub/").withSuffix(path));
    }
}
