/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.effect.IronSkin;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class AgresticAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Agrestic.MODID);

    public static final Supplier<AttachmentType<IronSkin>> IRON_SKIN = ATTACHMENT_TYPES.register(
            "iron_skin", () -> AttachmentType.builder(() -> new IronSkin(false)).serialize(IronSkin.CODEC).sync(IronSkin.STREAM_CODEC).build()
    );

    public static void init(IEventBus modEventBus) {
        ATTACHMENT_TYPES.register(modEventBus);
    }
}
