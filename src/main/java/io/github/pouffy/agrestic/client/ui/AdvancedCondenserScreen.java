/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.client.ui;

import com.mojang.blaze3d.systems.RenderSystem;
import io.github.pouffy.agrestic.client.AgresticSprites;
import io.github.pouffy.agrestic.core.IFluidTankScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import org.jspecify.annotations.Nullable;

public class AdvancedCondenserScreen extends AbstractContainerScreen<AdvancedCondenserMenu> implements IFluidTankScreen {

    private FluidWidget fluid;

    public AdvancedCondenserScreen(AdvancedCondenserMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderFg(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    public void renderFg(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        fluid.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    protected void init() {
        super.init();
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        fluid = FluidWidget.builder(menu.getBlockEntity().getTank(), this)
                .bounds(i + 133, j + 27, 16, 32)
                .posSupplier(() -> menu.getBlockEntity().getBlockPos())
                .build();
        addWidget(fluid);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float v, int i, int i1) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, AgresticSprites.ADVANCED_CONDENSER.location);

        AgresticSprites.BLANK_CONTAINER.blitWithInventory(guiGraphics, this.leftPos, this.topPos);

        AgresticSprites.ADV_ALCHEMY_ARROW_BASE_MOD.blit(guiGraphics, this.leftPos + 44, this.topPos + 18);
        AgresticSprites.ADV_ALCHEMY_ARROW_BASE.blit(guiGraphics, this.leftPos + 44, this.topPos + 18);
        AgresticSprites.ADV_ALCHEMY_ARROW_BASE_TWO.blit(guiGraphics, this.leftPos + 44, this.topPos + 18);
        AgresticSprites.ADV_ALCHEMY_ARROW_BASE_THREE.blit(guiGraphics, this.leftPos + 44, this.topPos + 18);

        AgresticSprites.LIT_BASE.blit(guiGraphics, this.leftPos + 66, this.topPos + 45);

        AgresticSprites.BIG_SLOT.blit(guiGraphics, this.leftPos + 100, this.topPos + 30);
        AgresticSprites.TANK.blit(guiGraphics, this.leftPos + 132, this.topPos + 26);

        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 26, this.topPos + 9);
        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 26, this.topPos + 34);
        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 26, this.topPos + 58);

        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 65, this.topPos + 61);
        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 104, this.topPos + 6);
        AgresticSprites.SLOT.blit(guiGraphics, this.leftPos + 65, this.topPos + 6);

        renderProgress(guiGraphics, this.leftPos, this.topPos);
    }

    private void renderProgress(GuiGraphics guiGraphics, int x, int y) {
        int i = this.leftPos;
        int j = this.topPos;
        int m = this.menu.getCondensingTime();
        if (m > 0) {
            AgresticSprites.ADV_ALCHEMY_ARROW_MOD.blit(guiGraphics, x + 44, y + 17, 0, 0, menu.getScaledArrowProgress(), AgresticSprites.ADV_ALCHEMY_ARROW_MOD.height);
            AgresticSprites.ADV_ALCHEMY_ARROW.blit(guiGraphics, x + 44, y + 17, 0, 0, menu.getScaledArrowProgress(), AgresticSprites.ADV_ALCHEMY_ARROW.height);
            AgresticSprites.ADV_ALCHEMY_ARROW_TWO.blit(guiGraphics, x + 44, y + 17, 0, 0, menu.getScaledArrowProgress(), AgresticSprites.ADV_ALCHEMY_ARROW_TWO.height);
            AgresticSprites.ADV_ALCHEMY_ARROW_THREE.blit(guiGraphics, x + 44, y + 17, 0, 0, menu.getScaledArrowProgress(), AgresticSprites.ADV_ALCHEMY_ARROW_THREE.height);
        }
        if (this.menu.isLit()) {
            int l = Mth.ceil(this.menu.getLitProgress() * (AgresticSprites.LIT.height - 1)) + 1;
            AgresticSprites.LIT.blit(guiGraphics, this.leftPos + 66, this.topPos + 45 + AgresticSprites.LIT.width - l, 0, AgresticSprites.LIT.width - l, AgresticSprites.LIT.width, l);
        }
    }

    @Override
    public @Nullable FluidLocation getFluidUnderMouse(int mouseX, int mouseY) {
        int checkX = mouseX - leftPos;
        int checkY = mouseY - topPos;
        return fluid.getFluidUnderMouse(checkX, checkY);
    }
}
