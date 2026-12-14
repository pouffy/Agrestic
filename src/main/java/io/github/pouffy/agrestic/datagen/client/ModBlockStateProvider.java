/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.client;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.block.*;
import io.github.pouffy.agrestic.compat.nomansland.NoMansLandIntegration;
import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.init.AgresticBlocks;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Agrestic.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (AgresticBlocks.Woodset woodset : AgresticBlocks.WOODSETS) {
            String name = woodset.planks().getId().getPath().replace("_planks", "");
            simpleBlockAndItem(woodset.planks(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            simpleSlab(woodset.slab(), woodset.planks(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            simpleStairs(woodset.stairs(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            cubeColumnAxis(woodset.log(), Agrestic.location("block/wooden/%s/log".formatted(name)));
            cubeColumnAxisSingle(woodset.wood(), Agrestic.location("block/wooden/%s/log".formatted(name)));
            cubeColumnAxis(woodset.strippedLog(), Agrestic.location("block/wooden/%s/stripped_log".formatted(name)));
            cubeColumnAxisSingle(woodset.strippedWood(), Agrestic.location("block/wooden/%s/stripped_log".formatted(name)));
            leaves(woodset.leaves(), Agrestic.location("block/wooden/%s/leaves".formatted(name)));
            simpleFence(woodset.fence(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            simpleFenceGate(woodset.fenceGate(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            buttonBlock(woodset.button().get(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            pressurePlateBlock(woodset.pressurePlate().get(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            altDoorBlock(woodset.door().get(), Agrestic.location("block/wooden/%s/door".formatted(name)));
            altTrapdoorBlock(woodset.trapdoor().get(), Agrestic.location("block/wooden/%s/trapdoor".formatted(name)));
            justParticle(woodset.sign(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            justParticle(woodset.wallSign(), Agrestic.location("block/wooden/%s/planks".formatted(name)));
            justParticle(woodset.hangingSign(), Agrestic.location("block/wooden/%s/stripped_log".formatted(name)));
            justParticle(woodset.hangingWallSign(), Agrestic.location("block/wooden/%s/stripped_log".formatted(name)));
        }
        if (CompatManager.NOMANSLAND.isLoaded()) {
            NoMansLandIntegration.trimmedPlanksState(this);
            NoMansLandIntegration.bookshelfState(this);
        }
        simpleExisting(AgresticBlocks.CRUSHING_TUB, Agrestic.location("block/crushing_tub"));
        simpleExisting(AgresticBlocks.EVAPORATING_BASIN, Agrestic.location("block/evaporating_basin"));
        simpleExisting(AgresticBlocks.FLUID_BARREL, Agrestic.location("block/fluid_barrel"));
        horizontalBlock(AgresticBlocks.BREWING_BARREL.block(), this.models().getExistingFile(Agrestic.location("block/brewing_barrel")));
        sapling(AgresticBlocks.OLIVE_SAPLING, Agrestic.location("block/wooden/olive/sapling"));
        sapling(AgresticBlocks.IRONWOOD_SAPLING, Agrestic.location("block/wooden/ironwood/sapling"));
        sapling(AgresticBlocks.APPLE_SAPLING, Agrestic.location("block/apple_sapling"));
        herbCrop(AgresticBlocks.ALOE_VERA);
        herbCrop(AgresticBlocks.BLOOD_ORCHID);
        herbCrop(AgresticBlocks.CHAMOMILE);
        herbCrop(AgresticBlocks.CLOUDSBLUFF);
        herbCrop(AgresticBlocks.COHOSH);
        herbCrop(AgresticBlocks.CORE_ROOT);
        herbCrop(AgresticBlocks.DEATHSTALK);
        herbCrop(AgresticBlocks.GINSENG);
        herbCrop(AgresticBlocks.HORSETAIL);
        herbCrop(AgresticBlocks.MARSH_MALLOW);
        herbCrop(AgresticBlocks.MOONCAP);
        herbCrop(AgresticBlocks.VANTA_LILY);
        herbCrop(AgresticBlocks.WIND_THISTLE);
        chilliPeppers();
        appleCrop(AgresticBlocks.APPLE_SEEDS);
        appleLeaves(AgresticBlocks.APPLE_LEAVES);
        basicCondenser(AgresticBlocks.BASIC_CONDENSER);
        horizontalFacing(AgresticBlocks.BASIC_RETORT, "retort");
        advancedCondenser(AgresticBlocks.ADVANCED_CONDENSER);
        horizontalFacing(AgresticBlocks.ADVANCED_RETORT, "advanced_retort");
    }

    private void leaves(Supplier<? extends LeavesBlock> leaves, ResourceLocation texture) {
        super.simpleBlockWithItem(leaves.get(), this.models().withExistingParent(this.name(leaves.get()), "block/leaves").texture("all", texture));
    }

    private void sapling(Supplier<? extends SaplingBlock> sapling, ResourceLocation texture) {
        super.simpleBlock(sapling.get(), this.models().withExistingParent(this.name(sapling.get()), "block/cross").renderType("cutout").texture("cross", texture));
    }

    private void simpleBlockItem(Supplier<? extends Block> block) {
        super.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void simpleBlockWithItem(Supplier<? extends Block> block) {
        super.simpleBlockWithItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void simpleBlockAndItem(Supplier<? extends Block> block) {
        this.simpleBlock(block.get());
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void simpleBlockAndItem(Supplier<? extends Block> block, RenderType renderType) {
        this.simpleBlock(block.get(), this.models().cubeAll(this.name(block.get()), this.blockTexture(block.get())).renderType(renderType.name));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void simpleBlockAndItem(Supplier<? extends Block> block, ResourceLocation texture) {
        this.simpleBlock(block.get(), this.models().cubeAll(this.name(block.get()), texture));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void simpleBlockAndItem(Supplier<? extends Block> block, ResourceLocation texture, RenderType renderType) {
        this.simpleBlock(block.get(), this.models().cubeAll(this.name(block.get()), texture).renderType(renderType.name));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void cubeColumn(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        this.simpleBlock(block.get(), this.models().cubeColumn(name, texture, texture.withSuffix("_end")));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }

    private void cubeColumnAxis(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        var vertical = models().cubeColumn(name, texture, texture.withSuffix("_end"));
        var horizontal = models().cubeColumnHorizontal(name + "_horizontal", texture, texture.withSuffix("_end"));
        getVariantBuilder(block.get())
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
                .modelForState().modelFile(vertical).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
                .modelForState().modelFile(horizontal).rotationX(90).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X)
                .modelForState().modelFile(horizontal).rotationX(90).rotationY(90).addModel();
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }

    private void cubeColumnAxisSingle(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        var model = models().cubeColumn(name, texture, texture);
        getVariantBuilder(block.get())
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
                .modelForState().modelFile(model).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
                .modelForState().modelFile(model).rotationX(90).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X)
                .modelForState().modelFile(model).rotationX(90).rotationY(90).addModel();
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }

    private void cubePillar(Supplier<? extends Block> block, ResourceLocation end) {
        String name = this.name(block.get());
        ResourceLocation side = Agrestic.location("block/" + name + "/side");
        this.simpleBlock(block.get(), this.models().cubeBottomTop(name, side, end, end));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void cubeBottomTop(Supplier<? extends Block> block, ResourceLocation top, ResourceLocation bottom) {
        String name = this.name(block.get());
        ResourceLocation side = Agrestic.location("block/" + name);
        this.simpleBlock(block.get(), this.models().cubeBottomTop(name, side, top, bottom));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void blockBottomTop(Supplier<? extends Block> block) {
        String name = this.name(block.get());
        ResourceLocation side = Agrestic.location("block/" + name);
        ResourceLocation top = Agrestic.location("block/" + name + "_top");
        ResourceLocation bottom = Agrestic.location("block/" + name + "_bottom");
        this.simpleBlock(block.get(), this.models().cubeBottomTop(name, side, bottom, top));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()))));
    }
    private void sidedSlab(Supplier<? extends Block> block, ResourceLocation side, ResourceLocation top, ResourceLocation bottom) {
        String name = this.name(block.get());
        ResourceLocation doubleSlab = Agrestic.location("block/" + name.replace("_slab", ""));
        this.slabBlock((SlabBlock) block.get(), doubleSlab, side, top, bottom);
        this.simpleBlockItem(block.get(), models().slab(name + "_inventory", side, top, bottom));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void sidedStairs(Supplier<? extends Block> block, ResourceLocation side, ResourceLocation top, ResourceLocation bottom) {
        String name = this.name(block.get());
        this.stairsBlock((StairBlock) block.get(), name, side, top, bottom);
        this.simpleBlockItem(block.get(), models().stairs(name + "_inventory", side, top, bottom));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }

    private void simpleSlab(Supplier<? extends Block> block, Supplier<? extends Block> texture) {
        String name = this.name(block.get());
        ResourceLocation main = blockTexture(texture.get());
        ResourceLocation doubleSlab = Agrestic.location("block/" + this.name(texture.get()));
        this.slabBlock((SlabBlock) block.get(), doubleSlab, main, main, main);
        this.simpleBlockItem(block.get(), models().slab(name + "_inventory", main, main, main));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void simpleStairs(Supplier<? extends Block> block, Supplier<? extends Block> texture) {
        String name = this.name(block.get());
        ResourceLocation main = blockTexture(texture.get());
        this.stairsBlock((StairBlock) block.get(), name, main, main, main);
        this.simpleBlockItem(block.get(), models().stairs(name + "_inventory", main, main, main));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void simpleSlab(Supplier<? extends Block> block, Supplier<? extends Block> parent, ResourceLocation texture) {
        String name = this.name(block.get());
        ResourceLocation doubleSlab = Agrestic.location("block/" + this.name(parent.get()));
        this.slabBlock((SlabBlock) block.get(), doubleSlab, texture, texture, texture);
        this.simpleBlockItem(block.get(), models().slab(name + "_inventory", texture, texture, texture));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void simpleStairs(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        this.stairsBlock((StairBlock) block.get(), name, texture, texture, texture);
        this.simpleBlockItem(block.get(), models().stairs(name + "_inventory", texture, texture, texture));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void simpleExisting(Supplier<? extends Block> block, ResourceLocation existing) {
        this.simpleBlock(block.get(), new ModelFile.UncheckedModelFile(existing));
        this.simpleBlockItem(block);
    }

    private void horizontalFacing(Supplier<? extends Block> block, String loc) {
        getVariantBuilder(block.get()).forAllStatesExcept(state -> {
            ResourceLocation modelLoc = Agrestic.location("block/" + loc);
            int yRot = Mth.floor((state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + 180) % 360);
            return ConfiguredModel.builder().modelFile(new ModelFile.UncheckedModelFile(modelLoc)).rotationY(yRot).build();
        });
    }

    public void buttonBlock(ButtonBlock block, ResourceLocation texture) {
        ModelFile button = this.models().button(this.name(block), texture);
        ModelFile buttonPressed = this.models().buttonPressed(this.name(block) + "_pressed", texture);
        this.buttonBlock(block, button, buttonPressed);
        this.models().withExistingParent(this.name(block) + "_inventory", "block/button_inventory").texture("texture", texture);
        this.simpleBlockItem(block, new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block) + "_inventory")));
    }

    public void pressurePlateBlock(PressurePlateBlock block, ResourceLocation texture) {
        ModelFile pressurePlate = this.models().pressurePlate(this.name(block), texture);
        ModelFile pressurePlateDown = this.models().pressurePlateDown(this.name(block) + "_down", texture);
        this.pressurePlateBlock(block, pressurePlate, pressurePlateDown);
        this.simpleBlockItem(block, pressurePlate);
    }

    private void simpleFence(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        this.fourWayBlock((FenceBlock) block.get(), this.models().fencePost(name + "_post", texture), this.models().fenceSide(name + "_side", texture));
        this.simpleBlockItem(block.get(), models().fenceInventory(name + "_inventory", texture));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }
    private void simpleFenceGate(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        this.fenceGateBlock((FenceGateBlock) block.get(), name.replace("_fence_gate", ""), texture);
        this.simpleBlockItem(block.get(), models().fenceGate(name + "_inventory", texture));
        this.simpleBlockItem(block.get(), new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block.get()) + "_inventory")));
    }

    private void altDoorBlock(DoorBlock block, ResourceLocation texture) {
        String name = this.name(block);
        ResourceLocation bottom = texture.withSuffix("_bottom");
        ResourceLocation top = texture.withSuffix("_top");
        ResourceLocation sides = texture.withSuffix("_sides");
        ModelFile bottomLeft = this.models().withExistingParent(name + "_bottom_left", Agrestic.location("block/template/alt_door_bottom_left")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile bottomLeftOpen = this.models().withExistingParent(name + "_bottom_left_open", Agrestic.location("block/template/alt_door_bottom_left_open")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile bottomRight = this.models().withExistingParent(name + "_bottom_right", Agrestic.location("block/template/alt_door_bottom_right")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile bottomRightOpen = this.models().withExistingParent(name + "_bottom_right_open", Agrestic.location("block/template/alt_door_bottom_right_open")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile topLeft = this.models().withExistingParent(name + "_top_left", Agrestic.location("block/template/alt_door_top_left")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile topLeftOpen = this.models().withExistingParent(name + "_top_left_open", Agrestic.location("block/template/alt_door_top_left_open")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile topRight = this.models().withExistingParent(name + "_top_right", Agrestic.location("block/template/alt_door_top_right")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        ModelFile topRightOpen = this.models().withExistingParent(name + "_top_right_open", Agrestic.location("block/template/alt_door_top_right_open")).texture("bottom", bottom).texture("top", top).texture("side", sides);
        this.doorBlock(block, bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen);
    }

    private void altTrapdoorBlock(TrapDoorBlock block, ResourceLocation texture) {
        String name = this.name(block);
        ModelFile bottom = this.models().withExistingParent(name + "_bottom", Agrestic.location("block/template/alt_trapdoor_bottom")).texture("front", texture).texture("side", texture.withSuffix("_sides"));
        ModelFile top = this.models().withExistingParent(name + "_top", Agrestic.location("block/template/alt_trapdoor_top")).texture("front", texture).texture("side", texture.withSuffix("_sides"));
        ModelFile open = this.models().withExistingParent(name + "_open", Agrestic.location("block/template/alt_trapdoor_open")).texture("front", texture).texture("side", texture.withSuffix("_sides"));
        this.trapdoorBlock(block, bottom, top, open, true);
        this.simpleBlockItem(block, new ModelFile.UncheckedModelFile(Agrestic.location("block/" + this.name(block) + "_bottom")));
    }

    private void justParticle(Supplier<? extends Block> block, ResourceLocation texture) {
        String name = this.name(block.get());
        this.simpleBlock(block.get(), models().getBuilder(name).texture("particle", texture));
    }

    private void herbCrop(Supplier<? extends Block> block) {
        String name = this.name(block.get());
        Function<Integer, ResourceLocation> texture = (age) -> Agrestic.location("block/herbs/" + name + "_" + (age == 6 ? age : 0));
        Function<Integer, ModelFile> ageModel = (age) -> this.models().withExistingParent(name + "_" + age, Agrestic.location("block/template/crop_cross")).texture("cross", texture.apply(age)).renderType("cutout");
        getVariantBuilder(block.get()).forAllStatesExcept((state) -> {
            int age = state.getValue(HerbBlock.AGE);
            return ConfiguredModel.builder().modelFile(ageModel.apply(age)).build();
        });
    }

    private void chilliPeppers() {
        String name = this.name(AgresticBlocks.CHILLI_PEPPERS.get());
        Function<Integer, ResourceLocation> texture = (age) -> Agrestic.location("block/crops/" + name + "_" + age);
        Function<Integer, ModelFile> ageModel = (age) -> this.models().withExistingParent(name + "_" + age, Agrestic.location("block/template/crop_cross")).texture("cross", texture.apply(age)).renderType("cutout");
        getVariantBuilder(AgresticBlocks.CHILLI_PEPPERS.get()).forAllStatesExcept((state) -> {
            int age = state.getValue(ChilliPepperBlock.AGE);
            ModelFile modelFile = switch (age) {
                case 2, 3 -> ageModel.apply(1);
                case 4, 5 -> ageModel.apply(2);
                case 6 -> ageModel.apply(3);
                case 7 -> ageModel.apply(4);
                default -> ageModel.apply(0);
            };
            return ConfiguredModel.builder().modelFile(modelFile).build();
        });
    }

    private void appleCrop(Supplier<? extends Block> block) {
        String name = this.name(block.get());
        Function<Integer, ResourceLocation> texture = (age) -> Agrestic.location("block/crops/" + name + "_" + age);
        Function<Integer, ModelFile> ageModel = (age) -> this.models().withExistingParent(name + "_" + age, Agrestic.location("block/template/crop_cross")).texture("cross", texture.apply(age)).renderType("cutout");
        getVariantBuilder(block.get()).forAllStatesExcept((state) -> {
            int age = state.getValue(AppleCropBlock.AGE);
            return ConfiguredModel.builder().modelFile(ageModel.apply(age)).build();
        });
    }

    private void appleLeaves(Supplier<? extends Block> block) {
        String name = this.name(block.get());
        BiFunction<Integer, Boolean, ModelFile> ageModel = (age, alt) -> this.models().getExistingFile(Agrestic.location("block/" + name + "/" + age + (alt ? "_alt" : "")));
        getMultipartBuilder(block.get()).part()
                .modelFile(this.models().getExistingFile(ResourceLocation.withDefaultNamespace("block/oak_leaves"))).addModel().end()
                .part()
                .modelFile(ageModel.apply(1, false)).modelFile(ageModel.apply(1, false)).rotationY(90).nextModel().modelFile(ageModel.apply(1, false)).rotationY(180).nextModel().modelFile(ageModel.apply(1, false)).rotationY(270).nextModel()
                .modelFile(ageModel.apply(1, true)).nextModel().modelFile(ageModel.apply(1, true)).rotationY(90).nextModel().modelFile(ageModel.apply(1, true)).rotationY(180).nextModel().modelFile(ageModel.apply(1, true)).rotationY(270)
                .addModel().condition(AppleLeavesBlock.AGE, 1).end()
                .part()
                .modelFile(ageModel.apply(2, false)).modelFile(ageModel.apply(2, false)).rotationY(90).nextModel().modelFile(ageModel.apply(2, false)).rotationY(180).nextModel().modelFile(ageModel.apply(2, false)).rotationY(270).nextModel()
                .modelFile(ageModel.apply(2, true)).nextModel().modelFile(ageModel.apply(2, true)).rotationY(90).nextModel().modelFile(ageModel.apply(2, true)).rotationY(180).nextModel().modelFile(ageModel.apply(2, true)).rotationY(270)
                .addModel().condition(AppleLeavesBlock.AGE, 2).end()
                .part()
                .modelFile(ageModel.apply(3, false)).modelFile(ageModel.apply(3, false)).rotationY(90).nextModel().modelFile(ageModel.apply(3, false)).rotationY(180).nextModel().modelFile(ageModel.apply(3, false)).rotationY(270).nextModel()
                .modelFile(ageModel.apply(3, true)).nextModel().modelFile(ageModel.apply(3, true)).rotationY(90).nextModel().modelFile(ageModel.apply(3, true)).rotationY(180).nextModel().modelFile(ageModel.apply(3, true)).rotationY(270)
                .addModel().condition(AppleLeavesBlock.AGE, 3).end();
    }

    private void basicCondenser(Supplier<? extends CondenserBlock> block) {
        String name = this.name(block.get());
        getVariantBuilder(block.get()).forAllStatesExcept((state) -> {
            Half half = state.getValue(CondenserBlock.HALF);
            int yRot = Mth.floor((state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + 180) % 360);
            if (half == Half.TOP) {
                return ConfiguredModel.builder().modelFile(this.models().withExistingParent(name + "_top", Agrestic.location("block/template/condenser_top"))
                        .texture("side", Agrestic.location("block/condenser/upper_side"))
                        .texture("top", Agrestic.location("block/condenser/top"))).rotationY(yRot).build();
            }

            return ConfiguredModel.builder().modelFile(this.models().orientableWithBottom(name + "_bottom",
                    Agrestic.location("block/condenser/side"),
                    Agrestic.location("block/condenser/front"),
                    Agrestic.location("block/condenser/bottom"),
                    Agrestic.location("block/condenser/top")
            )).rotationY(yRot).build();
        });
        this.simpleBlockItem(block);
    }

    private void advancedCondenser(Supplier<? extends AdvancedCondenserBlock> block) {
        String name = this.name(block.get());
        getVariantBuilder(block.get()).forAllStatesExcept((state) -> {
            Half half = state.getValue(CondenserBlock.HALF);
            int yRot = Mth.floor((state.getValue(BlockStateProperties.HORIZONTAL_FACING).toYRot() + 180) % 360);
            if (half == Half.TOP) {
                return ConfiguredModel.builder().modelFile(this.models().withExistingParent(name + "_top", Agrestic.location("block/template/advanced_condenser_top"))
                        .texture("side", Agrestic.location("block/condenser/advanced_upper_side"))
                        .texture("front", Agrestic.location("block/condenser/advanced_upper_front"))
                        .texture("bottom", Agrestic.location("block/condenser/advanced_bottom"))
                        .texture("top", Agrestic.location("block/condenser/advanced_retort_extra"))).rotationY(yRot).build();
            }

            return ConfiguredModel.builder().modelFile(this.models().orientableWithBottom(name + "_bottom",
                    Agrestic.location("block/condenser/advanced_side"),
                    Agrestic.location("block/condenser/advanced_front"),
                    Agrestic.location("block/condenser/advanced_bottom"),
                    Agrestic.location("block/condenser/advanced_bottom")
            )).rotationY(yRot).build();
        });
        this.simpleBlockItem(block);
    }

    private ResourceLocation extend(ResourceLocation rl, String suffix) {return ResourceLocation.fromNamespaceAndPath(rl.getNamespace(), rl.getPath() + suffix);}

    private String name(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block).getPath();
    }
}
