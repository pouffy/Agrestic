/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.mob_effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.pouffydev.krystal_core.content.effect.ExtendedMobEffect;
import io.github.pouffy.agrestic.common.effect.AgresticEffect;
import io.github.pouffy.agrestic.common.effect.AgresticEffectHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MobEffectInstance.class)
public class MobEffectInstanceMixin implements AgresticEffectHolder {
    @Unique
    Object agrestic$data;

    @WrapOperation(
            method = {"tick"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffect;applyEffectTick(Lnet/minecraft/world/entity/LivingEntity;I)Z"
            )}
    )
    private boolean onEffectTick(MobEffect effect, LivingEntity entity, int amplifier, Operation<Boolean> original) {
        if (effect instanceof AgresticEffect agresticEffect) {
            return agresticEffect.tick(entity, (MobEffectInstance) (Object) this, amplifier);
        } else {
            return original.call(effect, entity, amplifier);
        }
    }

    @WrapOperation(
            method = {"tick"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffect;shouldApplyEffectTickThisTick(II)Z"
            )}
    )
    private boolean checkEffectTick(MobEffect effect, int duration, int amplifier, Operation<Boolean> original, @Local(argsOnly = true) LivingEntity entity) {
        if (effect instanceof AgresticEffect agresticEffect) {
            return agresticEffect.shouldTickEffect((MobEffectInstance) (Object) this, entity, duration, amplifier);
        } else {
            return original.call(effect, duration, amplifier);
        }
    }

    public Object agrestic$getExtendedMobEffectData() {
        return this.agrestic$data;
    }

    public void agrestic$setExtendedMobEffectData(Object data) {
        this.agrestic$data = data;
    }
}
