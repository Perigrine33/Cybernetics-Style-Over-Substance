package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifier.HideVanilla;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.StyleFirstPersonOverlayRender.PointBlankFrame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;

@Pseudo
@Mixin(targets = "com.vicmatskiv.pointblank.client.render.GunItemRenderer", remap = false)
abstract class PointBlankArmMixin {
    @Unique private static final GeoQuad[] styleoversubstance$noQuads = new GeoQuad[0];
    @Unique private boolean styleoversubstance$hideSleeve;

    @WrapMethod(method = {"renderRightArm", "renderLeftArm"})
    private void styleoversubstance$renderArm(PoseStack pose, GeoBone bone, VertexConsumer vertices,
                                               int light, int overlay, int color, Operation<Void> original) {
        boolean previous = styleoversubstance$hideSleeve;
        var hidden = PointBlankFrame.current().hidden();
        styleoversubstance$hideSleeve = switch (bone.getName()) {
            case "rightarm" -> hidden.contains(HideVanilla.RIGHT_SLEEVE);
            case "leftarm" -> hidden.contains(HideVanilla.LEFT_SLEEVE);
            default -> false;
        };
        try {
            original.call(pose, bone, vertices, light, overlay, color);
        } finally {
            styleoversubstance$hideSleeve = previous;
        }
    }

    // Only skip the skin draw. Cybernetics captures the original posed cube at renderCube's tail.
    @ModifyExpressionValue(method = "renderCube", at = @At(value = "INVOKE", target =
            "Lsoftware/bernie/geckolib/cache/object/GeoCube;quads()[Lsoftware/bernie/geckolib/cache/object/GeoQuad;"))
    private GeoQuad[] styleoversubstance$hideOuterSkin(GeoQuad[] quads, @Local(argsOnly = true) GeoCube cube) {
        return styleoversubstance$hideSleeve && cube.inflate() > 0 ? styleoversubstance$noQuads : quads;
    }
}
