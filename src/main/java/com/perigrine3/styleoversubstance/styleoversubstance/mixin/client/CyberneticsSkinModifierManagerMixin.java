
package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.client.skin.SkinModifierManager;
import com.perigrine3.createcybernetics.common.capabilities.PlayerCyberwareData;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.PlasticCasingSkinModifier;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = SkinModifierManager.class, remap = false)
public abstract class CyberneticsSkinModifierManagerMixin {

    // Share SynthSkin's visual concealment without changing installed cyberware or gameplay checks.
    @Redirect(
            method = "getPlayerSkinState",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;hasSpecificItem(Lnet/minecraft/world/item/Item;[Lcom/perigrine3/createcybernetics/api/CyberwareSlot;)Z",
                    ordinal = 2
            )
    )
    private static boolean styleoversubstance$concealCyberware(PlayerCyberwareData data, Item item, CyberwareSlot[] slots) {
        return data.hasSpecificItem(item, slots) || PlasticCasingSkinModifier.isInstalled(data);
    }
}
