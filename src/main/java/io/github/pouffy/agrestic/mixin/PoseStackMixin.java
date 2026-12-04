/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.pouffy.agrestic.client.helper.pose.PoseStackExtension;
import io.github.pouffy.agrestic.client.helper.pose.PoseTransformStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PoseStack.class)
abstract class PoseStackMixin implements PoseStackExtension {
    @Unique
    private PoseTransformStack flywheel$wrapper;

    @Override
    public PoseTransformStack flywheel$transformStack() {
        if (flywheel$wrapper == null) {
            // Thread safety: bless you if you're calling this from multiple threads, but as there is no state
            // associated with the wrapper itself it's fine if we create multiple instances and one wins.
            flywheel$wrapper = new PoseTransformStack((PoseStack) (Object) this);
        }
        return flywheel$wrapper;
    }
}
