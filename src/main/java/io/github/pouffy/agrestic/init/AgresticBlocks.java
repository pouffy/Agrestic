/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.block.*;
import io.github.pouffy.agrestic.core.SharedTag;
import io.github.pouffy.agrestic.core.block.ILightEmitting;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class AgresticBlocks {
    public static final DeferredRegister.Blocks HELPER = DeferredRegister.createBlocks(Agrestic.MODID);
    public static List<Woodset> WOODSETS = new ArrayList<>();

    public static final Woodset OLIVE = new Woodset("olive");
    public static final Woodset IRONWOOD = new Woodset("ironwood");

    public static final DeferredBlock<CrushingTubBlock> CRUSHING_TUB = register("crushing_tub", () -> new CrushingTubBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion().lightLevel(ILightEmitting.LIGHT_GETTER)));
    public static final DeferredBlock<EvaporatingBasinBlock> EVAPORATING_BASIN = register("evaporating_basin", () -> new EvaporatingBasinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA).noOcclusion().lightLevel(ILightEmitting.LIGHT_GETTER)));
    public static final DeferredBlock<FluidBarrelBlock> FLUID_BARREL = register("fluid_barrel", () -> new FluidBarrelBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion().lightLevel(ILightEmitting.LIGHT_GETTER)));
    public static final DeferredBlock<BrewingBarrelBlock> BREWING_BARREL = register("brewing_barrel", () -> new BrewingBarrelBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));

    public static final DeferredBlock<CondenserBlock> BASIC_CONDENSER = register("basic_condenser", () -> new CondenserBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));
    public static final DeferredBlock<RetortBlock> BASIC_RETORT = register("basic_retort", () -> new RetortBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));

    public static final DeferredBlock<AdvancedCondenserBlock> ADVANCED_CONDENSER = register("advanced_condenser", () -> new AdvancedCondenserBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS)));
    public static final DeferredBlock<AdvancedRetortBlock> ADVANCED_RETORT = register("advanced_retort", () -> new AdvancedRetortBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS)));

    public static final DeferredBlock<SaplingBlock> OLIVE_SAPLING = register("olive_sapling", () -> new SaplingBlock(AgresticTreeGrowers.OLIVE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<SaplingBlock> IRONWOOD_SAPLING = register("ironwood_sapling", () -> new SaplingBlock(AgresticTreeGrowers.IRONWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredBlock<AppleCropBlock> APPLE_SEEDS = register("apple_seeds", () -> new AppleCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));
    public static final DeferredBlock<SaplingBlock> APPLE_SAPLING = register("apple_sapling", () -> new SaplingBlock(AgresticTreeGrowers.APPLE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<AppleLeavesBlock> APPLE_LEAVES = register("apple_leaves", () -> new AppleLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));

    public static final DeferredBlock<HerbBlock> ALOE_VERA = register("aloe_vera", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), (state) -> state.is(Blocks.SAND), true, true) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> BLOOD_ORCHID = register("blood_orchid", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> CHAMOMILE = register("chamomile", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> CLOUDSBLUFF = registerNoItem("cloudsbluff", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return AgresticItems.CLOUDSBLUFF;
        }
    });
    public static final DeferredBlock<HerbBlock> COHOSH = register("cohosh", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> CORE_ROOT = registerNoItem("core_root", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), 0, (state) -> state.is(Tags.Blocks.STONES) || state.is(Tags.Blocks.GRAVELS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return AgresticItems.CORE_ROOT;
        }
    });
    public static final DeferredBlock<HerbBlock> DEATHSTALK = register("deathstalk", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), 0, (state) -> state.is(BlockTags.BASE_STONE_NETHER) || state.is(Tags.Blocks.GRAVELS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> GINSENG = registerNoItem("ginseng", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return AgresticItems.GINSENG;
        }
    });
    public static final DeferredBlock<HerbBlock> HORSETAIL = register("horsetail", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> MARSH_MALLOW = registerNoItem("marsh_mallow", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return AgresticItems.MARSH_MALLOW;
        }
    });
    public static final DeferredBlock<HerbBlock> MOONCAP = register("mooncap", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), 4, (state) -> state.is(Tags.Blocks.STONES)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> VANTA_LILY = register("vanta_lily", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS)) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<HerbBlock> WIND_THISTLE = register("wind_thistle", () -> new HerbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS), true, true) {
        @Override
        public @NotNull Supplier<? extends Item> getHerb() {
            return this::asItem;
        }
    });
    public static final DeferredBlock<ChilliPepperBlock> CHILLI_PEPPERS = registerNoItem("chilli_peppers", () -> new ChilliPepperBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT)));

    public static void init(IEventBus bus) {
        HELPER.register(bus);
    }

    public static Collection<DeferredHolder<Block, ? extends Block>> getBlocks() {
        return HELPER.getEntries();
    }

    public static class Woodset {
        private final DeferredBlock<Block> PLANKS;
        private final DeferredBlock<Block> STAIRS;
        private final DeferredBlock<Block> SLAB;
        private final DeferredBlock<Block> LOG;
        private final DeferredBlock<Block> WOOD;
        private final DeferredBlock<Block> STRIPPED_LOG;
        private final DeferredBlock<Block> STRIPPED_WOOD;
        private final DeferredBlock<LeavesBlock> LEAVES;
        private final DeferredBlock<FenceBlock> FENCE;
        private final DeferredBlock<FenceGateBlock> FENCE_GATE;
        private final DeferredBlock<ButtonBlock> BUTTON;
        private final DeferredBlock<PressurePlateBlock> PRESSURE_PLATE;
        private final DeferredBlock<DoorBlock> DOOR;
        private final DeferredBlock<TrapDoorBlock> TRAPDOOR;
        private final DeferredBlock<StandingSignBlock> SIGN;
        private final DeferredBlock<WallSignBlock> WALL_SIGN;
        private final DeferredBlock<CeilingHangingSignBlock> HANGING_SIGN;
        private final DeferredBlock<WallHangingSignBlock> HANGING_WALL_SIGN;
        private final SharedTag LOG_TAG;

        public Woodset(String name) {
            BlockSetType blockSetType = BlockSetType.register(new BlockSetType("agrestic:" + name));
            WoodType woodType = WoodType.register(new WoodType("agrestic:" + name, blockSetType));
            AgresticBlocks.WOODSETS.add(this);
            this.LOG_TAG = new SharedTag(name + "_logs");
            this.PLANKS = register(name + "_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
            this.STAIRS = register(name + "_stairs", () -> new StairBlock(this.PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(this.PLANKS.get())));
            this.SLAB = register(name + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(this.PLANKS.get())));
            this.LOG = register(name + "_log", () -> new LogBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
            this.WOOD = register(name + "_wood", () -> new LogBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
            this.STRIPPED_LOG = register("stripped_" + name + "_log", () -> new LogBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
            this.STRIPPED_WOOD = register("stripped_" + name + "_wood", () -> new LogBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
            this.LEAVES = register(name + "_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
            this.FENCE = register(name + "_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)));
            this.FENCE_GATE = register(name + "_fence_gate", () -> new FenceGateBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)));
            this.BUTTON = register(name + "_button", () -> new ButtonBlock(blockSetType, 15, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON)));
            this.PRESSURE_PLATE = register(name + "_pressure_plate", () -> new PressurePlateBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE)));
            this.DOOR = register(name + "_door", () -> new DoorBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)));
            this.TRAPDOOR = register(name + "_trapdoor", () -> new TrapDoorBlock(blockSetType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)));
            this.SIGN = registerNoItem(name + "_sign", () -> new StandingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)));
            this.WALL_SIGN = registerNoItem(name + "_wall_sign", () -> {
                Block signBlock = this.SIGN.get();
                return new WallSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).lootFrom(() -> signBlock));
            });
            this.HANGING_SIGN = registerNoItem(name + "_hanging_sign", () -> new CeilingHangingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN)));
            this.HANGING_WALL_SIGN = registerNoItem(name + "_wall_hanging_sign", () -> {
                Block hangingSignBlock = this.HANGING_SIGN.get();
                return new WallHangingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).lootFrom(() -> hangingSignBlock));
            });
        }

        public SharedTag logTag() {
            return this.LOG_TAG;
        }

        public DeferredBlock<Block> planks() {
            return this.PLANKS;
        }

        public DeferredBlock<Block> stairs() {
            return this.STAIRS;
        }

        public DeferredBlock<Block> slab() {
            return this.SLAB;
        }

        public DeferredBlock<Block> log() {
            return this.LOG;
        }

        public DeferredBlock<Block> wood() {
            return this.WOOD;
        }

        public DeferredBlock<Block> strippedLog() {
            return this.STRIPPED_LOG;
        }

        public DeferredBlock<Block> strippedWood() {
            return this.STRIPPED_WOOD;
        }

        public DeferredBlock<LeavesBlock> leaves() {
            return this.LEAVES;
        }

        public DeferredBlock<FenceBlock> fence() {
            return this.FENCE;
        }

        public DeferredBlock<FenceGateBlock> fenceGate() {
            return this.FENCE_GATE;
        }

        public DeferredBlock<ButtonBlock> button() {
            return this.BUTTON;
        }

        public DeferredBlock<PressurePlateBlock> pressurePlate() {
            return this.PRESSURE_PLATE;
        }

        public DeferredBlock<DoorBlock> door() {
            return this.DOOR;
        }

        public DeferredBlock<TrapDoorBlock> trapdoor() {
            return this.TRAPDOOR;
        }

        public DeferredBlock<StandingSignBlock> sign() {
            return this.SIGN;
        }

        public DeferredBlock<WallSignBlock> wallSign() {
            return this.WALL_SIGN;
        }

        public DeferredBlock<CeilingHangingSignBlock> hangingSign() {
            return this.HANGING_SIGN;
        }

        public DeferredBlock<WallHangingSignBlock> hangingWallSign() {
            return this.HANGING_WALL_SIGN;
        }

        public void setFlammables() {
            FireBlock fireBlock = (FireBlock)Blocks.FIRE;
            fireBlock.setFlammable(this.PLANKS.get(), 5, 20);
            fireBlock.setFlammable(this.STAIRS.get(), 5, 20);
            fireBlock.setFlammable(this.SLAB.get(), 5, 20);
            fireBlock.setFlammable(this.FENCE.get(), 5, 20);
        }

        public @Nullable BlockState checkLogStripping(BlockState state) {
            if (state.is(this.LOG.get())) {
                return this.STRIPPED_LOG.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, state.getValue(RotatedPillarBlock.AXIS));
            } else {
                return state.is(this.WOOD.get()) ? this.STRIPPED_WOOD.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, state.getValue(RotatedPillarBlock.AXIS)) : null;
            }
        }
    }

    static class Properties {
    }

    public static <T extends Block> DeferredBlock<T> registerNoItem(String name, Supplier<T> block) {
        return HELPER.register(name, block);
    }

    public static <T extends Block> DeferredBlock<T> register(String name, Supplier<T> block) {
        DeferredBlock<T> deferredBlock = registerNoItem(name, block);
        AgresticItems.register(name, () -> new BlockItem(deferredBlock.get(), new Item.Properties()));
        return deferredBlock;
    }
}
