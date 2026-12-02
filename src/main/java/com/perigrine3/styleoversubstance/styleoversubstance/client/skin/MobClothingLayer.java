package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.entity.client.models.CyberskeletonModel;
import com.perigrine3.createcybernetics.entity.client.models.CyberzombieModel;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentLayer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentManager;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import top.theillusivec4.curios.api.CuriosApi;

public final class MobClothingLayer<T extends Mob, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final PlayerModel<T> clothingModel = new PlayerModel<>(
            LayerDefinition.create(PlayerModel.createMesh(new CubeDeformation(0.02F), false), 64, 64).bakeRoot(), false);

    public MobClothingLayer(RenderLayerParent<T, M> parent) {
        super(parent);
        clothingModel.young = false;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, T mob,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        var viewer = Minecraft.getInstance().getCameraEntity();
        if (viewer instanceof Player player ? mob.isInvisibleTo(player) : mob.isInvisible()) return;
        if (CuriosApi.getCuriosInventory(mob).map(inventory -> inventory.findFirstCurio(stack -> !stack.isEmpty()).isEmpty())
                .orElse(true)) return;

        SkinModifierState overlays = SkinModifierManager.getMobSkinState(mob);
        PlayerAttachmentState attachments = PlayerAttachmentManager.getMobState(mob);
        clothingModel.setAllVisible(true);

        poseStack.pushPose();
        try {
            if (getParentModel() instanceof HierarchicalModel<?> cyberModel
                    && (cyberModel instanceof CyberzombieModel<?> || cyberModel instanceof CyberskeletonModel<?>)) {
                ModelPart waist = cyberModel.root().getChild("waist");
                ModelPart body = waist.getChild("body");
                waist.translateAndRotate(poseStack);
                body.translateAndRotate(poseStack);
                clothingModel.body.loadPose(PartPose.ZERO);
                copyLimbs(body.getChild("head"), body.getChild("rightArm"), body.getChild("leftArm"),
                        body.getChild("rightLeg"), body.getChild("leftLeg"));
            } else if (getParentModel() instanceof HumanoidModel<?> humanoid) {
                clothingModel.body.copyFrom(humanoid.body);
                copyLimbs(humanoid.head, humanoid.rightArm, humanoid.leftArm, humanoid.rightLeg, humanoid.leftLeg);
                if (humanoid.young) {
                    renderBaby(mob, overlays, attachments, poseStack, buffer, light);
                    return;
                }
            } else {
                return;
            }
            renderClothing(mob, overlays, attachments, poseStack, buffer, light);
        } finally {
            poseStack.popPose();
        }
    }

    private void copyLimbs(ModelPart head, ModelPart rightArm, ModelPart leftArm, ModelPart rightLeg, ModelPart leftLeg) {
        clothingModel.head.copyFrom(head);
        clothingModel.rightArm.copyFrom(rightArm);
        clothingModel.leftArm.copyFrom(leftArm);
        clothingModel.rightLeg.copyFrom(rightLeg);
        clothingModel.leftLeg.copyFrom(leftLeg);
        clothingModel.hat.copyFrom(clothingModel.head);
        clothingModel.jacket.copyFrom(clothingModel.body);
        clothingModel.rightSleeve.copyFrom(clothingModel.rightArm);
        clothingModel.leftSleeve.copyFrom(clothingModel.leftArm);
        clothingModel.rightPants.copyFrom(clothingModel.rightLeg);
        clothingModel.leftPants.copyFrom(clothingModel.leftLeg);
    }

    private void renderBaby(T mob, SkinModifierState overlays, PlayerAttachmentState attachments,
                            PoseStack poseStack, MultiBufferSource buffer, int light) {
        // Vanilla humanoid models draw the baby's head and body at different scales.
        poseStack.pushPose();
        try {
            clothingModel.setAllVisible(false);
            clothingModel.head.visible = true;
            clothingModel.hat.visible = true;
            poseStack.scale(0.75F, 0.75F, 0.75F);
            poseStack.translate(0.0F, 1.0F, 0.0F);
            renderClothing(mob, overlays, attachments, poseStack, buffer, light);
        } finally {
            poseStack.popPose();
        }

        clothingModel.setAllVisible(true);
        clothingModel.head.visible = false;
        clothingModel.hat.visible = false;
        poseStack.scale(0.5F, 0.5F, 0.5F);
        poseStack.translate(0.0F, 1.5F, 0.0F);
        renderClothing(mob, overlays, attachments, poseStack, buffer, light);
    }

    private void renderClothing(T mob, SkinModifierState overlays, PlayerAttachmentState attachments,
                                PoseStack poseStack, MultiBufferSource buffer, int light) {
        PlayerSkin.Model modelType = PlayerSkin.Model.WIDE;
        SkinLayerHandler.renderOverlays(mob, modelType, clothingModel, overlays, poseStack, buffer, light);

        for (SkinHighlight highlight : overlays.getHighlights()) {
            var texture = highlight.getTexture(modelType);
            boolean tintedEmissive = highlight.isEmissive() && highlight.tintOnEmissive();
            var type = tintedEmissive ? SkinRenderTypes.emissiveTinted(texture) : RenderType.entityTranslucent(texture);
            int color = highlight.isEmissive() && !tintedEmissive ? -1 : highlight.getColor();
            int highlightLight = highlight.isEmissive() ? LightTexture.FULL_BRIGHT : light;
            clothingModel.renderToBuffer(poseStack, buffer.getBuffer(type), highlightLight, OverlayTexture.NO_OVERLAY, color);
        }

        for (var attachment : attachments.all()) {
            ModelPart anchor = PlayerAttachmentLayer.resolveAnchor(clothingModel, attachment.anchor());
            if (anchor == null || !anchor.visible) continue;

            poseStack.pushPose();
            try {
                anchor.translateAndRotate(poseStack);
                attachment.setupPose(poseStack);
                PlayerAttachmentLayer.drawAttachment(attachment, attachment.model(modelType), modelType,
                        poseStack, buffer, light);
            } finally {
                poseStack.popPose();
            }
        }
    }
}
