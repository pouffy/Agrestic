/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.mob_effect;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.pouffy.agrestic.common.effect.AgresticEffect;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.EffectCure;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Shadow
    @Final
    private Map<MobEffect, MobEffectInstance> activeEffects;

    @Shadow
    protected abstract void onEffectRemoved(MobEffectInstance var1);

    @Shadow
    public abstract Collection<MobEffectInstance> getActiveEffects();

    @WrapOperation(
            method = {"actuallyHurt"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;getDamageAfterMagicAbsorb(Lnet/minecraft/world/damagesource/DamageSource;F)F"
            )}
    )
    private float hookDamageReduction(LivingEntity entity, DamageSource damageSource, float damage, Operation<Float> original) {
        if (!damageSource.is(DamageTypeTags.BYPASSES_EFFECTS)) {
            damage = this.agrestic$handleDamageReduction(entity, damageSource, damage);
        }

        return original.call(entity, damageSource, damage);
    }

    @Unique
    private float agrestic$handleDamageReduction(LivingEntity victim, DamageSource damageSource, float damage) {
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
    private void checkCancellation(DamageSource damageSource, float damage, CallbackInfoReturnable<Boolean> callback) {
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

    @Inject(
            method = {"addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;onEffectAdded(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)V"
            )}
    )
    private void onEffectAdded(MobEffectInstance effectInstance, @Nullable Entity source, CallbackInfoReturnable<Boolean> callback) {
        Object var5 = effectInstance.getEffect().value();
        if (var5 instanceof AgresticEffect agresticEffect) {
            agresticEffect.onApplication(effectInstance, source, (LivingEntity) (Object) this, effectInstance.getAmplifier());
        }

    }

    @WrapOperation(
            method = {"addEffect(Lnet/minecraft/world/effect/MobEffectInstance;Lnet/minecraft/world/entity/Entity;)Z"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffectInstance;update(Lnet/minecraft/world/effect/MobEffectInstance;)Z"
            )}
    )
    private boolean onEffectUpdated(MobEffectInstance existingEffect, MobEffectInstance newEffect, Operation<Boolean> original) {
        Object var5 = existingEffect.getEffect().value();
        if (var5 instanceof AgresticEffect agresticEffect) {
            newEffect = agresticEffect.onReapplication(existingEffect, newEffect, (LivingEntity) (Object) this);
        }

        return original.call(existingEffect, newEffect);
    }

    @WrapOperation(
            method = {"checkTotemDeathProtection(Lnet/minecraft/world/damagesource/DamageSource;)Z"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;removeEffectsCuredBy(Lnet/neoforged/neoforge/common/EffectCure;)Z"
            )}
    )
    private boolean checkTotemUndyingClear(LivingEntity entity, EffectCure effectCure, Operation<Boolean> original) {
        if (entity.level().isClientSide()) {
            return false;
        } else {
            boolean hasRemoved = false;
            Iterator<MobEffectInstance> iterator = this.activeEffects.values().iterator();

            while(iterator.hasNext()) {
                MobEffectInstance instance = iterator.next();
                Object var8 = instance.getEffect().value();
                if (var8 instanceof AgresticEffect agresticEffect) {
                    if (!agresticEffect.shouldBeRemovedByTotemOfDeath(instance, entity)) {
                        continue;
                    }
                }

                this.onEffectRemoved(instance);
                iterator.remove();
                hasRemoved = true;
            }

            return hasRemoved;
        }
    }

    @Inject(
            method = {"removeEffect"},
            at = {@At("HEAD")}
    )
    private void removeEffect(Holder<MobEffect> effect, CallbackInfoReturnable<Boolean> callback) {
        Object var4 = effect.value();
        if (var4 instanceof AgresticEffect agresticEffect) {
            MobEffectInstance effectInstance = this.activeEffects.get(agresticEffect);
            if (effectInstance instanceof MobEffectInstanceAccessor instance && instance.hasTicksRemaining()) {
                agresticEffect.onRemove(effectInstance, (LivingEntity) (Object) this);
            }
        }
    }

    @Inject(
            method = {"onEffectRemoved"},
            at = {@At("HEAD")}
    )
    private void onEffectRemoved(MobEffectInstance effectInstance, CallbackInfo ci) {
        if (effectInstance.getEffect().value() instanceof AgresticEffect agresticEffect) {
            if (effectInstance instanceof MobEffectInstanceAccessor instance && instance.hasTicksRemaining()) {
                agresticEffect.onRemove(effectInstance, (LivingEntity) (Object) this);
            }
        }
    }

    @WrapOperation(
            method = {"removeAllEffects"},
            at = {@At(
                    value = "INVOKE",
                    target = "Ljava/util/Collection;iterator()Ljava/util/Iterator;"
            )}
    )
    private Iterator<MobEffectInstance> wrapRemoveAllEffects(final Collection<MobEffectInstance> collection, Operation<Iterator<MobEffectInstance>> original) {
        final LivingEntity entity = (LivingEntity) (Object) this;
        return new Iterator<>() {
            final Iterator<MobEffectInstance> iterator = collection.iterator();
            MobEffectInstance next = null;

            public boolean hasNext() {
                if (!this.iterator.hasNext()) {
                    return false;
                } else if (this.next != null) {
                    return true;
                } else {
                    this.next = this.iterator.next();
                    Object var2 = this.next.getEffect().value();
                    if (var2 instanceof AgresticEffect agresticEffect) {
                        if (!agresticEffect.onRemove(this.next, entity)) {
                            this.next = null;
                            return this.hasNext();
                        }
                    }

                    return true;
                }
            }

            public MobEffectInstance next() {
                if (this.next != null) {
                    MobEffectInstance nextPrev = this.next;
                    this.next = null;
                    return nextPrev;
                } else {
                    return this.iterator.next();
                }
            }

            public void remove() {
                this.iterator.remove();
            }
        };
    }

    @WrapOperation(
            method = {"tickEffects"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;onEffectRemoved(Lnet/minecraft/world/effect/MobEffectInstance;)V"
            )}
    )
    private void onEffectExpired(LivingEntity instance, MobEffectInstance effectInstance, Operation<Void> original) {
        original.call(instance, effectInstance);
        Object var5 = effectInstance.getEffect().value();
        if (var5 instanceof AgresticEffect agresticEffect) {
            agresticEffect.onExpiry(effectInstance, instance);
        }

    }

    @Inject(
            method = {"canBeAffected"},
            at = {@At("HEAD")},
            cancellable = true
    )
    private void checkEffectApplicability(MobEffectInstance effectInstance, CallbackInfoReturnable<Boolean> callback) {
        LivingEntity self = (LivingEntity) (Object) this;
        Object var5 = effectInstance.getEffect().value();
        if (var5 instanceof AgresticEffect agresticEffect) {
            if (!agresticEffect.canApply(self, effectInstance)) {
                callback.setReturnValue(false);
            }
        }

        if (!this.getActiveEffects().isEmpty()) {
            for(MobEffectInstance otherInstance : this.getActiveEffects()) {
                Object var7 = otherInstance.getEffect().value();
                if (var7 instanceof AgresticEffect agresticEffect) {
                    if (!agresticEffect.canApplyOther(self, otherInstance)) {
                        callback.setReturnValue(false);
                    }
                }
            }
        }

    }

    @WrapOperation(
            method = {"tickEffects"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/network/syncher/SynchedEntityData;get(Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
                    ordinal = 0
            )}
    )
    private <T extends List<ParticleOptions>> Object doEffectParticles(SynchedEntityData entityData, EntityDataAccessor<T> dataAcessor, Operation<T> original) {
        LivingEntity self = (LivingEntity) (Object) this;
        return self.level().isClientSide() && !this.agrestic$checkCustomEffectParticles(self) ? List.of() : original.call(entityData, dataAcessor);
    }

    @Unique
    private boolean agrestic$checkCustomEffectParticles(LivingEntity entity) {
        boolean continueVanilla = false;

        for(MobEffectInstance effect : this.activeEffects.values()) {
            Object var6 = effect.getEffect().value();
            if (var6 instanceof AgresticEffect agresticEffect) {
                if (agresticEffect.doClientSideEffectTick(effect, entity)) {
                    continue;
                }
            }

            continueVanilla = true;
        }

        return continueVanilla;
    }

    @WrapOperation(
            method = {"addAdditionalSaveData"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffectInstance;save()Lnet/minecraft/nbt/Tag;"
            )}
    )
    public Tag wrapEffectSave(MobEffectInstance instance, Operation<Tag> original) {
        Tag data = original.call(instance);
        if (data instanceof CompoundTag compoundTag) {
            Object var6 = instance.getEffect().value();
            if (var6 instanceof AgresticEffect agresticEffect) {
                agresticEffect.write(compoundTag, instance);
            }
        }

        return data;
    }

    @WrapOperation(
            method = {"readAdditionalSaveData"},
            at = {@At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/effect/MobEffectInstance;load(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/world/effect/MobEffectInstance;"
            )}
    )
    public MobEffectInstance wrapEffectLoad(CompoundTag tag, Operation<MobEffectInstance> original) {
        MobEffectInstance instance = original.call(tag);
        if (instance != null) {
            Object var5 = instance.getEffect().value();
            if (var5 instanceof AgresticEffect agresticEffect) {
                agresticEffect.read(tag, instance);
            }
        }

        return instance;
    }
}
