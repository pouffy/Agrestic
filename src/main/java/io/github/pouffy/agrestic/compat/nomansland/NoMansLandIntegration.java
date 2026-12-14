/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.compat.nomansland;

import com.farcr.nomansland.NoMansLand;
import com.farcr.nomansland.common.block.TrimmedPlankBlock;
import com.farcr.nomansland.common.registry.NMLFluids;
import com.farcr.nomansland.common.registry.items.NMLItems;
import com.pouffydev.krystal_core.foundation.data.loot.SelfBlockLootType;
import com.pouffydev.krystal_core.foundation.registry.definition.block.BlockDefinition;
import com.pouffydev.krystal_core.foundation.registry.definition.block.BlockProperties;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.item.ElixirItem;
import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.AdvancedCondensingRecipeBuilder;
import io.github.pouffy.agrestic.datagen.server.recipe.builder.AgresticRecipeProvider;
import io.github.pouffy.agrestic.init.*;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import slimeknights.mantle.fluid.UnplaceableFluid;
import slimeknights.mantle.fluid.transfer.AbstractFluidContainerTransferProvider;
import slimeknights.mantle.registration.object.FluidObject;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy;

public class NoMansLandIntegration {

    public static final FluidObject<UnplaceableFluid> MAPLE_SYRUP = AgresticFluids.createNoBucket("maple_syrup");

    public static final TagKey<Item> MAPLE_LOGS = TagKey.create(Registries.ITEM, Agrestic.location("nomansland:maple_logs"));

    public static final BlockDefinition<Block> TRIMMED_OLIVE_PLANKS = AgresticBlocks.register("trimmed_olive_planks",
            () -> new TrimmedPlankBlock(ofFullCopy(AgresticBlocks.OLIVE.planks().get())), new BlockProperties(new SelfBlockLootType(), ""));

    public static final BlockDefinition<Block> TRIMMED_IRONWOOD_PLANKS = AgresticBlocks.register("trimmed_ironwood_planks",
            () -> new TrimmedPlankBlock(ofFullCopy(AgresticBlocks.IRONWOOD.planks().get())), new BlockProperties(new SelfBlockLootType(), ""));

    public static final BlockDefinition<Block> OLIVE_BOOKSHELF = AgresticBlocks.register("olive_bookshelf",
            () -> new Block(ofFullCopy(AgresticBlocks.OLIVE.planks().get())), new BlockProperties(new SelfBlockLootType(), ""));

    public static final BlockDefinition<Block> IRONWOOD_BOOKSHELF = AgresticBlocks.register("ironwood_bookshelf",
            () -> new Block(ofFullCopy(AgresticBlocks.IRONWOOD.planks().get())), new BlockProperties(new SelfBlockLootType(), ""));

    public static void tagResinOil(Consumer<List<Fluid>> fluids) {
        fluids.accept(List.of(NMLFluids.RESIN_OIL.get(), NMLFluids.FLOWING_RESIN_OIL.get()));
    }

    public static ItemStack trimmedPlanks(AgresticBlocks.Woodset woodset) {
        if (woodset == AgresticBlocks.OLIVE) return TRIMMED_OLIVE_PLANKS.stack();
        return TRIMMED_IRONWOOD_PLANKS.stack();
    }

    public static ItemStack bookshelf(AgresticBlocks.Woodset woodset) {
        if (woodset == AgresticBlocks.OLIVE) return OLIVE_BOOKSHELF.stack();
        return IRONWOOD_BOOKSHELF.stack();
    }

    public static void trimmedPlanksState(BlockStateProvider stateProvider) {
        stateProvider.getVariantBuilder(TRIMMED_OLIVE_PLANKS.get()).forAllStatesExcept(state -> {
            boolean up = state.getValue(BlockStateProperties.UP);
            boolean down = state.getValue(BlockStateProperties.DOWN);
            String suffix = up && down ? "" : up ? "_upper" : down ? "_lower" : "_middle";
            var model = stateProvider.models().cubeColumn("trimmed_olive_planks"+suffix, Agrestic.location("block/wooden/olive/trimmed_planks"+suffix), Agrestic.location("block/wooden/olive/trimmed_planks_top"));
            return ConfiguredModel.builder().modelFile(model).build();
        });
        stateProvider.simpleBlockItem(TRIMMED_OLIVE_PLANKS.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/trimmed_olive_planks")));
        stateProvider.getVariantBuilder(TRIMMED_IRONWOOD_PLANKS.get()).forAllStatesExcept(state -> {
            boolean up = state.getValue(BlockStateProperties.UP);
            boolean down = state.getValue(BlockStateProperties.DOWN);
            String suffix = up && down ? "" : up ? "_upper" : down ? "_lower" : "_middle";
            var model = stateProvider.models().cubeColumn("trimmed_ironwood_planks"+suffix, Agrestic.location("block/wooden/ironwood/trimmed_planks"+suffix), Agrestic.location("block/wooden/ironwood/trimmed_planks_top"));
            return ConfiguredModel.builder().modelFile(model).build();
        });
        stateProvider.simpleBlockItem(TRIMMED_IRONWOOD_PLANKS.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/trimmed_ironwood_planks")));
    }

    public static void bookshelfState(BlockStateProvider stateProvider) {
        stateProvider.getVariantBuilder(OLIVE_BOOKSHELF.get())
                .partialState().addModels(
                        ConfiguredModel.builder().modelFile(stateProvider.models().cubeColumn("olive_bookshelf", Agrestic.location("block/wooden/olive/bookshelf"), Agrestic.location("block/wooden/olive/planks"))).buildLast(),
                        ConfiguredModel.builder().modelFile(stateProvider.models().cubeColumn("olive_bookshelf_alt", Agrestic.location("block/wooden/olive/bookshelf_alt"), Agrestic.location("block/wooden/olive/planks"))).buildLast()
                );
        stateProvider.simpleBlockItem(OLIVE_BOOKSHELF.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/olive_bookshelf")));
        stateProvider.getVariantBuilder(IRONWOOD_BOOKSHELF.get())
                .partialState().addModels(
                        ConfiguredModel.builder().modelFile(stateProvider.models().cubeColumn("ironwood_bookshelf", Agrestic.location("block/wooden/ironwood/bookshelf"), Agrestic.location("block/wooden/ironwood/planks"))).buildLast(),
                        ConfiguredModel.builder().modelFile(stateProvider.models().cubeColumn("ironwood_bookshelf_alt", Agrestic.location("block/wooden/ironwood/bookshelf_alt"), Agrestic.location("block/wooden/ironwood/planks"))).buildLast()
                );
        stateProvider.simpleBlockItem(IRONWOOD_BOOKSHELF.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/ironwood_bookshelf")));
    }

    public static class FluidTransfer extends AbstractFluidContainerTransferProvider {

        public FluidTransfer(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, NoMansLand.MODID, registries);
        }

        @Override
        protected void addTransfers(HolderLookup.Provider lookup) {
            addFillEmpty("maple_syrup_bottle_", NMLItems.MAPLE_SYRUP_BOTTLE, Items.GLASS_BOTTLE, MAPLE_SYRUP.get(), MAPLE_SYRUP.getCommonTag(), 250, false, CompatManager.NOMANSLAND.condition());
            addFillEmpty("resin_oil_bottle_", NMLItems.RESIN_OIL_BOTTLE, Items.GLASS_BOTTLE, NMLFluids.RESIN_OIL.get(), AgresticTags.RESIN_OIL_C, 250, false, CompatManager.NOMANSLAND.condition());
        }

        @Override
        public String getName() {
            return "Agrestic's No Man's Land Fluid Transfer Provider";
        }
    }

    public static class Condensing extends AgresticRecipeProvider {
        public Condensing(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected String type() {
            return "No Man's Land Condensing";
        }

        protected void buildRecipes(RecipeOutput output) {
            condense(ElixirItem.withEffect(MobEffects.REGENERATION, 450, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.COHOSH), Ingredient.of(Items.HONEYCOMB)), 400, output, "regeneration_shortened");
            condense(ElixirItem.withEffect(MobEffects.WITHER, 450, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.DEATHSTALK), new BlockTagIngredient(BlockTags.WITHER_SUMMON_BASE_BLOCKS).toVanilla()), 400, output, "wither_shortened");
            condense(ElixirItem.withEffect(MobEffects.NIGHT_VISION, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.MOONCAP), Ingredient.of(Items.SPIDER_EYE)), 400, output, "night_vision_shortened");
            condense(ElixirItem.withEffect(MobEffects.MOVEMENT_SPEED, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.WIND_THISTLE), Ingredient.of(Items.SUGAR)), 400, output, "speed_shortened");
            condense(ElixirItem.withEffect(MobEffects.FIRE_RESISTANCE, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.ALOE_VERA), Ingredient.of(Tags.Items.BRICKS_NORMAL), Ingredient.of(ItemTags.COALS)), 400, output, "fire_resistance_shortened");
            condense(ElixirItem.withEffect(MobEffects.HEALTH_BOOST, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticBlocks.BLOOD_ORCHID), Ingredient.of(Items.ROTTEN_FLESH), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "health_boost_shortened");
            condense(ElixirItem.withEffect(MobEffects.DIG_SPEED, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticItems.CORE_ROOT), Ingredient.of(Tags.Items.NUGGETS_IRON), Ingredient.of(Tags.Items.DUSTS_REDSTONE)), 400, output, "haste_shortened");
            condense(ElixirItem.withEffect(MobEffects.DAMAGE_BOOST, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticItems.GINSENG), Ingredient.of(Tags.Items.BONES), Ingredient.of(Tags.Items.GUNPOWDERS)), 400, output, "strength_shortened");
            condense(ElixirItem.withEffect(AgresticEffects.IRONSKIN, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticItems.IRONBERRIES), Ingredient.of(Tags.Items.LEATHERS), Ingredient.of(Items.CLAY_BALL)), 400, output, "ironskin_shortened");
            condense(ElixirItem.withEffect(MobEffects.SLOW_FALLING, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticItems.CLOUDSBLUFF), Ingredient.of(Tags.Items.FEATHERS), Ingredient.of(Items.PAPER)), 400, output, "slow_falling_shortened");
            condense(ElixirItem.withEffect(AgresticEffects.BLAZING_TRAIL, 1800, 0), SizedFluidIngredient.of(Tags.Fluids.WATER, 250), Ingredient.of(NMLItems.AWKWARD_RESIDUE), List.of(Ingredient.of(AgresticItems.CHILLI_PEPPER), Ingredient.of(Items.BLAZE_POWDER), Ingredient.of(Items.NETHERRACK)), 400, output, "blazing_trail_shortened");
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

            builder.save(recipeOutput.withConditions(CompatManager.NOMANSLAND.condition()), Agrestic.location("advanced_condensing/nomansland/").withSuffix(path));
        }
    }

    public static void register() {
    }
}
