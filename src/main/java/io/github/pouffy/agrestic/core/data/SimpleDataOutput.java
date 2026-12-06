/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.data;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.ICondition;

public interface SimpleDataOutput<T> extends SimpleDataOutputExtension<T> {
    default void accept(ResourceLocation location, T value) {
        this.accept(location, value, new ICondition[0]);
    }
}
