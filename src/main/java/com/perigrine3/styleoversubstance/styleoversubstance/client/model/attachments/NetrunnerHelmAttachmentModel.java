
package com.perigrine3.styleoversubstance.styleoversubstance.client.model.attachments;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public final class NetrunnerHelmAttachmentModel extends Model {

    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunner_helm"), "main");

    private final ModelPart root;

    public NetrunnerHelmAttachmentModel(ModelPart root) {
        super((Function<ResourceLocation, RenderType>) RenderType::entityTranslucent);
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Connectors = partdefinition.addOrReplaceChild("Connectors", CubeListBuilder.create().texOffs(12, 22).addBox(0.0F, -0.5F, -4.5F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 22).addBox(-2.0F, -0.5F, -4.0F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(12, 22).addBox(-4.0F, -0.5F, -4.5F, 0.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, 5.0F));

        PartDefinition cube_r1 = Connectors.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(30, 31).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r2 = Connectors.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.7854F));

        PartDefinition cube_r3 = Connectors.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -29.5F, -4.0F, 9.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(-5.0F, -30.0F, -6.0F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(24, 23).addBox(-2.5F, -30.5F, 3.5F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Earthings_r1 = bb_main.addOrReplaceChild("Earthings_r1", CubeListBuilder.create().texOffs(0, 18).addBox(-4.5F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -28.0F, -2.0F, -0.7854F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
