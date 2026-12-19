/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import io.github.pouffy.agrestic.AgresticClient;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiFunction;

public class AgresticRenderTypes {
    public static final RenderStateShard.ShaderStateShard ENTITY_GREYSCALE_SHADER = new RenderStateShard.ShaderStateShard(() -> AgresticClient.greyscaleShader);

    public static final BiFunction<ResourceLocation, Boolean, RenderType> ENTITY_GREYSCALE = Util.memoize((texture, outline) -> {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(ENTITY_GREYSCALE_SHADER)
                .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                .setTransparencyState(RenderStateShard.NO_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(outline);
        return RenderType.create("entity_greyscale", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 1536, true, false, compositeState);
    });

    public static RenderType entityGreyscale(ResourceLocation location, boolean outline) {
        return ENTITY_GREYSCALE.apply(location, outline);
    }

    public static RenderType entityGreyscale(ResourceLocation location) {
        return entityGreyscale(location, true);
    }
}
