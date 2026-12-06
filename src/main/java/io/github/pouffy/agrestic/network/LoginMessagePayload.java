/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.network;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.AgresticConfig;
import io.github.pouffy.agrestic.common.VersionHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jspecify.annotations.NonNull;

import static io.github.pouffy.agrestic.Agrestic.isDevelopmentEnvironment;
import static io.github.pouffy.agrestic.common.VersionHandler.isOfficialBuild;
import static net.neoforged.fml.VersionChecker.Status.BETA_OUTDATED;
import static net.neoforged.fml.VersionChecker.Status.OUTDATED;

public record LoginMessagePayload() implements CustomPacketPayload {
    public static final Type<LoginMessagePayload> TYPE = new Type<>(Agrestic.location("login"));

    public static final StreamCodec<RegistryFriendlyByteBuf, LoginMessagePayload> STREAM_CODEC = StreamCodec.unit(new LoginMessagePayload());

    public void handle(IPayloadContext context) {
        Player player = context.player();
        context.enqueueWork(() -> {
            boolean theft = !isOfficialBuild() && !isDevelopmentEnvironment;
            if (AgresticConfig.CLIENT.loginMessage.getAsBoolean()) {
                if (theft) {
                    sendTheftMessage(player);
                } else {
                    player.sendSystemMessage(Component.literal("[1/4] Thank you for your support!").withStyle(ChatFormatting.GREEN));
                }
                player.sendSystemMessage(Component.literal("[2/4] Agrestic is currently in alpha. Expect bugs and changes on each update.").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD).withBold(true)));
                versionNotifier(player);
                player.sendSystemMessage(Component.literal("[4/4] You can disable this message in the client config").withStyle(ChatFormatting.GREEN));
            } else {
                if (theft) {
                    sendTheftMessage(player);
                    player.sendSystemMessage(Component.literal("This message cannot be disabled").withStyle(ChatFormatting.RED));
                }
                notifyUpdate(player);
            }
        });
    }

    private static void sendTheftMessage(Player player) {
        player.sendSystemMessage(Component.literal("%sUnofficial early-access build of Agrestic detected!".formatted(AgresticConfig.CLIENT.loginMessage.getAsBoolean() ? "[1/4] " : "")).withStyle(ChatFormatting.RED));
        player.sendSystemMessage(Component.literal("You are using an unofficial early-access build (%s) outside of a dev environment.".formatted(VersionHandler.getCurrentVersion())).withStyle(ChatFormatting.RED));
        player.sendSystemMessage(Component.literal("I will not stop you from using this build, but please consider obtaining early-access builds legitimately through ").withStyle(ChatFormatting.RED)
                .append(Component.literal("Ko-fi")
                        .withStyle(Style.EMPTY.withColor(ChatFormatting.BLUE)
                                .withUnderlined(true)
                                .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://ko-fi.com/pouffy"))
                        )));
    }

    private static void versionNotifier(Player player) {
        Component message = switch (VersionHandler.getStatus()) {
            case UP_TO_DATE, BETA -> Component.literal("Agrestic is up to date! (%s)".formatted(VersionHandler.getCurrentVersion())).withStyle(ChatFormatting.GREEN);
            case OUTDATED, BETA_OUTDATED -> Component.literal("New version of Agrestic is available (%s). Get it here: %s".formatted(VersionHandler.getTarget().toString(), VersionHandler.getChanges())).withStyle(ChatFormatting.DARK_GREEN);
            case AHEAD -> Component.literal("Unofficial early-access build of Agrestic detected.").withStyle(ChatFormatting.RED);
            default -> Component.literal("Failed to retrieve Agrestic version check. You might not be connected to the internet.").withStyle(ChatFormatting.GRAY);
        };
        player.sendSystemMessage(Component.literal("[3/4] ").setStyle(message.getStyle()).append(message));
    }

    private static void notifyUpdate(Player player) {
        if (VersionHandler.getStatus() == OUTDATED || VersionHandler.getStatus() == BETA_OUTDATED) {
            player.sendSystemMessage(Component.literal("New version of Agrestic is available (%s). Get it here: %s".formatted(VersionHandler.getTarget().toString(), VersionHandler.getChanges())).withStyle(ChatFormatting.DARK_GREEN));
        }
    }

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
