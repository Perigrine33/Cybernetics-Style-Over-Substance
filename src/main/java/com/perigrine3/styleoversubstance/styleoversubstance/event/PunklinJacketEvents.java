package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.createcybernetics.entity.custom.HogBoyEntity;
import com.perigrine3.createcybernetics.entity.custom.PunklinEntity;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.mixin.MobGoalSelectorAccessor;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import top.theillusivec4.curios.api.CuriosApi;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class PunklinJacketEvents {
    private static final String SPAWN_OUTFIT = Styleoversubstance.MODID + ":punklin_spawn_outfit";
    private static final float SCARE_RANGE = 10.0F;

    private PunklinJacketEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;

        if (event.getEntity() instanceof PunklinEntity punklin && !event.loadedFromDisk()
                && !punklin.getPersistentData().getBoolean(SPAWN_OUTFIT)) {
            CuriosApi.getCuriosInventory(punklin).ifPresent(inventory ->
                    inventory.getStacksHandler("back").filter(slot -> slot.getSlots() > 0).ifPresent(slot -> {
                        inventory.setEquippedCurio("back", 0, new ItemStack(ModItems.PUNKLIN_JACKET.get()));
                        punklin.getPersistentData().putBoolean(SPAWN_OUTFIT, true);
                    }));
        }

        if (event.getEntity() instanceof HogBoyEntity hogboy) {
            var goals = ((MobGoalSelectorAccessor) hogboy).styleoversubstance$getGoalSelector();
            if (goals.getAvailableGoals().stream().noneMatch(goal -> goal.getGoal() instanceof AvoidJacketGoal)) {
                goals.addGoal(1, new AvoidJacketGoal(hogboy));
            }
        }
    }

    @SubscribeEvent
    public static void onTargetChange(LivingChangeTargetEvent event) {
        LivingEntity target = event.getNewAboutToBeSetTarget();
        if ((event.getEntity() instanceof Piglin
                || event.getEntity() instanceof PunklinEntity punklin && target != punklin.getLastHurtByMob())
                && wearsJacket(target)) {
            event.setNewAboutToBeSetTarget(null);
        }
    }

    @SubscribeEvent
    public static void onTick(EntityTickEvent.Pre event) {
        if (event.getEntity().level().isClientSide()) return;

        if (event.getEntity() instanceof PunklinEntity punklin) {
            LivingEntity target = punklin.getTarget();
            if (target != punklin.getLastHurtByMob() && wearsJacket(target)) {
                punklin.setTarget(null);
            }
        } else if (event.getEntity() instanceof Piglin piglin) {
            var brain = piglin.getBrain();
            brain.getMemory(MemoryModuleType.ATTACK_TARGET).filter(PunklinJacketEvents::wearsJacket)
                    .ifPresent(target -> brain.eraseMemory(MemoryModuleType.ATTACK_TARGET));

            if (piglin.tickCount % 5 != 0) return;
            Player wearer = piglin.level().getNearestPlayer(piglin.getX(), piglin.getY(), piglin.getZ(), SCARE_RANGE,
                    entity -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                            && entity instanceof Player player && wearsJacket(player)
                            && piglin.getSensing().hasLineOfSight(player));
            if (wearer != null) {
                brain.eraseMemory(MemoryModuleType.ATTACK_TARGET);
                brain.setMemoryWithExpiry(MemoryModuleType.AVOID_TARGET, wearer, 20L);
            }
        }
    }

    private static boolean wearsJacket(LivingEntity entity) {
        return entity instanceof Player player
                && StyleClothingApi.hasSpecificItem(player, ModItems.PUNKLIN_JACKET.get(), "back");
    }

    private static final class AvoidJacketGoal extends AvoidEntityGoal<Player> {
        private AvoidJacketGoal(HogBoyEntity hogboy) {
            super(hogboy, Player.class, SCARE_RANGE, 1.0D, 1.25D,
                    entity -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity) && wearsJacket(entity));
        }

        @Override
        public boolean canContinueToUse() {
            return wearsJacket(this.toAvoid) && super.canContinueToUse();
        }
    }
}
