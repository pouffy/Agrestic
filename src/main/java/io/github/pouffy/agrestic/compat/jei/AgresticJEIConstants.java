/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.compat.jei;

import io.github.pouffy.agrestic.AgresticConfig;
import io.github.pouffy.agrestic.client.AgresticSprites;
import io.github.pouffy.agrestic.common.recipe.*;
import io.github.pouffy.agrestic.core.item.OliveOiled;
import io.github.pouffy.agrestic.core.item.VantaOiled;
import io.github.pouffy.agrestic.init.AgresticDataComponents;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticRecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.ICraftingGridHelper;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.extensions.vanilla.crafting.ICraftingCategoryExtension;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AgresticJEIConstants {

    public static final RecipeType<RecipeHolder<CrushingTubRecipe>> CRUSHING_TUB = RecipeType.createFromVanilla(AgresticRecipeTypes.CRUSHING_TUB.get());
    public static final RecipeType<RecipeHolder<EvaporatingBasinRecipe>> EVAPORATING_BASIN = RecipeType.createFromVanilla(AgresticRecipeTypes.EVAPORATING_BASIN.get());
    public static final RecipeType<RecipeHolder<BrewingBarrelRecipe>> BREWING_BARREL = RecipeType.createFromVanilla(AgresticRecipeTypes.BREWING_BARREL.get());
    public static final RecipeType<RecipeHolder<BasicCondensingRecipe>> CONDENSING = RecipeType.createFromVanilla(AgresticRecipeTypes.CONDENSING.get());
    public static final RecipeType<RecipeHolder<AdvancedCondensingRecipe>> ADVANCED_CONDENSING = RecipeType.createFromVanilla(AgresticRecipeTypes.ADVANCED_CONDENSING.get());

    public static IDrawable asDrawable(AgresticSprites sprite) {
        return new IDrawable() {
            @Override
            public int getWidth() {
                return sprite.width;
            }

            @Override
            public int getHeight() {
                return sprite.height;
            }

            @Override
            public void draw(GuiGraphics graphics, int xOffset, int yOffset) {
                sprite.blit(graphics, xOffset, yOffset);
            }
        };
    }

    public static String formatTime(int ticks) {
        double seconds = ticks / 20.0;

        if (seconds < 60) {
            // Less than 1 minute = show seconds
            if (seconds == (int) seconds) {
                return String.format("%ds", (int) seconds);
            } else {
                return String.format("%.1fs", seconds);
            }
        } else {
            // 1 minute or more = show minutes and seconds
            int minutes = (int) (seconds / 60);
            int remainingSeconds = (int) (seconds % 60);
            if (remainingSeconds == 0) {
                return String.format("%dm", minutes);

            } else {
                return String.format("%dm %ds", minutes, remainingSeconds);
            }
        }
    }

    public static ICraftingCategoryExtension<OliveOilingRecipe> oliveOiling() {
        return new ICraftingCategoryExtension<>() {
            @Override
            public void setRecipe(RecipeHolder<OliveOilingRecipe> recipeHolder, IRecipeLayoutBuilder builder, ICraftingGridHelper craftingGridHelper, IFocusGroup focuses) {
                if (!AgresticConfig.COMMON.RECIPES.get("olive_oiling").getAsBoolean()) {
                    ItemStack notifier = Items.BARRIER.getDefaultInstance();
                    notifier.set(DataComponents.ITEM_NAME, Component.translatable("agrestic.recipe_disabled.config"));
                    craftingGridHelper.createAndSetInputs(builder, VanillaTypes.ITEM_STACK, List.of(List.of(notifier)), 0, 0);
                    craftingGridHelper.createAndSetOutputs(builder, VanillaTypes.ITEM_STACK, List.of(notifier));
                    return;
                }
                List<ItemStack> validFoods = getValidFoods();
                if (validFoods.isEmpty()) return;

                List<ItemStack> foods = new ArrayList<>();
                List<ItemStack> outPuts = new ArrayList<>();

                List<IFocus<?>> allFocuses = focuses.getAllFocuses();

                boolean foundSpecificFocus = false;

                for (ItemStack food : validFoods) {
                    ItemStack oiled = food.copy();
                    oiled.set(AgresticDataComponents.OLIVE_OILED, new OliveOiled());

                    for (IFocus<?> focus : allFocuses) {
                        ITypedIngredient<?> typedIngredient = focus.getTypedValue();

                        if (typedIngredient.getType() == VanillaTypes.ITEM_STACK) {
                            ItemStack stack = (ItemStack) typedIngredient.getIngredient();

                            if (areStacksEqual(stack, food)) {
                                foods.clear();
                                foods.add(food);
                                outPuts.clear();
                                outPuts.add(oiled);
                                foundSpecificFocus = true;
                                break;
                            }

                            if (areStacksEqual(stack, oiled)) {
                                foods.clear();
                                foods.add(food);
                                outPuts.clear();
                                outPuts.add(oiled);
                                foundSpecificFocus = true;
                                break;
                            }
                        }
                    }

                    if (foundSpecificFocus) {
                        break;
                    }

                    foods.add(food);
                    outPuts.add(oiled);
                }

                List<List<ItemStack>> inputs = new ArrayList<>();
                inputs.add(foods);
                inputs.add(List.of(AgresticItems.OLIVE_OIL_BOTTLE.toStack()));

                craftingGridHelper.createAndSetInputs(builder, VanillaTypes.ITEM_STACK, inputs, 0, 0);
                craftingGridHelper.createAndSetOutputs(builder, VanillaTypes.ITEM_STACK, outPuts);
            }

            private boolean areStacksEqual(ItemStack stack1, ItemStack stack2) {
                if (!stack1.is(stack2.getItem())) {
                    return false;
                }
                return stack1.getComponents().equals(stack2.getComponents());
            }

            private List<ItemStack> getValidFoods() {
                return BuiltInRegistries.ITEM.stream()
                        .filter(item -> OliveOilingRecipe.isValidFood(new ItemStack(item)))
                        .map(ItemStack::new)
                        .collect(Collectors.toList());
            }
        };
    }

    public static ICraftingCategoryExtension<VantaOilingRecipe> vantaOiling() {
        return new ICraftingCategoryExtension<>() {
            @Override
            public void setRecipe(RecipeHolder<VantaOilingRecipe> recipeHolder, IRecipeLayoutBuilder builder, ICraftingGridHelper craftingGridHelper, IFocusGroup focuses) {
                if (!AgresticConfig.COMMON.RECIPES.get("vanta_oiling").getAsBoolean()) {
                    ItemStack notifier = Items.BARRIER.getDefaultInstance();
                    notifier.set(DataComponents.ITEM_NAME, Component.translatable("agrestic.recipe_disabled.config"));
                    craftingGridHelper.createAndSetInputs(builder, VanillaTypes.ITEM_STACK, List.of(List.of(notifier)), 0, 0);
                    craftingGridHelper.createAndSetOutputs(builder, VanillaTypes.ITEM_STACK, List.of(notifier));
                    return;
                }
                List<ItemStack> validWeapons = getValidWeapons();
                if (validWeapons.isEmpty()) return;

                List<ItemStack> weapons = new ArrayList<>();
                List<ItemStack> outPuts = new ArrayList<>();

                List<IFocus<?>> allFocuses = focuses.getAllFocuses();

                boolean foundSpecificFocus = false;

                for (ItemStack weapon : validWeapons) {
                    ItemStack oiled = weapon.copy();
                    oiled.set(AgresticDataComponents.VANTA_OILED, new VantaOiled(Optional.empty()));
                    for (IFocus<?> focus : allFocuses) {
                        ITypedIngredient<?> typedIngredient = focus.getTypedValue();
                        if (typedIngredient.getType() == VanillaTypes.ITEM_STACK) {
                            ItemStack stack = (ItemStack) typedIngredient.getIngredient();
                            if (areStacksEqual(stack, weapon)) {
                                weapons.clear();
                                weapons.add(weapon);
                                outPuts.clear();
                                outPuts.add(oiled);
                                foundSpecificFocus = true;
                                break;
                            }
                            if (areStacksEqual(stack, oiled)) {
                                weapons.clear();
                                weapons.add(weapon);
                                outPuts.clear();
                                outPuts.add(oiled);
                                foundSpecificFocus = true;
                                break;
                            }
                        }
                    }
                    if (foundSpecificFocus) {
                        break;
                    }
                    weapons.add(weapon);
                    outPuts.add(oiled);
                }

                List<List<ItemStack>> inputs = new ArrayList<>();
                inputs.add(weapons);
                inputs.add(List.of(AgresticItems.VANTA_OIL_BOTTLE.toStack()));
                inputs.add(getValidPotions());

                craftingGridHelper.createAndSetInputs(builder, VanillaTypes.ITEM_STACK, inputs, 2, 2);
                craftingGridHelper.createAndSetOutputs(builder, VanillaTypes.ITEM_STACK, outPuts);
            }

            private boolean areStacksEqual(ItemStack stack1, ItemStack stack2) {
                if (!stack1.is(stack2.getItem())) {
                    return false;
                }
                return stack1.getComponents().equals(stack2.getComponents());
            }

            private List<ItemStack> getValidWeapons() {
                return BuiltInRegistries.ITEM.stream()
                        .filter(item -> VantaOilingRecipe.isOilable(new ItemStack(item)))
                        .map(ItemStack::new)
                        .collect(Collectors.toList());
            }

            private List<ItemStack> getValidPotions() {
                return BuiltInRegistries.ITEM.stream()
                        .filter(item -> new ItemStack(item).is(Tags.Items.POTION_BOTTLE))
                        .map(ItemStack::new)
                        .peek(stack -> stack.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), Optional.of(0xff4f1788), List.of())))
                        .collect(Collectors.toList());
            }
        };
    }
}
