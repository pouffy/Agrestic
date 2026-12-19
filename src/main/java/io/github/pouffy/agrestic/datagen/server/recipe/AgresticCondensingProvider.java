/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.recipe;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.item.ElixirItem;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.AdvancedCondensingRecipeBuilder;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.AgresticRecipeProvider;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.CondensingRecipeBuilder;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import io.github.pouffy.agrestic.init.AgresticEffects;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticPotions;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class AgresticCondensingProvider extends AgresticRecipeProvider {
    public AgresticCondensingProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected String type() {
        return "Condensing";
    }

    protected void buildRecipes(RecipeOutput output) {
        condense(ElixirItem.withPotion(Potions.HEALING), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.CHAMOMILE), Ingredient.of(Items.BEEF), 400, output, "instant_health");
        condense(ElixirItem.withPotion(Potions.STRONG_HEALING), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticBlocks.CHAMOMILE), Ingredient.of(Items.BEEF)), 400, output, "instant_health_amplified");

        condense(ElixirItem.withPotion(Potions.REGENERATION), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.COHOSH), Ingredient.of(Items.HONEYCOMB), 400, output, "regeneration");
        condense(ElixirItem.withPotion(Potions.LONG_REGENERATION), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.COHOSH), Ingredient.of(Items.HONEYCOMB)), 400, output, "regeneration_lengthened");
        condense(ElixirItem.withPotion(Potions.STRONG_REGENERATION), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticBlocks.COHOSH), Ingredient.of(Items.HONEYCOMB)), 400, output, "regeneration_amplified");

        condense(ElixirItem.withPotion(AgresticPotions.DECAY.get()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.DEATHSTALK), new BlockTagIngredient(BlockTags.WITHER_SUMMON_BASE_BLOCKS).toVanilla(), 400, output, "wither");
        condense(ElixirItem.withPotion(AgresticPotions.DECAY.getLong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.DEATHSTALK), new BlockTagIngredient(BlockTags.WITHER_SUMMON_BASE_BLOCKS).toVanilla()), 400, output, "wither_lengthened");
        condense(ElixirItem.withPotion(AgresticPotions.DECAY.getStrong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticBlocks.DEATHSTALK), new BlockTagIngredient(BlockTags.WITHER_SUMMON_BASE_BLOCKS).toVanilla()), 400, output, "wither_amplified");

        condense(ElixirItem.withPotion(Potions.NIGHT_VISION), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.MOONCAP), Ingredient.of(Items.SPIDER_EYE), 400, output, "night_vision");
        condense(ElixirItem.withPotion(Potions.LONG_NIGHT_VISION), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.MOONCAP), Ingredient.of(Items.SPIDER_EYE)), 400, output, "night_vision_lengthened");

        condense(ElixirItem.withPotion(Potions.SWIFTNESS), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.WIND_THISTLE), Ingredient.of(Items.SUGAR), 400, output, "speed");
        condense(ElixirItem.withPotion(Potions.LONG_SWIFTNESS), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.WIND_THISTLE), Ingredient.of(Items.SUGAR)), 400, output, "speed_lengthened");
        condense(ElixirItem.withPotion(Potions.STRONG_SWIFTNESS), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticBlocks.WIND_THISTLE), Ingredient.of(Items.SUGAR)), 400, output, "speed_amplified");

        condense(ElixirItem.withPotion(Potions.FIRE_RESISTANCE), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticBlocks.ALOE_VERA), Ingredient.of(Tags.Items.BRICKS_NORMAL), Ingredient.of(ItemTags.COALS)), 400, output, "fire_resistance");
        condense(ElixirItem.withPotion(Potions.LONG_FIRE_RESISTANCE), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.ALOE_VERA), Ingredient.of(Tags.Items.BRICKS_NORMAL), Ingredient.of(ItemTags.COALS)), 400, output, "fire_resistance_lengthened");

        condense(ElixirItem.withPotion(AgresticPotions.VIGOR.get()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticBlocks.BLOOD_ORCHID), Ingredient.of(Items.ROTTEN_FLESH), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "health_boost");
        condense(ElixirItem.withPotion(AgresticPotions.VIGOR.getLong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticBlocks.BLOOD_ORCHID), Ingredient.of(Items.ROTTEN_FLESH), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "health_boost_lengthened");
        condense(ElixirItem.withPotion(AgresticPotions.VIGOR.getStrong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticBlocks.BLOOD_ORCHID), Ingredient.of(Items.ROTTEN_FLESH), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "health_boost_amplified");

        condense(ElixirItem.withPotion(AgresticPotions.HASTE.get()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticItems.CORE_ROOT), Ingredient.of(Tags.Items.NUGGETS_IRON), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "haste");
        condense(ElixirItem.withPotion(AgresticPotions.HASTE.getLong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticItems.CORE_ROOT), Ingredient.of(Tags.Items.NUGGETS_IRON), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "haste_lengthened");
        condense(ElixirItem.withPotion(AgresticPotions.HASTE.getStrong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticItems.CORE_ROOT), Ingredient.of(Tags.Items.NUGGETS_IRON), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "haste_amplified");

        condense(ElixirItem.withPotion(Potions.STRENGTH), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticItems.GINSENG), Ingredient.of(Tags.Items.BONES), Ingredient.of(Tags.Items.GUNPOWDERS)), 400, output, "strength");
        condense(ElixirItem.withPotion(Potions.LONG_STRENGTH), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticItems.GINSENG), Ingredient.of(Tags.Items.BONES), Ingredient.of(Tags.Items.GUNPOWDERS)), 400, output, "strength_lengthened");
        condense(ElixirItem.withPotion(Potions.STRONG_STRENGTH), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticItems.GINSENG), Ingredient.of(Tags.Items.BONES), Ingredient.of(Tags.Items.GUNPOWDERS)), 400, output, "strength_amplified");

        condense(ElixirItem.withPotion(AgresticPotions.IRONSKIN.get()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticItems.IRONBERRIES), Ingredient.of(Tags.Items.LEATHERS), Ingredient.of(Items.CLAY_BALL)), 400, output, "ironskin");
        condense(ElixirItem.withPotion(AgresticPotions.IRONSKIN.getLong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticItems.IRONBERRIES), Ingredient.of(Tags.Items.LEATHERS), Ingredient.of(Items.CLAY_BALL)), 400, output, "ironskin_lengthened");
        condense(ElixirItem.withPotion(AgresticPotions.IRONSKIN.getStrong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticItems.MARSH_MALLOW), List.of(Ingredient.of(AgresticItems.IRONBERRIES), Ingredient.of(Tags.Items.LEATHERS), Ingredient.of(Items.CLAY_BALL)), 400, output, "ironskin_amplified");

        condense(ElixirItem.withPotion(Potions.SLOW_FALLING), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticItems.CLOUDSBLUFF), Ingredient.of(Tags.Items.FEATHERS), Ingredient.of(Items.PAPER)), 400, output, "slow_falling");
        condense(ElixirItem.withPotion(Potions.LONG_SLOW_FALLING), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticItems.CLOUDSBLUFF), Ingredient.of(Tags.Items.FEATHERS), Ingredient.of(Items.PAPER)), 400, output, "slow_falling_lengthened");

        condense(ElixirItem.withPotion(AgresticPotions.BLAZING_TRAIL.get()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), null, List.of(Ingredient.of(AgresticItems.CHILLI_PEPPER), Ingredient.of(Items.BLAZE_POWDER), Ingredient.of(Items.NETHERRACK)), 400, output, "blazing_trail");
        condense(ElixirItem.withPotion(AgresticPotions.BLAZING_TRAIL.getLong()), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(AgresticBlocks.HORSETAIL), List.of(Ingredient.of(AgresticItems.CHILLI_PEPPER), Ingredient.of(Items.BLAZE_POWDER), Ingredient.of(Items.NETHERRACK)), 400, output, "blazing_trail_lengthened");
    }

    public void condense(ItemStack result, SizedFluidIngredient base, Ingredient first, @Nullable Ingredient second, int time, RecipeOutput recipeOutput, String path) {
        var builder = new CondensingRecipeBuilder(base, result).time(time).require(first).container(Ingredient.of(Items.GLASS_BOTTLE));
        if (second != null)
            builder.require(second);
        builder.save(recipeOutput, Agrestic.location("basic_condensing/").withSuffix(path));
    }

    public void condense(ItemStack result, SizedFluidIngredient base, @Nullable Ingredient modifier, List<Ingredient> inputs, int time, RecipeOutput recipeOutput, String path) {
        var builder = new AdvancedCondensingRecipeBuilder(base, result).time(time);
        for (Ingredient ingredient : inputs) {
            builder.require(ingredient);
        }
        if (modifier != null) {
            builder.modifier(modifier);
        }
        builder.container(Ingredient.of(Items.GLASS_BOTTLE));

        builder.save(recipeOutput, Agrestic.location("advanced_condensing/").withSuffix(path));
    }
}
