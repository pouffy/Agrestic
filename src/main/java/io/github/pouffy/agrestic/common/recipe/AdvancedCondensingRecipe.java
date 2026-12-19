/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.pouffy.agrestic.init.AgresticRecipeTypes;
import lombok.Getter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.List;
import java.util.Optional;

public class AdvancedCondensingRecipe extends AbstractCondensingRecipe<AdvancedCondensingRecipeInput> {

    @Getter
    protected Optional<Ingredient> modifier;

    public AdvancedCondensingRecipe(SizedFluidIngredient base, List<Ingredient> ingredients, Optional<Ingredient> container, Optional<Ingredient> modifier, ItemStack output, int time) {
        super(base, ingredients, container, output, time);
        this.modifier = modifier;
    }

    public static final MapCodec<AdvancedCondensingRecipe> CODEC = RecordCodecBuilder.mapCodec((obj) -> obj.group(
            SizedFluidIngredient.FLAT_CODEC.fieldOf("base").forGetter((recipe) -> recipe.base),
            Ingredient.LIST_CODEC_NONEMPTY.fieldOf("ingredients").forGetter((recipe) -> recipe.ingredients),
            Ingredient.CODEC_NONEMPTY.optionalFieldOf("container").forGetter((recipe) -> recipe.container),
            Ingredient.CODEC_NONEMPTY.optionalFieldOf("modifier").forGetter((recipe) -> recipe.modifier),
            ItemStack.CODEC.fieldOf("output").forGetter((recipe) -> recipe.output),
            ExtraCodecs.POSITIVE_INT.fieldOf("time").forGetter((recipe) -> recipe.time)
    ).apply(obj, AdvancedCondensingRecipe::new));

    @Override
    public boolean matchModifier(AdvancedCondensingRecipeInput input, Level level) {
        return this.modifier.map(ingredient -> ingredient.test(input.modifier())).orElse(true);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AgresticRecipeTypes.Serializers.ADVANCED_CONDENSING.get();
    }

    @Override
    public RecipeType<?> getType() {
        return AgresticRecipeTypes.ADVANCED_CONDENSING.get();
    }
}
