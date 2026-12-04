/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.item;

import io.github.pouffy.agrestic.core.fluid.AgresticFluidTank;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class DisplayedItemContainer implements IItemHandler, IItemHandlerModifiable, INBTSerializable<CompoundTag> {
    protected NonNullList<DisplayedItemStack> stacks;

    private final BiConsumer<Integer, ItemStack> updateCallback;
    private boolean forbidInsertion = false;
    private boolean forbidExtraction = false;

    public DisplayedItemContainer() {
        this(1, (slot, stack) -> {});
    }

    public DisplayedItemContainer(int size, BiConsumer<Integer, ItemStack> updateCallback) {
        this.stacks = NonNullList.withSize(size, DisplayedItemStack.EMPTY);
        this.updateCallback = updateCallback;
    }

    public DisplayedItemContainer(NonNullList<DisplayedItemStack> stacks, BiConsumer<Integer, ItemStack> updateCallback) {
        this.stacks = stacks;
        this.updateCallback = updateCallback;
    }

    public DisplayedItemContainer forbidInsertion() {
        this.forbidInsertion = true;
        return this;
    }

    public DisplayedItemContainer forbidExtraction() {
        this.forbidExtraction = true;
        return this;
    }

    public boolean canInsert() {
        return !this.forbidInsertion;
    }

    public boolean canExtract() {
        return !this.forbidExtraction;
    }

    public void setSize(int size) {
        this.stacks = NonNullList.withSize(size, DisplayedItemStack.EMPTY);
    }

    public void setStackInSlot(int slot, ItemStack stack) {
        this.validateSlotIndex(slot);
        DisplayedItemStack old = this.stacks.get(slot);

        this.stacks.set(slot, new DisplayedItemStack(stack));
        this.onContentsChanged(slot);
    }

    public int getSlots() {
        return this.stacks.size();
    }

    public ItemStack getStackInSlot(int slot) {
        return getDisplayedInSlot(slot).stack;
    }

    public DisplayedItemStack getDisplayedInSlot(int slot) {
        this.validateSlotIndex(slot);
        return this.stacks.get(slot);
    }

    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (forbidInsertion)
            return stack;
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        } else if (!this.isItemValid(slot, stack)) {
            return stack;
        } else {
            this.validateSlotIndex(slot);
            ItemStack existing = this.stacks.get(slot).stack;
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
                        this.stacks.set(slot, new DisplayedItemStack(reachedLimit ? stack.copyWithCount(limit) : stack));
                    } else {
                        existing.grow(reachedLimit ? limit : stack.getCount());
                    }

                    this.onContentsChanged(slot);
                }

                return reachedLimit ? stack.copyWithCount(stack.getCount() - limit) : ItemStack.EMPTY;
            }
        }
    }

    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (forbidExtraction)
            return ItemStack.EMPTY;
        if (amount == 0) {
            return ItemStack.EMPTY;
        } else {
            this.validateSlotIndex(slot);
            ItemStack existing = this.stacks.get(slot).stack;
            if (existing.isEmpty()) {
                return ItemStack.EMPTY;
            } else {
                int toExtract = Math.min(amount, existing.getMaxStackSize());
                if (existing.getCount() <= toExtract) {
                    if (!simulate) {
                        this.stacks.set(slot, DisplayedItemStack.EMPTY);
                        this.onContentsChanged(slot);
                        return existing;
                    } else {
                        return existing.copy();
                    }
                } else {
                    if (!simulate) {
                        this.stacks.set(slot, new DisplayedItemStack(existing.copyWithCount(existing.getCount() - toExtract)));
                        this.onContentsChanged(slot);
                    }

                    return existing.copyWithCount(toExtract);
                }
            }
        }
    }

    public int getSlotLimit(int slot) {
        return 99;
    }

    protected int getStackLimit(int slot, ItemStack stack) {
        return Math.min(this.getSlotLimit(slot), stack.getMaxStackSize());
    }

    public boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }

    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        ListTag nbtTagList = new ListTag();

        for(int i = 0; i < this.stacks.size(); ++i) {
            if (!this.stacks.get(i).isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putInt("Slot", i);
                nbtTagList.add(this.stacks.get(i).serializeNBT(provider, itemTag));
            }
        }

        CompoundTag nbt = new CompoundTag();
        nbt.put("Items", nbtTagList);
        nbt.putInt("Size", this.stacks.size());
        return nbt;
    }

    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
        this.setSize(nbt.contains("Size", 3) ? nbt.getInt("Size") : this.stacks.size());
        ListTag tagList = nbt.getList("Items", 10);

        for(int i = 0; i < tagList.size(); ++i) {
            CompoundTag itemTags = tagList.getCompound(i);
            int slot = itemTags.getInt("Slot");
            if (slot >= 0 && slot < this.stacks.size()) {
                DisplayedItemStack.read(provider, itemTags).ifPresent((stack) -> this.stacks.set(slot, stack));
            }
        }

        this.onLoad();
    }

    protected void validateSlotIndex(int slot) {
        if (slot < 0 || slot >= this.stacks.size()) {
            throw new RuntimeException("Slot " + slot + " not in valid range - [0," + this.stacks.size() + ")");
        }
    }

    protected void onLoad() {
    }

    protected void onContentsChanged(int slot) {
        updateCallback.accept(slot, getStackInSlot(slot));
    }
}
