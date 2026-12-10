package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "de.maxhenkel.corpse.entities.CorpseEntity")
abstract class CorpseEntityMixin implements IEntityWithComplexSpawn {
    @Inject(method = "createFromDeath", at = @At("RETURN"), remap = false)
    private static void styleoversubstance$storeDeathClothing(Player player, @Coerce Object death,
                                                              CallbackInfoReturnable<Entity> callback) {
        var snapshot = player.removeData(ClothingSnapshot.SNAPSHOT);
        if (snapshot == null) return;

        Entity corpse = callback.getReturnValue();
        ClothingSnapshot.write(corpse.getPersistentData(), snapshot, corpse.registryAccess());
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        Entity corpse = (Entity) (Object) this;
        CompoundTag tag = new CompoundTag();
        var registries = corpse.registryAccess();
        ClothingSnapshot.write(tag, ClothingSnapshot.read(corpse.getPersistentData(), registries), registries);
        buffer.writeNbt(tag);
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buffer) {
        Entity corpse = (Entity) (Object) this;
        CompoundTag tag = buffer.readNbt();
        if (tag != null) {
            corpse.setData(ClothingSnapshot.SNAPSHOT, ClothingSnapshot.read(tag, corpse.registryAccess()));
        }
    }
}
