/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.data;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.ICondition;

public interface SimpleDataOutputExtension<T> {
    private SimpleDataOutput<T> self() {
        return (SimpleDataOutput<T>)this;
    }

    void accept(ResourceLocation var1, T var2, ICondition... var3);

    default SimpleDataOutput<T> withConditions(ICondition... conditions) {
        return new ConditionalSimpleDataOutput<>(this.self(), conditions);
    }
}
