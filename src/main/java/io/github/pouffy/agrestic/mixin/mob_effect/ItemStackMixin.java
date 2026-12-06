/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.mob_effect;

import com.pouffydev.krystal_core.content.effect.ExtendedMobEffect;
import io.github.pouffy.agrestic.common.effect.AgresticEffect;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    @Inject(
            method = {"finishUsingItem"},
            at = {@At("HEAD")}
    )
    public void onItemUseFinish(Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
        if (!level.isClientSide && ((DataComponentHolder)this).has(DataComponents.FOOD) && !entity.getActiveEffectsMap().isEmpty()) {
            agrestic$checkCustomCuring(entity, (ItemStack) (Object) this);
        }
    }

    @Unique
    private static void agrestic$checkCustomCuring(LivingEntity entity, ItemStack stack) {
        Set<Holder<MobEffect>> removingEffects = new ObjectOpenHashSet<>();

        for(MobEffectInstance effect : entity.getActiveEffects()) {
            Object var6 = effect.getEffect().value();
            if (var6 instanceof AgresticEffect agresticEffect) {
                if (agresticEffect.shouldCureEffect(effect, stack, entity)) {
                    removingEffects.add(effect.getEffect());
                }
            }
        }

        for(Holder<MobEffect> effect : removingEffects) {
            entity.removeEffect(effect);
        }
    }
}
