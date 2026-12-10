package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.perigrine3.styleoversubstance.styleoversubstance.recipe.ThreadCraftingRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeCache;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CrafterBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(CrafterBlock.class)
abstract class CrafterBlockMixin {
    @WrapOperation(method = "getPotentialResults", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/item/crafting/RecipeCache;get(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/crafting/CraftingInput;)Ljava/util/Optional;"))
    private static Optional<RecipeHolder<CraftingRecipe>> styleoversubstance$matchThreadCount(
            RecipeCache cache, Level level, CraftingInput grid,
            Operation<Optional<RecipeHolder<CraftingRecipe>>> original) {
        // The vanilla cache compares ingredient types and components without comparing stack sizes.
        if (grid.ingredientCount() == 2 && grid.items().stream().anyMatch(stack -> stack.is(Items.STRING))) {
            return level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, level);
        }
        return original.call(cache, level, grid);
    }

    @WrapOperation(method = "dispenseFrom", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/core/NonNullList;forEach(Ljava/util/function/Consumer;)V"))
    private void styleoversubstance$consumeThread(NonNullList<ItemStack> stacks, Consumer<ItemStack> consumeOne,
                                                 Operation<Void> original, @Local RecipeHolder<CraftingRecipe> holder) {
        if (holder.value() instanceof ThreadCraftingRecipe recipe) {
            stacks.forEach(stack -> {
                if (!stack.isEmpty()) stack.shrink(recipe.ingredientCost(stack));
            });
        } else {
            original.call(stacks, consumeOne);
        }
    }
}
