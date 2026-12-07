/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.effect;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.Tags;

public class MagicResistanceEffect extends AgresticEffect {

    public MagicResistanceEffect() {
        super(MobEffectCategory.BENEFICIAL, 10511560);
    }

    @Override
    public float modifyIncomingAttackDamage(LivingEntity entity, MobEffectInstance effectInstance, DamageSource source, float baseAmount) {
        if (source.is(Tags.DamageTypes.IS_MAGIC)) {
            return baseAmount / (2F * (effectInstance.getAmplifier() + 1F));
        }
        return baseAmount;
    }
}
