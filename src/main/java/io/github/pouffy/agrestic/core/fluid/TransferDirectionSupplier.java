/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.fluid;

import slimeknights.mantle.fluid.transfer.IFluidContainerTransfer;

public interface TransferDirectionSupplier {
    IFluidContainerTransfer.TransferDirection getTransferDirection();
}
