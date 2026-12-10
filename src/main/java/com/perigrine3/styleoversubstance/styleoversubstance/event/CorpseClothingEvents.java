package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class CorpseClothingEvents {
    private CorpseClothingEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void captureClothingAtDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && ModList.get().isLoaded("corpse")) {
            player.setData(ClothingSnapshot.SNAPSHOT, ClothingSnapshot.capture(player));
        }
    }
}
