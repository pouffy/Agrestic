/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.event;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.VersionHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import static io.github.pouffy.agrestic.Agrestic.isDevelopmentEnvironment;

@EventBusSubscriber(modid = Agrestic.MODID)
public class PlayerEvents {

    @SubscribeEvent
    public static void finishUsingItem(final LivingEntityUseItemEvent.Finish event) {
        if (event.getItem().is(Items.HONEY_BOTTLE)) {
            event.getEntity().addEffect(new MobEffectInstance(MobEffects.REGENERATION, 75, 0, false, false, true));
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!isDevelopmentEnvironment && VersionHandler.suspiciousStatus()) {
            player.sendSystemMessage(Component.literal("[1/3] Dev build of Agrestic detected!").withStyle(ChatFormatting.DARK_RED));
            player.sendSystemMessage(Component.literal("You are using dev build %s outside of a dev environment.".formatted(VersionHandler.getCurrentVersion())).withStyle(ChatFormatting.DARK_RED));
            player.sendSystemMessage(Component.literal("I will not stop you from using this build, but please consider obtaining builds legitimately.").withStyle(ChatFormatting.DARK_RED));
        } else {
            player.sendSystemMessage(Component.literal("[1/3] Thank you for your support!").withStyle(ChatFormatting.GREEN));
        }
        player.sendSystemMessage(Component.literal("[2/3] Agrestic is currently in alpha. Expect bugs and changes on each update.").withStyle(ChatFormatting.RED));
        checkForUpdate(player);
    }

    private static void checkForUpdate(ServerPlayer player) {
        Component message = switch (VersionHandler.getStatus()) {
            case UP_TO_DATE, BETA -> Component.literal("Agrestic is up to date! (%s)".formatted(VersionHandler.getCurrentVersion())).withStyle(ChatFormatting.GREEN);
            case OUTDATED, BETA_OUTDATED -> Component.literal("New version of Agrestic is available (%s). Get it here: %s".formatted(VersionHandler.getTarget().toString(), VersionHandler.getChanges())).withStyle(ChatFormatting.DARK_GREEN);
            case AHEAD -> Component.literal("Dev build of Agrestic detected.").withStyle(ChatFormatting.LIGHT_PURPLE);
            default -> Component.literal("Failed to retrieve Agrestic version check. You might not be connected to the internet.").withStyle(ChatFormatting.GRAY);
        };
        player.sendSystemMessage(Component.literal("[3/3] ").setStyle(message.getStyle()).append(message));
    }
}
