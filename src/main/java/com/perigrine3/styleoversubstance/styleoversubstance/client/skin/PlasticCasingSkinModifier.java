package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.common.capabilities.PlayerCyberwareData;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public final class PlasticCasingSkinModifier extends SkinModifier {

    PlasticCasingSkinModifier(ResourceLocation skin) {
        super(skin, skin);
    }

    public static boolean isInstalled(PlayerCyberwareData data) {
        return data != null && data.hasSpecificItem(ModItems.SKINUPGRADES_PLASTICCASING.get(), CyberwareSlot.SKIN);
    }

    public static void renderHand(AbstractClientPlayer player, PoseStack poseStack, MultiBufferSource buffer,
                                  int light, ModelPart arm, ModelPart sleeve, boolean drawSleeve) {
        if (player.isInvisible() || !isInstalled(PlayerCyberwareData.getForVisual(player, player.registryAccess()))) return;

        var vertices = buffer.getBuffer(SkinRenderTypes.plasticCasingGloss(player.getSkin().texture()));
        arm.render(poseStack, vertices, light, OverlayTexture.NO_OVERLAY);
        if (drawSleeve) sleeve.render(poseStack, vertices, light, OverlayTexture.NO_OVERLAY);
    }

    @Override
    RenderType getRenderType(ResourceLocation texture) {
        return SkinRenderTypes.plasticCasingGloss(texture);
    }
}
