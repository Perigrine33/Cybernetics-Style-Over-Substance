package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.perigrine3.createcybernetics.client.skin.ExosuitArmorStandLayer;
import com.perigrine3.createcybernetics.entity.ModEntities;
import com.perigrine3.createcybernetics.entity.client.renderers.CyberskeletonRenderer;
import com.perigrine3.createcybernetics.entity.client.renderers.CyberzombieRenderer;
import com.perigrine3.createcybernetics.entity.client.renderers.JackedInPlayerBodyRenderer;
import com.perigrine3.createcybernetics.entity.client.renderers.PunklinRenderer;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;

import java.io.IOException;

@EventBusSubscriber(modid = Styleoversubstance.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class SkinLayerRegistration {

    private SkinLayerRegistration() {}

    @SubscribeEvent
    public static void registerShaders(RegisterShadersEvent event) throws IOException {
        event.registerShader(new ShaderInstance(
                event.getResourceProvider(),
                ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "plastic_casing"),
                DefaultVertexFormat.NEW_ENTITY
        ), SkinRenderTypes::setPlasticCasingShader);
    }

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        if (event.getRenderer(ModEntities.JACKED_IN_PLAYER_BODY.get()) instanceof JackedInPlayerBodyRenderer bodyRenderer) {
            bodyRenderer.addLayer(new MobClothingLayer<>(bodyRenderer));
        }

        if (event.getRenderer(ModEntities.PUNKLIN.get()) instanceof PunklinRenderer punklinRenderer) {
            punklinRenderer.addLayer(new MobClothingLayer<>(punklinRenderer));
        }

        if (event.getRenderer(EntityType.ZOMBIE) instanceof ZombieRenderer zombieRenderer) {
            zombieRenderer.addLayer(new MobClothingLayer<>(zombieRenderer));
        }
        if (event.getRenderer(ModEntities.CYBERZOMBIE.get()) instanceof CyberzombieRenderer cyberzombieRenderer) {
            cyberzombieRenderer.addLayer(new MobClothingLayer<>(cyberzombieRenderer));
        }

        if (event.getRenderer(ModEntities.CYBERSKELETON.get()) instanceof CyberskeletonRenderer cyberskeletonRenderer) {
            cyberskeletonRenderer.addLayer(new MobClothingLayer<>(cyberskeletonRenderer));
        }

        if (event.getRenderer(EntityType.SKELETON) instanceof SkeletonRenderer<?> skeletonRenderer) {
            addSkeletonClothingLayer(skeletonRenderer);
        }

        PlayerRenderer wide = event.getSkin(PlayerSkin.Model.WIDE);

        if (wide != null) {
            PlayerModel<?> wideModifierModel = new PlayerModel<>(event.getEntityModels().bakeLayer(ModelLayers.PLAYER), false);
            PlayerModel<?> wideHighlightModel = new PlayerModel<>(event.getEntityModels().bakeLayer(ModelLayers.PLAYER), false);

            wide.addLayer(new SkinLayerHandler(wide, castPlayerModel(wideModifierModel)));
            wide.addLayer(new SkinHighlightLayer(wide, castPlayerModel(wideHighlightModel)));
            wide.addLayer(new SkinWatchLayer(wide));
        }

        PlayerRenderer slim = event.getSkin(PlayerSkin.Model.SLIM);

        if (slim != null) {
            PlayerModel<?> slimModifierModel = new PlayerModel<>(event.getEntityModels().bakeLayer(ModelLayers.PLAYER_SLIM), true);
            PlayerModel<?> slimHighlightModel = new PlayerModel<>(event.getEntityModels().bakeLayer(ModelLayers.PLAYER_SLIM), true);

            slim.addLayer(new SkinLayerHandler(slim, castPlayerModel(slimModifierModel)));
            slim.addLayer(new SkinHighlightLayer(slim, castPlayerModel(slimHighlightModel)));
            slim.addLayer(new SkinWatchLayer(slim));
        }

        EntityRenderer<? extends ArmorStand> armorStandRenderer = event.getRenderer(EntityType.ARMOR_STAND);

        if (armorStandRenderer instanceof ArmorStandRenderer renderer) {
            renderer.addLayer(new ExosuitArmorStandLayer(renderer, event.getEntityModels()));
        }
    }

    private static <T extends AbstractSkeleton> void addSkeletonClothingLayer(SkeletonRenderer<T> renderer) {
        renderer.addLayer(new MobClothingLayer<>(renderer));
    }

    @SuppressWarnings("unchecked")
    private static PlayerModel<net.minecraft.client.player.AbstractClientPlayer> castPlayerModel(PlayerModel<?> model) {
        return (PlayerModel<net.minecraft.client.player.AbstractClientPlayer>) model;
    }
}
