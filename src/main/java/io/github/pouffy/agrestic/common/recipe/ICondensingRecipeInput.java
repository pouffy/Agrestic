/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.neoforged.neoforge.fluids.FluidStack;

public interface ICondensingRecipeInput extends RecipeInput {

    FluidStack getFluid();

    ItemStack getContainer();

    default ItemStack getModifier() {
        return ItemStack.EMPTY;
    }
}
