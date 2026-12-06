/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.data;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.apache.commons.lang3.ArrayUtils;

public class ConditionalSimpleDataOutput<T> implements SimpleDataOutput<T> {
    private final SimpleDataOutput<T> inner;
    private final ICondition[] conditions;

    public ConditionalSimpleDataOutput(SimpleDataOutput<T> inner, ICondition[] conditions) {
        this.inner = inner;
        this.conditions = conditions;
    }

    public void accept(ResourceLocation id, T value, ICondition... conditions) {
        ICondition[] innerConditions;
        if (conditions.length == 0) {
            innerConditions = this.conditions;
        } else if (this.conditions.length == 0) {
            innerConditions = conditions;
        } else {
            innerConditions = (ICondition[]) ArrayUtils.addAll(this.conditions, conditions);
        }

        this.inner.accept(id, value, innerConditions);
    }
}
