/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.neoforged.neoforge.common.conditions.ICondition;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

public record BooleanConfigCondition(String option, boolean enabledWhen) implements ICondition {
    public static final Map<String, BooleanSupplier> OPTIONS = new HashMap<>();
    public static final MapCodec<BooleanConfigCondition> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(
            Codec.STRING.fieldOf("option").forGetter(BooleanConfigCondition::option),
            Codec.BOOL.fieldOf("enabled_when").forGetter(BooleanConfigCondition::enabledWhen)
    ).apply(instance, BooleanConfigCondition::new));

    public boolean test(ICondition.IContext context) {
        BooleanSupplier supplier = OPTIONS.get(this.option);
        return supplier != null && supplier.getAsBoolean() == this.enabledWhen;
    }

    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
