/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.recipe;

import lombok.Getter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.List;
import java.util.Optional;

//TODO: Result Transformers. Simple ways to add extra stuff to the result item without really big text blocks in json.
public abstract class AbstractCondensingRecipe<T extends ICondensingRecipeInput> implements Recipe<T> {

    @Getter
    protected SizedFluidIngredient base;
    protected List<Ingredient> ingredients;
    @Getter
    protected Optional<Ingredient> container;

    @Getter
    protected int time;
    @Getter
    public final ItemStack output;

    protected AbstractCondensingRecipe(ItemStack output) {
        this.output = output;
    }

    public AbstractCondensingRecipe(SizedFluidIngredient base, List<Ingredient> ingredients, Optional<Ingredient> container, ItemStack output, int time) {
        this.base = base;
        this.ingredients = ingredients;
        this.container = container;
        this.output = output;
        this.time = time;
    }

    @Override
    public boolean matches(T input, Level level) {
        FluidStack in = input.getFluid();
        boolean items = false;
        if (!matchModifier(input, level)) return false;
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).test(input.getItem(i))) {
                items = true;
            } else {
                items = false;
                break;
            }
        }
        boolean c = container.isEmpty();
        if (container.isPresent()) {
            c = container.get().test(input.getContainer());
        }
        return items && base.test(in) && c;
    }

    public boolean matchModifier(T input, Level level) {
        return true;
    }

    @Override
    public ItemStack assemble(T input, HolderLookup.Provider provider) {
        return getResultItem(provider).copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.copyOf(ingredients);
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output;
    }
}
