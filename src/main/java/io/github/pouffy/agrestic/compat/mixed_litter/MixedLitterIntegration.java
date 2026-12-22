/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.compat.mixed_litter;

import dev.tazer.mixed_litter.RemodelRegistry;
import dev.tazer.mixed_litter.VariantUtil;
import io.github.pouffy.agrestic.compat.CompatManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class MixedLitterIntegration {

    public static boolean isRemodeled(LivingEntity entity) {
        if (CompatManager.MIXED_LITTER.isLoaded()) return LoadedOnly.isRemodeled(entity);
        return false;
    }

    public static ResourceLocation resolveVariantTexture(LivingEntity entity, ResourceLocation value) {
        if (CompatManager.MIXED_LITTER.isLoaded()) return LoadedOnly.resolveVariantTexture(entity, value);
        return value;
    }

    public static class LoadedOnly {
        public static boolean isRemodeled(LivingEntity entity) {
            ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
            String entityKey = id.toString();
            String remodel = RemodelRegistry.remodelFor(entityKey);
            return remodel != null;
        }

        public static ResourceLocation resolveVariantTexture(LivingEntity entity, ResourceLocation value) {
            if (entity == null) return value;
            boolean remodelActive = RemodelRegistry.remodelActive(entity.getType());
            return VariantUtil.resolveTexture(entity, value, remodelActive);
        }
    }
}
