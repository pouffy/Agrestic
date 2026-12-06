/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.mob_effect.client;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.pouffy.agrestic.common.effect.AgresticEffect;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(EffectRenderingInventoryScreen.class)
public class EffectRenderingInventoryScreenMixin {
    @Shadow
    private static final ResourceLocation EFFECT_BACKGROUND_LARGE_SPRITE = ResourceLocation.withDefaultNamespace("container/inventory/effect_background_large");
    @Shadow
    private static final ResourceLocation EFFECT_BACKGROUND_SMALL_SPRITE = ResourceLocation.withDefaultNamespace("container/inventory/effect_background_small");

    @Inject(
            method = {"getEffectName"},
            at = {@At("HEAD")},
            cancellable = true
    )
    private void getEffectName(MobEffectInstance effectInstance, CallbackInfoReturnable<Component> callback) {
        Object var4 = effectInstance.getEffect().value();
        if (var4 instanceof AgresticEffect agresticEffect) {
            callback.setReturnValue(agresticEffect.getDisplayName(effectInstance));
        }
    }

    @ModifyArg(
            method = {"renderBackgrounds"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"
            ),
            index = 0
    )
    private ResourceLocation renderBackgrounds(ResourceLocation sprite, @Local MobEffectInstance effect, @Local(argsOnly = true) Iterable<MobEffectInstance> effects) {
        List<Holder<MobEffect>> effects2 = new ArrayList<>();

        for(MobEffectInstance instance : effects) {
            effects2.add(instance.getEffect());
        }

        Holder<MobEffect> var8 = effect.getEffect();
        if (var8 instanceof AgresticEffect agresticEffect) {
            if (sprite.equals(EFFECT_BACKGROUND_LARGE_SPRITE)) {
                return agresticEffect.getInventoryBackground().getFirst();
            }

            if (sprite.equals(EFFECT_BACKGROUND_SMALL_SPRITE)) {
                return agresticEffect.getInventoryBackground().getSecond();
            }
        }

        return sprite;
    }
}
