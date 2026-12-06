/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.core.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;

public record RollableResult(ItemStack stack, float chance) {
    public static final RollableResult EMPTY = new RollableResult(ItemStack.EMPTY, 1.0F);
    public static final Codec<RollableResult> CODEC = RecordCodecBuilder.create((inst) -> inst.group(
            ItemStack.CODEC.fieldOf("item").forGetter(RollableResult::stack),
            Codec.FLOAT.optionalFieldOf("chance", 1.0F).forGetter(RollableResult::chance)
    ).apply(inst, RollableResult::new));

    public ItemStack rollOutput(RandomSource random, int fortuneLevel) {
        int outputAmount = this.stack.getCount();

        for(int roll = 0; roll < this.stack.getCount(); ++roll) {
            if (random.nextFloat() > this.chance + (float)fortuneLevel) {
                --outputAmount;
            }
        }

        if (outputAmount == 0) {
            return ItemStack.EMPTY;
        } else {
            ItemStack out = this.stack.copy();
            out.setCount(outputAmount);
            return out;
        }
    }

    public void write(RegistryFriendlyByteBuf buffer) {
        ItemStack.STREAM_CODEC.encode(buffer, this.stack());
        buffer.writeFloat(this.chance());
    }

    public static RollableResult read(RegistryFriendlyByteBuf buffer) {
        return new RollableResult(ItemStack.STREAM_CODEC.decode(buffer), buffer.readFloat());
    }
}
