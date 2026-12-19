/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import com.mojang.serialization.MapCodec;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.core.data.BooleanConfigCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class AgresticConditionCodecs {
    public static final DeferredRegister<MapCodec<? extends ICondition>> CODECS = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, Agrestic.MODID);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<BooleanConfigCondition>> BOOL_CONFIG = register("boolean_config", BooleanConfigCondition.CODEC);

    private static <P extends ICondition> DeferredHolder<MapCodec<? extends ICondition>, MapCodec<P>> register(String name, MapCodec<P> codec) {
        return CODECS.register(name, () -> codec);
    }

    public static void init(IEventBus modEventBus) {
        CODECS.register(modEventBus);
    }
}
