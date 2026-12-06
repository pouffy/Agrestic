/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.effect;

import net.minecraft.network.chat.MutableComponent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public interface IDamageAltering {
    void modifyDamage(LivingDamageEvent.Pre event, int amplifier);

    MutableComponent tooltipName(int amplifier);
}
