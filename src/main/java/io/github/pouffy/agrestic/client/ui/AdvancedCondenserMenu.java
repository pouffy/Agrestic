/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.client.ui;

import io.github.pouffy.agrestic.client.AgresticSprites;
import io.github.pouffy.agrestic.client.ui.slot.CondenserResultSlot;
import io.github.pouffy.agrestic.client.ui.slot.FuelSlot;
import io.github.pouffy.agrestic.common.block.entity.AdvancedCondenserBlockEntity;
import io.github.pouffy.agrestic.init.AgresticMenuTypes;
import io.github.pouffy.agrestic.init.AgresticRecipeTypes;
import lombok.Getter;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;

import java.util.Objects;

public class AdvancedCondenserMenu extends AbstractContainerMenu {
    private final Container inventory;
    private final ContainerData data;
    @Getter
    public final AdvancedCondenserBlockEntity blockEntity;

    @Getter
    private final Container container;

    public AdvancedCondenserMenu(int syncId, Inventory playerInventory, final FriendlyByteBuf data) {
        this(syncId, playerInventory, getBlockEntity(playerInventory, data), new SimpleContainerData(4));
    }

    public AdvancedCondenserMenu(int syncId, Inventory playerInventory, AdvancedCondenserBlockEntity blockEntity, ContainerData data) {
        super(AgresticMenuTypes.ADVANCED_CONDENSER.get(), syncId);
        this.inventory = blockEntity;
        this.blockEntity = blockEntity;
        this.data = data;

        container = new SimpleContainer(7);

        this.addSlot(new SlotItemHandler(blockEntity.getSideInv(), 0, 27, 10));
        this.addSlot(new SlotItemHandler(blockEntity.getSideInv(), 1, 27, 35));
        this.addSlot(new SlotItemHandler(blockEntity.getSideInv(), 2, 27, 59));
        this.addSlot(new FuelSlot(blockEntity.getBackInv(), 0, 66, 62, this::isFuel));
        this.addSlot(new SlotItemHandler(blockEntity.getBackInv(), 1, 105, 7));
        this.addSlot(new SlotItemHandler(blockEntity.getTopInv(), 0, 66, 7));
        this.addSlot(new CondenserResultSlot(blockEntity.getBottomInv(), 0, 105, 35, playerInventory.player));

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        this.addDataSlots(data);
    }

    private static AdvancedCondenserBlockEntity getBlockEntity(final Inventory playerInventory, final FriendlyByteBuf data) {
        Objects.requireNonNull(playerInventory, "playerInventory cannot be null");
        Objects.requireNonNull(data, "data cannot be null");
        final BlockEntity blockEntity = playerInventory.player.level().getBlockEntity(data.readBlockPos());
        if (blockEntity instanceof AdvancedCondenserBlockEntity advancedCondenser) {
            return advancedCondenser;
        }
        throw new IllegalStateException("Block entity is not correct! " + blockEntity);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack originalStack = slot.getItem();
            itemstack = originalStack.copy();
            if (index < inventory.getContainerSize()) {
                if (!this.moveItemStackTo(originalStack, 7, slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (isFuel(originalStack)) {
                    if (!this.moveItemStackTo(originalStack, 3, 4, false))
                        return ItemStack.EMPTY;
                } else if (!this.moveItemStackTo(originalStack, 0, 3, false) || !this.moveItemStackTo(originalStack, 3, 4, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (originalStack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (originalStack.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, originalStack);
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return inventory.stillValid(player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide) {
            this.clearContainer(player, container);
        }
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; i++) {
            for (int l = 0; l < 9; l++) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 85 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; i++) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 143));
        }
    }

    public int getCondensingTime() {
        return this.data.get(0);
    }

    protected boolean isFuel(ItemStack stack) {
        return stack.getBurnTime(AgresticRecipeTypes.CONDENSING.get()) > 0;
    }

    public boolean isLit() {
        return this.data.get(2) > 0;
    }

    public float getLitProgress() {
        int i = this.data.get(3);
        if (i == 0) {
            i = 200;
        }

        return Mth.clamp((float)this.data.get(2) / (float)i, 0.0F, 1.0F);
    }

    public int getScaledArrowProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int arrowProgressWidth = AgresticSprites.ADV_ALCHEMY_ARROW.width;
        return (maxProgress == 0 || progress == 0) ? 0 : progress * arrowProgressWidth / maxProgress;
    }
}
