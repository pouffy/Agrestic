/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.mob_effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.pouffy.agrestic.common.effect.AgresticEffect;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Consumer;

@Mixin(Player.class)
public class PlayerMixin {

    @WrapOperation(
            method = {"actuallyHurt"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;getDamageAfterMagicAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F"
            )}
    )
    private float onIncomingAttack(Player entity, DamageSource damageSource, float damage, Operation<Float> original) {
        if (!damageSource.is(DamageTypeTags.BYPASSES_EFFECTS)) {
            damage = this.agrestic$handlePlayerDamage(entity, damageSource, damage);
        }
        return original.call(entity, damageSource, damage);
    }

    @Unique
    private float agrestic$handlePlayerDamage(Player victim, DamageSource damageSource, float damage) {
        List<Consumer<Float>> attackerCallbacks = new ObjectArrayList<>();
        List<Consumer<Float>> victimCallbacks = new ObjectArrayList<>();
        Entity var7 = damageSource.getEntity();
        if (var7 instanceof LivingEntity attacker) {
            for(MobEffectInstance instance : attacker.getActiveEffects()) {
                Object var10 = instance.getEffect().value();
                if (var10 instanceof AgresticEffect agresticEffect) {
                    damage = agresticEffect.modifyOutgoingAttackDamage(attacker, victim, instance, damageSource, damage);
                    attackerCallbacks.add((dmg) -> agresticEffect.afterOutgoingAttack(attacker, victim, instance, damageSource, dmg));
                }
            }
        }

        for(MobEffectInstance instance : victim.getActiveEffects()) {
            Object var19 = instance.getEffect().value();
            if (var19 instanceof AgresticEffect agresticEffect) {
                damage = agresticEffect.modifyIncomingAttackDamage(victim, instance, damageSource, damage);
                victimCallbacks.add((dmg) -> agresticEffect.afterIncomingAttack(victim, instance, damageSource, dmg));
            }
        }

        if (damage > 0.0F) {
            for(Consumer<Float> consumer : attackerCallbacks) {
                consumer.accept(damage);
            }

            for(Consumer<Float> consumer : victimCallbacks) {
                consumer.accept(damage);
            }
        }

        return damage;
    }

    @Inject(
            method = {"hurt"},
            at = {@At("HEAD")},
            cancellable = true
    )
    private void checkIncomingAttack(DamageSource damageSource, float damage, CallbackInfoReturnable<Boolean> callback) {
        if (this.agrestic$checkEffectAttackCancellation((LivingEntity) (Object) this, damageSource, damage)) {
            callback.setReturnValue(false);
        }
    }

    @Unique
    private boolean agrestic$checkEffectAttackCancellation(LivingEntity victim, DamageSource damageSource, float damage) {
        for(MobEffectInstance instance : victim.getActiveEffects()) {
            Object var7 = instance.getEffect().value();
            if (var7 instanceof AgresticEffect agresticEffect) {
                if (!agresticEffect.beforeIncomingAttack(victim, instance, damageSource, damage)) {
                    return true;
                }
            }
        }

        return false;
    }
}
