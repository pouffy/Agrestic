/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.effect;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

import javax.annotation.Nullable;

public class BlazingTrailEffect extends AgresticEffect {
    public BlazingTrailEffect() {
        super(MobEffectCategory.BENEFICIAL, 16738816);
    }

    @Override
    public boolean tick(LivingEntity entity, @Nullable MobEffectInstance effectInstance, int amplifier) {
        if (entity.level().isClientSide) return false;
        BlockState fire = amplifier > 0 ? Blocks.SOUL_FIRE.defaultBlockState() : Blocks.FIRE.defaultBlockState();
        Level world = entity.level();

        for(int i = 0; i < 4; ++i) {
            int x = Mth.floor(entity.getX() + (double)((float)(i % 2 * 2 - 1) * 0.25F));
            int y = Mth.floor(entity.getY());
            int z = Mth.floor(entity.getZ() + (double)((float)(i / 2 % 2 * 2 - 1) * 0.25F));
            BlockPos blockpos = new BlockPos(x, y, z);
            BlockState state = world.getBlockState(blockpos);
            if ((world.getBlockState(blockpos).isAir() || state.is(BlockTags.REPLACEABLE)) && fire.canSurvive(world, blockpos)) {
                world.setBlockAndUpdate(blockpos, fire);
                world.gameEvent(GameEvent.BLOCK_PLACE, blockpos, GameEvent.Context.of(entity, fire));
            }
        }
        return true;
    }

    public boolean shouldTickEffect(@Nullable MobEffectInstance effectInstance, @Nullable LivingEntity entity, int ticksRemaining, int amplifier) {
        return (ticksRemaining % 10) == 0;
    }
}
