/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.client.renderer.*;
import io.github.pouffy.agrestic.common.block.entity.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber
public class AgresticBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Agrestic.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrushingTubBlockEntity>> CRUSHING_TUB = BLOCK_ENTITIES.register("crushing_tub", () -> BlockEntityType.Builder.of(CrushingTubBlockEntity::new, AgresticBlocks.CRUSHING_TUB.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EvaporatingBasinBlockEntity>> EVAPORATING_BASIN = BLOCK_ENTITIES.register("evaporating_basin", () -> BlockEntityType.Builder.of(EvaporatingBasinBlockEntity::new, AgresticBlocks.EVAPORATING_BASIN.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidBarrelBlockEntity>> FLUID_BARREL = BLOCK_ENTITIES.register("fluid_barrel", () -> BlockEntityType.Builder.of(FluidBarrelBlockEntity::new, AgresticBlocks.FLUID_BARREL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BrewingBarrelBlockEntity>> BREWING_BARREL = BLOCK_ENTITIES.register("brewing_barrel", () -> BlockEntityType.Builder.of(BrewingBarrelBlockEntity::new, AgresticBlocks.BREWING_BARREL.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CondenserBlockEntity>> BASIC_CONDENSER = BLOCK_ENTITIES.register("basic_condenser", () -> BlockEntityType.Builder.of(CondenserBlockEntity::new, AgresticBlocks.BASIC_CONDENSER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AdvancedCondenserBlockEntity>> ADVANCED_CONDENSER = BLOCK_ENTITIES.register("advanced_condenser", () -> BlockEntityType.Builder.of(AdvancedCondenserBlockEntity::new, AgresticBlocks.ADVANCED_CONDENSER.get()).build(null));

    public static void addBlockEntities(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityType.SIGN, AgresticBlocks.OLIVE.sign().get(), AgresticBlocks.OLIVE.wallSign().get(), AgresticBlocks.IRONWOOD.sign().get(), AgresticBlocks.IRONWOOD.wallSign().get());
        event.modify(BlockEntityType.HANGING_SIGN, AgresticBlocks.OLIVE.hangingSign().get(), AgresticBlocks.OLIVE.hangingWallSign().get(), AgresticBlocks.IRONWOOD.hangingSign().get(), AgresticBlocks.IRONWOOD.hangingWallSign().get());
    }

    public static void init(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        CrushingTubBlockEntity.registerCapabilities(event);
        EvaporatingBasinBlockEntity.registerCapabilities(event);
        FluidBarrelBlockEntity.registerCapabilities(event);
        BrewingBarrelBlockEntity.registerCapabilities(event);
        CondenserBlockEntity.registerCapabilities(event);
        AdvancedCondenserBlockEntity.registerCapabilities(event);
    }

    @EventBusSubscriber(Dist.CLIENT)
    public static class ClientOnly {
        @SubscribeEvent
        public static void blockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(CRUSHING_TUB.get(), CrushingTubRenderer::new);
            event.registerBlockEntityRenderer(EVAPORATING_BASIN.get(), EvaporatingBasinRenderer::new);
            event.registerBlockEntityRenderer(FLUID_BARREL.get(), FluidBarrelRenderer::new);
            event.registerBlockEntityRenderer(BASIC_CONDENSER.get(), CondenserRenderer::new);
            event.registerBlockEntityRenderer(ADVANCED_CONDENSER.get(), AdvancedCondenserRenderer::new);
        }
    }
}
