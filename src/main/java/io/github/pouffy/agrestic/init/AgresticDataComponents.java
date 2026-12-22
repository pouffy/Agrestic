/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import com.mojang.serialization.Codec;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.core.item.OliveOiled;
import io.github.pouffy.agrestic.core.item.StoredFluidStack;
import io.github.pouffy.agrestic.core.item.StoredItemStack;
import io.github.pouffy.agrestic.core.item.VantaOiled;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class AgresticDataComponents {
    public static final DeferredRegister<DataComponentType<?>> TYPES = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Agrestic.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<StoredItemStack>> ITEM_STACK = TYPES.register("item_stack", () -> DataComponentType.<StoredItemStack>builder().persistent(StoredItemStack.CODEC).networkSynchronized(StoredItemStack.STREAM_CODEC).build());
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<StoredFluidStack>> FLUID_STACK = TYPES.register("fluid_stack", () -> DataComponentType.<StoredFluidStack>builder().persistent(StoredFluidStack.CODEC).networkSynchronized(StoredFluidStack.STREAM_CODEC).build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> QUALITY = TYPES.register("quality", () -> DataComponentType.<Float>builder().persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).build());
    public static final Supplier<DataComponentType<OliveOiled>> OLIVE_OILED = TYPES.register("olive_oiled", () -> DataComponentType.<OliveOiled>builder().persistent(OliveOiled.CODEC).networkSynchronized(OliveOiled.STREAM_CODEC).build());
    public static final Supplier<DataComponentType<VantaOiled>> VANTA_OILED = TYPES.register("vanta_oiled", () -> DataComponentType.<VantaOiled>builder().persistent(VantaOiled.CODEC).networkSynchronized(VantaOiled.STREAM_CODEC).build());

    public static void init(IEventBus modEventBus) {
        TYPES.register(modEventBus);
    }
}
