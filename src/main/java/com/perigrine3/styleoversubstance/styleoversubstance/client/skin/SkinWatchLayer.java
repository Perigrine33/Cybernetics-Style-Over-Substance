package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.perigrine3.createcybernetics.client.render.CyberwareLimbHider;
import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.SkinWatchItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;

public final class SkinWatchLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final int DEFAULT_DISPLAY_COLOR = 0xFFFF4545;

    public SkinWatchLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        var camera = Minecraft.getInstance().getCameraEntity();
        if (camera instanceof Player viewer ? player.isInvisibleTo(viewer) : player.isInvisible()) return;

        renderWatches(player, getParentModel(), poseStack, buffer, null);
    }

    public static void renderFirstPerson(AbstractClientPlayer player, PlayerModel<AbstractClientPlayer> model,
                                         ModelPart renderedArm, PoseStack poseStack, MultiBufferSource buffer) {
        if (!player.isInvisible() && player.getMainHandItem().isEmpty()) {
            renderWatches(player, model, poseStack, buffer, renderedArm);
        }
    }

    private static void renderWatches(AbstractClientPlayer player, PlayerModel<AbstractClientPlayer> model,
                                      PoseStack poseStack, MultiBufferSource buffer, ModelPart renderedArm) {
        boolean mainArmHasHolowatch = false;
        for (var equipped : StyleClothingApi.findAll(player, ModItems.HOLOWATCH.get())) {
            if (!equipped.slotIdentifier().equals("bracelet") || equipped.slotIndex() > 1) continue;
            HumanoidArm wrist = equipped.slotIndex() == 0 ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
            int color = GarmentData.getSecondaryColor(equipped.stack(), DEFAULT_DISPLAY_COLOR);
            renderWatch(player, model, poseStack, buffer, renderedArm, wrist, color, 7.0F);
            mainArmHasHolowatch |= wrist == player.getMainArm();
        }

        if (!mainArmHasHolowatch) {
            var skinwatch = SkinWatchItem.getDisplayStack(SkinModifierManager.getVisualCyberware(player));
            if (!skinwatch.isEmpty()) {
                int color = GarmentData.getPrimaryColor(skinwatch, DEFAULT_DISPLAY_COLOR);
                renderWatch(player, model, poseStack, buffer, renderedArm, player.getMainArm(), color, 6.0F);
            }
        }
    }

    private static void renderWatch(AbstractClientPlayer player, PlayerModel<AbstractClientPlayer> model,
                                    PoseStack poseStack, MultiBufferSource buffer, ModelPart renderedArm,
                                    HumanoidArm wrist, int color, float wristHeight) {
        boolean right = wrist == HumanoidArm.RIGHT;
        ModelPart arm = right ? model.rightArm : model.leftArm;
        if ((renderedArm != null && renderedArm != arm) || !arm.visible) return;
        if (right ? !CyberwareLimbHider.shouldRenderRightArm(player) : !CyberwareLimbHider.shouldRenderLeftArm(player)) return;

        // Anchor the text just outside the sleeve, angled across the front and outer faces.
        float armEdge = player.getSkin().model() == PlayerSkin.Model.SLIM ? 2.0F : 3.0F;
        float side = right ? -1.0F : 1.0F;
        poseStack.pushPose();
        try {
            arm.translateAndRotate(poseStack);
            poseStack.translate(side * (armEdge + 1.0F) / 16.0F, wristHeight / 16.0F, (renderedArm == null ? -3.25F : -5.0F) / 16.0F);
            if (renderedArm != null) {
                poseStack.translate(-0.022F, -side * 0.020F, -side * 0.052F);
            }
            poseStack.mulPose(Axis.YP.rotationDegrees(-side * 45.0F));
            // The first-person hand pose presents the wrist from the opposite end.
            if (renderedArm != null) poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
            drawTime(player, poseStack, buffer, color);
        } finally {
            poseStack.popPose();
        }
    }

    private static void drawTime(AbstractClientPlayer player, PoseStack poseStack, MultiBufferSource buffer, int color) {
        // The clock starts at 06:00 at day tick zero.
        int minutes = Math.floorMod(player.level().getDayTime(), 24000) * 1440 / 24000;
        int hours = (minutes / 60 + 6) % 24;
        String time = twoDigits(hours) + ":" + twoDigits(minutes % 60);
        Font font = Minecraft.getInstance().font;
        poseStack.scale(0.007F, 0.007F, 0.007F);
        font.drawInBatch(time, -font.width(time) / 2.0F, -font.lineHeight / 2.0F, color, true,
                poseStack.last().pose(), buffer, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
    }

    private static String twoDigits(int value) {
        return value < 10 ? "0" + value : Integer.toString(value);
    }
}
