package com.perigrine3.styleoversubstance.styleoversubstance.client;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.common.util.TriState;

@EventBusSubscriber(modid = Styleoversubstance.MODID, value = Dist.CLIENT)
public final class BalaclavaNameTag {
    private BalaclavaNameTag() {}

    @SubscribeEvent
    public static void hideWhileWorn(RenderNameTagEvent event) {
        if (event.getEntity() instanceof Player player
                && StyleClothingApi.hasEquippedInSlot(player, "face", ModItems.BALACLAVA.get())) {
            event.setCanRender(TriState.FALSE);
        }
    }
}
