/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.event;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.AgresticConfig;
import io.github.pouffy.agrestic.init.AgresticAttachmentTypes;
import io.github.pouffy.agrestic.init.AgresticEffects;
import io.github.pouffy.agrestic.network.LoginMessagePayload;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = Agrestic.MODID)
public class PlayerEvents {

    @SubscribeEvent
    public static void finishUsingItem(final LivingEntityUseItemEvent.Finish event) {
        LivingEntity entity = event.getEntity();
        RandomSource random = entity.getRandom();
        if (event.getItem().is(Items.HONEY_BOTTLE) && AgresticConfig.COMMON.honeyRegeneration.getAsBoolean()) {
            entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 75, 0, false, false, true));
        }
        MobEffectInstance tipsyEffect = entity.getEffect(AgresticEffects.TIPSY);
        if (tipsyEffect != null && !entity.level().isClientSide) {
            ItemStack stack = event.getItem();
            if (stack.has(DataComponents.POTION_CONTENTS) && stack.get(DataComponents.POTION_CONTENTS).potion().orElse(null) == Potions.WATER) {
                int duration = tipsyEffect.getDuration();
                int amplifier = tipsyEffect.getAmplifier();
                if (random.nextFloat() < 0.1F) {
                    amplifier--;
                } else {
                    duration -= (random.nextInt(800) + 200);
                }
                entity.removeEffect(AgresticEffects.TIPSY);
                if (amplifier >= 0 && duration > 0) {
                    entity.addEffect(new MobEffectInstance(AgresticEffects.TIPSY, duration, amplifier, tipsyEffect.isAmbient(), tipsyEffect.isVisible()));
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        PacketDistributor.sendToPlayer(player, new LoginMessagePayload());
    }

    @SubscribeEvent
    public static void onPlayerTrack(PlayerEvent.StartTracking event) {
        if (event.getTarget().hasData(AgresticAttachmentTypes.IRON_SKIN)) {
            event.getTarget().syncData(AgresticAttachmentTypes.IRON_SKIN);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity().hasData(AgresticAttachmentTypes.IRON_SKIN)) {
            event.getEntity().syncData(AgresticAttachmentTypes.IRON_SKIN);
        }
    }
}
