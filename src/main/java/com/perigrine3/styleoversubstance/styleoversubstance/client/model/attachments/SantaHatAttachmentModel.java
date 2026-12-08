package com.perigrine3.styleoversubstance.styleoversubstance.client.model.attachments;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.util.FastColor;

public final class SantaHatAttachmentModel extends Model {
    public static final ModelResourceLocation MODEL = ModelResourceLocation.standalone(
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "attachment/santa_hat"));
    private final RandomSource random = RandomSource.create();

    public SantaHatAttachmentModel() {
        super(RenderType::entityCutoutNoCull);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int light, int overlay, int color) {
        var model = Minecraft.getInstance().getModelManager().getModel(MODEL);
        random.setSeed(42L);
        poseStack.pushPose();
        try {
            poseStack.translate(1.5F / 16.0F, -0.6F / 16.0F, 0.0F);
            poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
            poseStack.translate(-0.5F, 0.0F, -0.5F);
            for (var quad : model.getQuads(null, null, random)) {
                consumer.putBulkData(poseStack.last(), quad,
                        FastColor.ARGB32.red(color) / 255.0F, FastColor.ARGB32.green(color) / 255.0F,
                        FastColor.ARGB32.blue(color) / 255.0F, FastColor.ARGB32.alpha(color) / 255.0F, light, overlay);
            }
        } finally {
            poseStack.popPose();
        }
    }
}
