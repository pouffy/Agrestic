/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.compat;

import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.Locale;

public enum CompatManager {
    EMI,
    APPLESKIN,
    NOMANSLAND,
    MIXED_LITTER,
    FARMERSDELIGHT
    ;

    private final String namespace;

    CompatManager() {
        this.namespace = this.name().toLowerCase(Locale.ROOT);
    }

    public boolean isLoaded() {
        return ModList.get().isLoaded(this.namespace);
    }

    public ICondition condition() {
        return new ModLoadedCondition(this.namespace);
    }
}
