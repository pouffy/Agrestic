/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.event;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.AgresticConfig;
import io.github.pouffy.agrestic.network.LoginMessagePayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = Agrestic.MODID)
public class PlayerEvents {

    @SubscribeEvent
    public static void finishUsingItem(final LivingEntityUseItemEvent.Finish event) {
        if (event.getItem().is(Items.HONEY_BOTTLE) && AgresticConfig.COMMON.honeyRegeneration.getAsBoolean()) {
            event.getEntity().addEffect(new MobEffectInstance(MobEffects.REGENERATION, 75, 0, false, false, true));
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        PacketDistributor.sendToPlayer(player, new LoginMessagePayload());
    }
}
