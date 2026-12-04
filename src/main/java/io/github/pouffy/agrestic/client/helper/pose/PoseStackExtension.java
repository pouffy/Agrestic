/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.client.helper.pose;

import com.mojang.blaze3d.vertex.PoseStack;

/**
 * An extension interface for {@link PoseStack} that provides a {@link PoseTransformStack} wrapper.
 * <br>
 * Each PoseStack lazily creates and saves a wrapper instance. This wrapper is cached and reused for all future calls.
 */
public interface PoseStackExtension {
    /**
     * @return The {@link PoseTransformStack} wrapper for this {@link PoseStack}.
     */
    PoseTransformStack flywheel$transformStack();
}
