/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.effect;

import com.pouffydev.krystal_core.content.effect.ExtendedMobEffect;
import net.minecraft.world.effect.MobEffectCategory;

//TODO: Migrate extended effect stuff to Agrestic. I don't think I'll use it anywhere else anyway.
public class AgresticEffect extends ExtendedMobEffect {
    public AgresticEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
