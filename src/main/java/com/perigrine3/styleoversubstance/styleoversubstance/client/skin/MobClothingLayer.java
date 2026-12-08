package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.entity.client.models.CyberskeletonModel;
import com.perigrine3.createcybernetics.entity.client.models.CyberzombieModel;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentLayer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentManager;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentState;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import com.perigrine3.styleoversubstance.styleoversubstance.mixin.client.PlayerModelAccessor;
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
    private final PlayerModel<T> wideClothingModel = createClothingModel(false);
    private final PlayerModel<T> slimClothingModel;

    public MobClothingLayer(RenderLayerParent<T, M> parent) {
        super(parent);
        slimClothingModel = parent.getModel() instanceof PlayerModel<?> ? createClothingModel(true) : null;
    }

    private PlayerModel<T> createClothingModel(boolean slim) {
        PlayerModel<T> model = new PlayerModel<>(
                LayerDefinition.create(PlayerModel.createMesh(new CubeDeformation(0.02F), slim), 64, 64).bakeRoot(), slim);
        model.young = false;
        return model;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, T mob,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        var viewer = Minecraft.getInstance().getCameraEntity();
        if (viewer instanceof Player player ? mob.isInvisibleTo(player) : mob.isInvisible()) return;
        if (mob instanceof BodyClothing body) {
            if (body.styleoversubstance$getClothing().isEmpty()) return;
        } else if (CuriosApi.getCuriosInventory(mob).map(inventory -> inventory.findFirstCurio(stack -> !stack.isEmpty()).isEmpty())
                .orElse(true)) {
            return;
        }

        SkinModifierState overlays = SkinModifierManager.getMobSkinState(mob);
        PlayerAttachmentState attachments = PlayerAttachmentManager.getMobState(mob);
        boolean slim = mob instanceof BodyClothing && slimClothingModel != null
                && getParentModel() instanceof PlayerModelAccessor accessor
                && accessor.styleoversubstance$isSlim();
        PlayerModel<T> clothingModel = slim ? slimClothingModel : wideClothingModel;
        PlayerSkin.Model modelType = slim ? PlayerSkin.Model.SLIM : PlayerSkin.Model.WIDE;
        clothingModel.setAllVisible(true);

        poseStack.pushPose();
        try {
            if (getParentModel() instanceof HierarchicalModel<?> cyberModel
                    && (cyberModel instanceof CyberzombieModel<?> || cyberModel instanceof CyberskeletonModel<?>)) {
                // Cybernetics may expose the waist directly or return its enclosing root.
                ModelPart root = cyberModel.root();
                ModelPart waist = root.hasChild("waist") ? root.getChild("waist") : root;
                ModelPart body = waist.getChild("body");
                waist.translateAndRotate(poseStack);
                body.translateAndRotate(poseStack);
                clothingModel.body.loadPose(PartPose.ZERO);
                copyLimbs(clothingModel, body.getChild("head"), body.getChild("rightArm"), body.getChild("leftArm"),
                        body.getChild("rightLeg"), body.getChild("leftLeg"));
            } else if (getParentModel() instanceof HumanoidModel<?> humanoid) {
                clothingModel.body.copyFrom(humanoid.body);
                copyLimbs(clothingModel, humanoid.head, humanoid.rightArm, humanoid.leftArm, humanoid.rightLeg, humanoid.leftLeg);
                if (humanoid.young) {
                    renderBaby(mob, clothingModel, modelType, overlays, attachments, poseStack, buffer, light);
                    return;
                }
            } else {
                return;
            }
            renderClothing(mob, clothingModel, modelType, overlays, attachments, poseStack, buffer, light);
        } finally {
            poseStack.popPose();
        }
    }

    private void copyLimbs(PlayerModel<T> clothingModel, ModelPart head, ModelPart rightArm, ModelPart leftArm,
                           ModelPart rightLeg, ModelPart leftLeg) {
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

    private void renderBaby(T mob, PlayerModel<T> clothingModel, PlayerSkin.Model modelType,
                            SkinModifierState overlays, PlayerAttachmentState attachments,
                            PoseStack poseStack, MultiBufferSource buffer, int light) {
        // Vanilla humanoid models draw the baby's head and body at different scales.
        poseStack.pushPose();
        try {
            clothingModel.setAllVisible(false);
            clothingModel.head.visible = true;
            clothingModel.hat.visible = true;
            poseStack.scale(0.75F, 0.75F, 0.75F);
            poseStack.translate(0.0F, 1.0F, 0.0F);
            renderClothing(mob, clothingModel, modelType, overlays, attachments, poseStack, buffer, light);
        } finally {
            poseStack.popPose();
        }

        clothingModel.setAllVisible(true);
        clothingModel.head.visible = false;
        clothingModel.hat.visible = false;
        poseStack.scale(0.5F, 0.5F, 0.5F);
        poseStack.translate(0.0F, 1.5F, 0.0F);
        renderClothing(mob, clothingModel, modelType, overlays, attachments, poseStack, buffer, light);
    }

    private void renderClothing(T mob, PlayerModel<T> clothingModel, PlayerSkin.Model modelType,
                                SkinModifierState overlays, PlayerAttachmentState attachments,
                                PoseStack poseStack, MultiBufferSource buffer, int light) {
        SkinLayerHandler.renderOverlays(mob, modelType, clothingModel, overlays, poseStack, buffer, light);
        var masks = new ClothingPixelMask.LayerMasks(mob, modelType, overlays);

        for (SkinHighlight highlight : overlays.getHighlights()) {
            var texture = masks.texture(highlight);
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
