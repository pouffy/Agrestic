/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.item;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class AgresticItemContainer extends ItemStackHandler {
    private final BiConsumer<Integer, ItemStack> updateCallback;
    private boolean forbidInsertion = false;
    private boolean forbidExtraction = false;

    public AgresticItemContainer() {
        this(1, (slot, stack) -> {});
    }

    public AgresticItemContainer(int size, BiConsumer<Integer, ItemStack> updateCallback) {
        super(size);
        this.updateCallback = updateCallback;
    }

    public AgresticItemContainer(NonNullList<ItemStack> stacks, BiConsumer<Integer, ItemStack> updateCallback) {
        super(stacks);
        this.updateCallback = updateCallback;
    }

    public AgresticItemContainer forbidInsertion() {
        this.forbidInsertion = true;
        return this;
    }

    public AgresticItemContainer forbidExtraction() {
        this.forbidExtraction = true;
        return this;
    }

    public boolean canInsert() {
        return !this.forbidInsertion;
    }

    public boolean canExtract() {
        return !this.forbidExtraction;
    }

    public void setStackInSlot(int slot, ItemStack stack) {
        this.validateSlotIndex(slot);
        this.stacks.set(slot, stack);
        this.onContentsChanged(slot);
    }

    public boolean canInsert(int slot, ItemStack stack) {
        if (forbidInsertion) return false;
        return canForceInsert(slot, stack);
    }

    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (forbidInsertion)
            return stack;
        return forceInsertItem(slot, stack, simulate);
    }

    public boolean canForceInsert(int slot, ItemStack stack) {
        if (stack.isEmpty() || !this.isItemValid(slot, stack)) return false;
        this.validateSlotIndex(slot);
        ItemStack existing = this.stacks.get(slot);
        int limit = this.getStackLimit(slot, stack);
        if (limit <= 0) return false;
        if (!existing.isEmpty()) {
            return ItemStack.isSameItemSameComponents(stack, existing) && existing.getCount() + stack.getCount() <= limit;
        } else {
            return stack.getCount() <= limit;
        }
    }

    public ItemStack forceInsertItem(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        } else if (!this.isItemValid(slot, stack)) {
            return stack;
        } else {
            this.validateSlotIndex(slot);
            ItemStack existing = this.stacks.get(slot);
            int limit = this.getStackLimit(slot, stack);
            if (!existing.isEmpty()) {
                if (!ItemStack.isSameItemSameComponents(stack, existing)) {
                    return stack;
                }

                limit -= existing.getCount();
            }

            if (limit <= 0) {
                return stack;
            } else {
                boolean reachedLimit = stack.getCount() > limit;
                if (!simulate) {
                    if (existing.isEmpty()) {
                        this.stacks.set(slot, reachedLimit ? stack.copyWithCount(limit) : stack);
                    } else {
                        existing.grow(reachedLimit ? limit : stack.getCount());
                    }

                    this.onContentsChanged(slot);
                }

                return reachedLimit ? stack.copyWithCount(stack.getCount() - limit) : ItemStack.EMPTY;
            }
        }
    }

    public boolean canExtract(int slot, int amount) {
        if (forbidExtraction) return false;
        return canForceExtract(slot, amount);
    }

    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (forbidExtraction)
            return ItemStack.EMPTY;
        return forceExtractItem(slot, amount, simulate);
    }

    public boolean canForceExtract(int slot, int amount) {
        if (amount == 0) return false;
        this.validateSlotIndex(slot);
        ItemStack existing = this.stacks.get(slot);
        return !existing.isEmpty();
    }

    public ItemStack forceExtractItem(int slot, int amount, boolean simulate) {
        if (amount == 0) {
            return ItemStack.EMPTY;
        } else {
            this.validateSlotIndex(slot);
            ItemStack existing = this.stacks.get(slot);
            if (existing.isEmpty()) {
                return ItemStack.EMPTY;
            } else {
                int toExtract = Math.min(amount, existing.getMaxStackSize());
                if (existing.getCount() <= toExtract) {
                    if (!simulate) {
                        this.stacks.set(slot, ItemStack.EMPTY);
                        this.onContentsChanged(slot);
                        return existing;
                    } else {
                        return existing.copy();
                    }
                } else {
                    if (!simulate) {
                        this.stacks.set(slot, existing.copyWithCount(existing.getCount() - toExtract));
                        this.onContentsChanged(slot);
                    }

                    return existing.copyWithCount(toExtract);
                }
            }
        }
    }

    protected void onContentsChanged(int slot) {
        updateCallback.accept(slot, getStackInSlot(slot));
    }

    public void clear() {
        for (int i = 0; i < this.getSlots(); i++) {
            this.stacks.set(i, ItemStack.EMPTY);
        }
    }

    public boolean isEmpty() {
        for (int i = 0; i < this.getSlots(); i++) {
            if (!this.stacks.get(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public List<ItemStack> getStacks() {
        return this.stacks;
    }
}
