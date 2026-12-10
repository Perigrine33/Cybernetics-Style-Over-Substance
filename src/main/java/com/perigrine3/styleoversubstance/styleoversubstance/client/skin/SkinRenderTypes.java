package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

public final class SkinRenderTypes {
    private SkinRenderTypes() {}

    private static final Map<ResourceLocation, RenderType> EMISSIVE_TINTED_CACHE = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, RenderType> OVERLAY_GLINT_CACHE = new ConcurrentHashMap<>();

    private static final Map<ResourceLocation, RenderType> PLASTIC_CASING_CACHE = new ConcurrentHashMap<>();
    private static ShaderInstance plasticCasingShader;

    static void setPlasticCasingShader(ShaderInstance shader) {
        plasticCasingShader = shader;
    }

    static RenderType plasticCasingGloss(ResourceLocation skin) {
        return PLASTIC_CASING_CACHE.computeIfAbsent(skin, texture ->
                RenderType.create(
                        "plastic_casing_gloss",
                        DefaultVertexFormat.NEW_ENTITY,
                        VertexFormat.Mode.QUADS,
                        256,
                        false,
                        true,
                        RenderType.CompositeState.builder()
                                .setShaderState(new RenderStateShard.ShaderStateShard(() -> plasticCasingShader))
                                .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                                .setTransparencyState(CC_ADDITIVE_ALPHA)
                                .setLightmapState(RenderStateShard.LIGHTMAP)
                                .setDepthTestState(RenderStateShard.EQUAL_DEPTH_TEST)
                                .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                                .createCompositeState(false)
                )
        );
    }

    private static final RenderStateShard.TransparencyStateShard CC_ADDITIVE_ALPHA =
            new RenderStateShard.TransparencyStateShard("cc_additive_alpha",
                    () -> {
                        RenderSystem.enableBlend();
                        RenderSystem.blendFuncSeparate(
                                GlStateManager.SourceFactor.SRC_ALPHA,
                                GlStateManager.DestFactor.ONE,
                                GlStateManager.SourceFactor.ONE,
                                GlStateManager.DestFactor.ONE
                        );
                    },
                    () -> {
                        RenderSystem.defaultBlendFunc();
                        RenderSystem.disableBlend();
                    });

    enum WildfirePass {
        COLOR,
        GLINT,
        EMISSIVE_TINTED
    }

    private static final BiFunction<ResourceLocation, WildfirePass, RenderType> WILDFIRE_OVERLAYS =
            Util.memoize((texture, pass) -> {
                var state = RenderType.CompositeState.builder()
                        .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                        .setTransparencyState(pass == WildfirePass.EMISSIVE_TINTED
                                ? CC_ADDITIVE_ALPHA : RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                        .setCullState(RenderStateShard.NO_CULL)
                        .setLightmapState(RenderStateShard.LIGHTMAP)
                        .setOverlayState(RenderStateShard.OVERLAY)
                        .setLayeringState(RenderStateShard.POLYGON_OFFSET_LAYERING)
                        .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST);

                if (pass == WildfirePass.GLINT) {
                    state.setTexturingState(RenderStateShard.GLINT_TEXTURING);
                }
                if (pass != WildfirePass.COLOR) {
                    state.setWriteMaskState(RenderStateShard.COLOR_WRITE);
                }

                return RenderType.create("style_wildfire_clothing", DefaultVertexFormat.NEW_ENTITY,
                        VertexFormat.Mode.QUADS, 1536, true, true, state.createCompositeState(true));
            });

    static RenderType wildfireOverlay(ResourceLocation texture, WildfirePass pass) {
        return WILDFIRE_OVERLAYS.apply(texture, pass);
    }

    public static RenderType emissiveTinted(ResourceLocation tex) {
        return EMISSIVE_TINTED_CACHE.computeIfAbsent(tex, t ->
                RenderType.create(
                        "cc_emissive_tinted",
                        DefaultVertexFormat.NEW_ENTITY,
                        VertexFormat.Mode.QUADS,
                        256,
                        true,
                        true,
                        RenderType.CompositeState.builder()
                                .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_SHADER)
                                .setTextureState(new RenderStateShard.TextureStateShard(t, false, false))
                                .setTransparencyState(CC_ADDITIVE_ALPHA)
                                .setCullState(RenderStateShard.NO_CULL)
                                .setLightmapState(RenderStateShard.LIGHTMAP)
                                .setOverlayState(RenderStateShard.OVERLAY)
                                .setDepthTestState(RenderStateShard.EQUAL_DEPTH_TEST)
                                .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                                .createCompositeState(true)
                )
        );
    }

    public static RenderType translucentGlintOverlay(ResourceLocation tex) {
        return OVERLAY_GLINT_CACHE.computeIfAbsent(tex, t ->
                RenderType.create(
                        "cc_overlay_glint",
                        DefaultVertexFormat.NEW_ENTITY,
                        VertexFormat.Mode.QUADS,
                        256,
                        true,
                        true,
                        RenderType.CompositeState.builder()
                                .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_SHADER)
                                .setTextureState(new RenderStateShard.TextureStateShard(t, false, false))
                                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                                .setCullState(RenderStateShard.NO_CULL)
                                .setLightmapState(RenderStateShard.LIGHTMAP)
                                .setOverlayState(RenderStateShard.OVERLAY)
                                .setTexturingState(RenderStateShard.GLINT_TEXTURING)
                                .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                                .createCompositeState(true)
                )
        );
    }
}
