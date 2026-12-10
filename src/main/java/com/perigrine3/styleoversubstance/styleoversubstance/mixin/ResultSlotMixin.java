package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.perigrine3.styleoversubstance.styleoversubstance.recipe.ThreadCraftingRecipe;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ResultSlot.class)
abstract class ResultSlotMixin {
    @Shadow @Final private CraftingContainer craftSlots;

    @Inject(method = "onTake", at = @At("HEAD"))
    private void styleoversubstance$findThreadCost(Player player, ItemStack output, CallbackInfo callback,
                                                  @Share("threadCost") LocalIntRef threadCost) {
        var level = player.level();
        var input = craftSlots.asCraftInput();
        if (input.ingredientCount() != 2 || input.items().stream().noneMatch(stack -> stack.is(Items.STRING))) return;
        level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(RecipeHolder::value)
                .filter(ThreadCraftingRecipe.class::isInstance)
                .map(ThreadCraftingRecipe.class::cast)
                .ifPresent(recipe -> threadCost.set(recipe.stringCount()));
    }

    @WrapOperation(method = "onTake", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/inventory/CraftingContainer;removeItem(II)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack styleoversubstance$consumeThread(CraftingContainer grid, int slot, int amount,
                                                       Operation<ItemStack> original,
                                                       @Share("threadCost") LocalIntRef threadCost) {
        int cost = threadCost.get();
        return original.call(grid, slot, cost > 0 && grid.getItem(slot).is(Items.STRING) ? cost : amount);
    }
}
