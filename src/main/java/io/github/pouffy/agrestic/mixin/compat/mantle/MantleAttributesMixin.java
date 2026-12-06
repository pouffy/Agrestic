/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin.compat.mantle;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.mantle.registration.MantleAttributes;

@Mixin(value = MantleAttributes.class, remap = false)
public class MantleAttributesMixin {

    @WrapOperation(method = "blockDrops(Lnet/neoforged/neoforge/event/level/BlockDropsEvent;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getAttributeValue(Lnet/minecraft/core/Holder;)D"))
    private static double fixAttributeCheck(LivingEntity instance, Holder<Attribute> attribute, Operation<Double> original) {
        if (instance.getType() == EntityType.PLAYER) {
            return instance.getAttributeValue(attribute);
        }
        return 1;
    }
}
