/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.item;

import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import static net.minecraft.world.item.ItemStack.matches;

public class DisplayedItemStack {
    public static final DisplayedItemStack EMPTY = new DisplayedItemStack();

    private static final Random R = new Random();

    public ItemStack stack;
    public int angle;

    private DisplayedItemStack() {
        this.stack = ItemStack.EMPTY;
    }

    public DisplayedItemStack(ItemStack stack) {
        this.stack = stack;
        boolean centered = stack.is(AgresticTags.RENDER_UPRIGHT);
        this.angle = centered ? 180 : R.nextInt(360);
    }

    public DisplayedItemStack(ItemStack stack, int angle) {
        this.stack = stack;
        this.angle = angle;
    }

    public boolean isEmpty() {
        return this.stack.isEmpty();
    }

    public DisplayedItemStack copy() {
        DisplayedItemStack copy = new DisplayedItemStack(stack.copy());
        copy.angle = angle;
        return copy;
    }

    public CompoundTag serializeNBT(HolderLookup.Provider registries, CompoundTag nbt) {
        CompoundTag tag = new CompoundTag();
        tag.put("Item", stack.save(registries, nbt));
        tag.putInt("Angle", angle);
        return tag;
    }

    public static Optional<DisplayedItemStack> read(HolderLookup.Provider registries, CompoundTag nbt) {
        Optional<ItemStack> itemStack = ItemStack.parse(registries, nbt.getCompound("Item"));
        if (itemStack.isEmpty()) {
            return Optional.empty();
        }
        DisplayedItemStack stack = new DisplayedItemStack(itemStack.get());
        stack.angle = nbt.getInt("Angle");
        return Optional.of(stack);
    }

    public static boolean listMatches(List<DisplayedItemStack> list, List<DisplayedItemStack> other) {
        if (list.size() != other.size()) {
            return false;
        } else {
            for(int i = 0; i < list.size(); ++i) {
                if (!matches(list.get(i).stack, other.get(i).stack) || list.get(i).angle != other.get(i).angle) {
                    return false;
                }
            }

            return true;
        }
    }
}
