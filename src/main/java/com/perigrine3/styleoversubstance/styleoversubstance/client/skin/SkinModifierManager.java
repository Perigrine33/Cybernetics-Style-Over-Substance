package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.perigrine3.createcybernetics.common.capabilities.PlayerCyberwareData;
import com.perigrine3.createcybernetics.compat.ModCompats;
import com.perigrine3.createcybernetics.compat.curios.CuriosCompat;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;

import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;

public class SkinModifierManager {
    private static final Map<UUID, SkinModifierState> PLAYER_STATES = new HashMap<>();
    private static final Set<ResourceLocation> BELT_OVERLAYS = Set.of(
            ModItems.RUGGED_METAL_BELT.getId(),
            ModItems.THICK_BELT_IRON.getId(),
            ModItems.THICK_BELT_GOLD.getId(),
            ModItems.BULLSKULL_BELT_IRON.getId(),
            ModItems.BULLSKULL_BELT_GOLD.getId(),
            ModItems.THIN_BELT_IRON.getId(),
            ModItems.THIN_BELT_GOLD.getId(),
            ModItems.STRAP_BELT_GOLD.getId(),
            ModItems.SUSPENDERS.getId());
    private static final ResourceLocation THIN_BELT_IRON_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/thin_belt_iron_dye.png");
    private static final ResourceLocation SUSPENDERS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suspenders_dye1.png");
    private static final ResourceLocation SUSPENDERS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suspenders_dye2.png");
    private static final ResourceLocation LEATHER_PANTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_pants.png");
    private static final ResourceLocation LEATHER_PANTS_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_pants_dye.png");

    // ---- MERMOD COMPONENT-BASED MODIFIER DETECTION (soft compat) ----
    private static final ResourceLocation MERMOD_SEA_NECKLACE_ID = ResourceLocation.fromNamespaceAndPath("mermod", "sea_necklace");

    private static DataComponentType<?> MERMOD_NECKLACE_MODIFIERS_COMPONENT;
    private static boolean MERMOD_REFLECTION_READY = false;
    private static boolean MERMOD_REFLECTION_FAILED = false;
    private static Method MERMOD_COMPONENT_MODIFIERS_METHOD;
    private static Method MERMOD_MODIFIER_ID_METHOD;



    //INTERCHANGEABLES
    private static final ResourceLocation BALACLAVA =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/balaclava.png");
    private static final ResourceLocation BALACLAVA_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/balaclava_dye1.png");
    private static final ResourceLocation BALACLAVA_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/balaclava_dye2.png");
    private static final ResourceLocation GLASSES =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/glasses.png");
    private static final ResourceLocation MONOVISOR =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/monovisor.png");
    private static final ResourceLocation MONOVISOR_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/monovisor_dye1.png");
    private static final ResourceLocation MONOVISOR_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/monovisor_dye2.png");
    private static final ResourceLocation GM08 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/gm08.png");
    private static final ResourceLocation TB3 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tb3.png");
    private static final ResourceLocation NET_UNITARD =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_unitard.png");
    private static final ResourceLocation NET_UNITARD_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_unitard_dye1.png");
    private static final ResourceLocation NET_UNITARD_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_unitard_dye2.png");
    private static final ResourceLocation SCARF =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/scarf.png");
    private static final ResourceLocation SCARF_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/scarf_dye.png");
    private static final ResourceLocation GOLD_CHAIN =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/gold_chain.png");
    private static final ResourceLocation MESSY_TIE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/messy_tie.png");
    private static final ResourceLocation TIE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tie.png");
    private static final ResourceLocation MAXTAC_HELMET =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_helmet.png");
    private static final ResourceLocation MAXTAC_HELMET_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_helmet_dye1.png");
    private static final ResourceLocation MAXTAC_HELMET_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_helmet_dye2.png");
    private static final ResourceLocation TRAUMA_TEAM_HELMET =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_helmet.png");
    private static final ResourceLocation TRAUMA_TEAM_HELMET_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_helmet_dye1.png");
    private static final ResourceLocation TRAUMA_TEAM_HELMET_HIGHLIGHT =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_helmet_highlight.png");
    private static final ResourceLocation CAMO_PANTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/camo_pants.png");
    private static final ResourceLocation CAMO_PANTS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/camo_pants_dye1.png");
    private static final ResourceLocation CAMO_PANTS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/camo_pants_dye2.png");
    private static final ResourceLocation BIKE_HELMET =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bike_helmet.png");
    private static final ResourceLocation BIKE_HELMET_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bike_helmet_dye1.png");
    private static final ResourceLocation BIKE_HELMET_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bike_helmet_dye2.png");

    private static final ResourceLocation USHANKA =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/ushanka.png");
    private static final ResourceLocation USHANKA_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/ushanka_dye1.png");
    private static final ResourceLocation USHANKA_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/ushanka_dye2.png");
    private static final ResourceLocation RESPIRATOR =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/respirator.png");
    private static final ResourceLocation RESPIRATOR_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/respirator_dye1.png");
    private static final ResourceLocation RESPIRATOR_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/respirator_dye2.png");
    private static final ResourceLocation PONCHO_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/poncho_wide.png");
    private static final ResourceLocation PONCHO_WIDE_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/poncho_wide_dye.png");
    private static final ResourceLocation PONCHO_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/poncho_slim.png");
    private static final ResourceLocation PONCHO_SLIM_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/poncho_slim_dye.png");
    private static final ResourceLocation TECHWEAR_PONCHO =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_poncho.png");
    private static final ResourceLocation TECHWEAR_PONCHO_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_poncho_dye1.png");
    private static final ResourceLocation TECHWEAR_PONCHO_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_poncho_dye2.png");
    private static final ResourceLocation TSHIRT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tshirt_wide.png");
    private static final ResourceLocation TSHIRT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tshirt_slim.png");
    private static final ResourceLocation TSHIRT_WIDE_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tshirt_wide_dye.png");
    private static final ResourceLocation TSHIRT_SLIM_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tshirt_slim_dye.png");
    private static final Map<Integer, ResourceLocation> TSHIRT_DECALS = Arrays.stream(DyeColor.values())
            .collect(Collectors.toUnmodifiableMap(color -> color.getTextureDiffuseColor() & 0xFFFFFF,
                    color -> ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID,
                            "textures/entity/overlays/" + switch (color) {
                                case LIGHT_BLUE -> "lightblue";
                                case LIGHT_GRAY -> "lightgray";
                                default -> color.getName();
                            } + "_decal.png")));

    private static final ResourceLocation ONI_MASK =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/oni_mask.png");
    private static final ResourceLocation ONI_MASK_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/oni_mask_dye1.png");
    private static final ResourceLocation ONI_MASK_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/oni_mask_dye2.png");
    private static final ResourceLocation NETRUNNER_HELM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunner_helm.png");
    private static final ResourceLocation NETRUNNER_HELM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunner_helm_dye1.png");
    private static final ResourceLocation NETRUNNER_HELM_HIGHLIGHT =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunner_helm_highlight.png");


    //WIDE VARIANTS
    private static final ResourceLocation ARMORED_VEST =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/armored_vest.png");
    private static final ResourceLocation ARMORED_VEST_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/armored_vest_dye1.png");
    private static final ResourceLocation ARMORED_VEST_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/armored_vest_dye2.png");

    private static final ResourceLocation DRESS_SHIRT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/dress_shirt_wide.png");
    private static final ResourceLocation DRESS_SHIRT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/dress_shirt_slim.png");
    private static final ResourceLocation DRESS_SHIRT_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/dress_shirt_wide_dye1.png");
    private static final ResourceLocation DRESS_SHIRT_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/dress_shirt_slim_dye1.png");
    private static final ResourceLocation DRESS_SHIRT_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/dress_shirt_dye2.png");
    private static final ResourceLocation TRENCHCOAT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_wide.png");
    private static final ResourceLocation TRENCHCOAT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_slim.png");
    private static final ResourceLocation TRENCHCOAT_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_wide_dye1.png");
    private static final ResourceLocation TRENCHCOAT_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_slim_dye1.png");
    private static final ResourceLocation TRENCHCOAT_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_wide_dye2.png");
    private static final ResourceLocation TRENCHCOAT_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trenchcoat_slim_dye2.png");
    private static final ResourceLocation LEATHER_TRENCHCOAT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_trenchcoat_wide.png");
    private static final ResourceLocation LEATHER_TRENCHCOAT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_trenchcoat_slim.png");
    private static final ResourceLocation LEATHER_TRENCHCOAT_WIDE_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_trenchcoat_wide_dye.png");
    private static final ResourceLocation LEATHER_TRENCHCOAT_SLIM_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_trenchcoat_slim_dye.png");
    private static final ResourceLocation JUMPSUIT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_wide.png");
    private static final ResourceLocation JUMPSUIT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_slim.png");
    private static final ResourceLocation JUMPSUIT_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_wide_dye1.png");
    private static final ResourceLocation JUMPSUIT_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_slim_dye1.png");
    private static final ResourceLocation JUMPSUIT_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_wide_dye2.png");
    private static final ResourceLocation JUMPSUIT_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jumpsuit_slim_dye2.png");
    private static final ResourceLocation TANK_TOP =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tanktop.png");
    private static final ResourceLocation TANK_TOP_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/tanktop_dye.png");

    private static final ResourceLocation TECHWEAR_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_wide.png");
    private static final ResourceLocation TECHWEAR_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_slim.png");
    private static final ResourceLocation TECHWEAR_JACKET_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_wide_dye1.png");
    private static final ResourceLocation TECHWEAR_JACKET_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_slim_dye1.png");
    private static final ResourceLocation TECHWEAR_JACKET_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_wide_dye2.png");
    private static final ResourceLocation TECHWEAR_JACKET_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_jacket_slim_dye2.png");
    private static final ResourceLocation JEANS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jeans.png");
    private static final ResourceLocation JEANS_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/jeans_dye.png");
    private static final ResourceLocation RIPPED_JEANS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/ripped_jeans.png");
    private static final ResourceLocation RIPPED_JEANS_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/ripped_jeans_dye.png");
    private static final ResourceLocation SNEAKERS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/sneakers.png");
    private static final ResourceLocation SNEAKERS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/sneakers_dye1.png");
    private static final ResourceLocation SNEAKERS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/sneakers_dye2.png");
    private static final ResourceLocation HIGH_TOP_SNEAKERS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_top_sneakers.png");
    private static final ResourceLocation HIGH_TOP_SNEAKERS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_top_sneakers_dye1.png");
    private static final ResourceLocation HIGH_TOP_SNEAKERS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_top_sneakers_dye2.png");
    private static final ResourceLocation COMBAT_BOOTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/combat_boots.png");
    private static final ResourceLocation COMBAT_BOOTS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/combat_boots_dye1.png");
    private static final ResourceLocation COMBAT_BOOTS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/combat_boots_dye2.png");
    private static final ResourceLocation LEATHER_COMBAT_BOOTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_combat_boots.png");
    private static final ResourceLocation LEATHER_COMBAT_BOOTS_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_combat_boots_dye.png");
    private static final ResourceLocation LEATHER_HEELED_BOOTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_heeled_boots.png");
    private static final ResourceLocation LEATHER_HEELED_BOOTS_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_heeled_boots_dye.png");

    private static final ResourceLocation TECHWEAR_PANTS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_pants.png");
    private static final ResourceLocation TECHWEAR_PANTS_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_pants_dye1.png");
    private static final ResourceLocation TECHWEAR_PANTS_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/techwear_pants_dye2.png");

    private static final ResourceLocation BOMBER_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_wide.png");
    private static final ResourceLocation BOMBER_JACKET_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_wide_dye1.png");
    private static final ResourceLocation BOMBER_JACKET_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_wide_dye2.png");
    private static final ResourceLocation BOMBER_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_slim.png");
    private static final ResourceLocation BOMBER_JACKET_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_slim_dye1.png");
    private static final ResourceLocation BOMBER_JACKET_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/bomber_jacket_slim_dye2.png");

    private static final ResourceLocation SUIT_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_wide.png");
    private static final ResourceLocation SUIT_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_slim.png");
    private static final ResourceLocation SUIT_JACKET_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_wide_dye1.png");
    private static final ResourceLocation SUIT_JACKET_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_slim_dye1.png");
    private static final ResourceLocation SUIT_JACKET_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_wide_dye2.png");
    private static final ResourceLocation SUIT_JACKET_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_jacket_slim_dye2.png");
    private static final ResourceLocation SUIT_TROUSERS =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/suit_trousers_wide.png");

    private static final ResourceLocation DENIM_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/denim_jacket_wide.png");
    private static final ResourceLocation DENIM_JACKET_WIDE_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/denim_jacket_wide_dye.png");
    private static final ResourceLocation LEATHER_JACKET1_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_wide.png");
    private static final ResourceLocation LEATHER_JACKET1_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_wide_dye1.png");
    private static final ResourceLocation LEATHER_JACKET1_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_wide_dye2.png");
    private static final ResourceLocation EMT_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_wide.png");
    private static final ResourceLocation EMT_JACKET_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_wide_dye1.png");
    private static final ResourceLocation EMT_JACKET_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_wide_dye2.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_wide.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_wide_dye1.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_wide_dye2.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_wide.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_wide_dye1.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_wide_dye2.png");
    private static final ResourceLocation LABCOAT1_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_wide.png");
    private static final ResourceLocation LABCOAT1_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_wide_dye1.png");
    private static final ResourceLocation LABCOAT1_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_wide_dye2.png");
    private static final ResourceLocation LABCOAT2_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_wide.png");
    private static final ResourceLocation LABCOAT2_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_wide_dye1.png");
    private static final ResourceLocation LABCOAT2_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_wide_dye2.png");
    private static final ResourceLocation MAXTAC_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_wide.png");
    private static final ResourceLocation MAXTAC_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_wide_dye1.png");
    private static final ResourceLocation TRAUMA_TEAM_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_wide.png");
    private static final ResourceLocation TRAUMA_TEAM_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_wide_dye1.png");
    private static final ResourceLocation TRAUMA_TEAM_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_wide_dye2.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_WIDE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_wide.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_WIDE_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_wide_dye1.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_WIDE_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_wide_dye2.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_WIDE_HIGHLIGHT =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_wide_highlight.png");

    //SLIM VARIANTS
    private static final ResourceLocation DENIM_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/denim_jacket_slim.png");
    private static final ResourceLocation DENIM_JACKET_SLIM_DYE =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/denim_jacket_slim_dye.png");
    private static final ResourceLocation LEATHER_JACKET1_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_slim.png");
    private static final ResourceLocation LEATHER_JACKET1_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_slim_dye1.png");
    private static final ResourceLocation LEATHER_JACKET1_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/leather_jacket1_slim_dye2.png");
    private static final ResourceLocation EMT_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_slim.png");
    private static final ResourceLocation EMT_JACKET_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_slim_dye1.png");
    private static final ResourceLocation EMT_JACKET_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/emt_jacket_slim_dye2.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_slim.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_slim_dye1.png");
    private static final ResourceLocation NETRUNNING_BODYSUIT_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/netrunning_bodysuit_slim_dye2.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_slim.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_slim_dye1.png");
    private static final ResourceLocation HIGH_CROPPED_LEATHER_JACKET_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/high_cropped_leather_jacket_slim_dye2.png");
    private static final ResourceLocation LABCOAT1_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_slim.png");
    private static final ResourceLocation LABCOAT1_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_slim_dye1.png");
    private static final ResourceLocation LABCOAT1_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat1_slim_dye2.png");
    private static final ResourceLocation LABCOAT2_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_slim.png");
    private static final ResourceLocation LABCOAT2_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_slim_dye1.png");
    private static final ResourceLocation LABCOAT2_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/labcoat2_slim_dye2.png");
    private static final ResourceLocation MAXTAC_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_slim.png");
    private static final ResourceLocation MAXTAC_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/maxtac_slim_dye1.png");
    private static final ResourceLocation TRAUMA_TEAM_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_slim.png");
    private static final ResourceLocation TRAUMA_TEAM_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_slim_dye1.png");
    private static final ResourceLocation TRAUMA_TEAM_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/trauma_team_padded_armor_slim_dye2.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_SLIM =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_slim.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_SLIM_DYE1 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_slim_dye1.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_SLIM_DYE2 =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_slim_dye2.png");
    private static final ResourceLocation BAGGY_SWEATSHIRT_SLIM_HIGHLIGHT =
            ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/baggy_sweatshirt_slim_highlight.png");






    /* ---------------------------------------------------------------------------------------------------------------------------------- */

    public static SkinModifierState getPlayerSkinState(AbstractClientPlayer player) {
        if (player == null) return null;

        UUID playerId = player.getUUID();
        SkinModifierState state = PLAYER_STATES.computeIfAbsent(playerId, k -> new SkinModifierState());
        state.clearModifiers();

        if (PlasticCasingSkinModifier.isInstalled(getVisualCyberware(player))) {
            state.addModifier(new PlasticCasingSkinModifier(player.getSkin().texture()));
        }

        return addClothing(player, state);
    }

    public static SkinModifierState getMobSkinState(LivingEntity mob) {
        return addClothing(mob, new SkinModifierState());
    }

    private static SkinModifierState addClothing(LivingEntity player, SkinModifierState state) {
        EnumSet<SkinModifier.HideVanilla> FULL_OUTER_HIDE = EnumSet.allOf(SkinModifier.HideVanilla.class);
        EnumSet<SkinModifier.HideVanilla> BODY_ONLY_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.JACKET, SkinModifier.HideVanilla.LEFT_SLEEVE, SkinModifier.HideVanilla.RIGHT_SLEEVE, SkinModifier.HideVanilla.LEFT_PANTS, SkinModifier.HideVanilla.RIGHT_PANTS);

        EnumSet<SkinModifier.HideVanilla> HEAD_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.HAT);
        EnumSet<SkinModifier.HideVanilla> TORSO_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.JACKET);
        EnumSet<SkinModifier.HideVanilla> JACKET_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.JACKET, SkinModifier.HideVanilla.LEFT_SLEEVE, SkinModifier.HideVanilla.RIGHT_SLEEVE);
        EnumSet<SkinModifier.HideVanilla> PANTS_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.LEFT_PANTS, SkinModifier.HideVanilla.RIGHT_PANTS);

        EnumSet<SkinModifier.HideVanilla> LARM_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.LEFT_SLEEVE);
        EnumSet<SkinModifier.HideVanilla> RARM_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.RIGHT_SLEEVE);
        EnumSet<SkinModifier.HideVanilla> LLEG_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.LEFT_PANTS);
        EnumSet<SkinModifier.HideVanilla> RLEG_OUTER_HIDE = EnumSet.of(SkinModifier.HideVanilla.RIGHT_PANTS);


// MERMOD TAIL
        boolean mermodTailActive = false;
        if (player instanceof AbstractClientPlayer && ModCompats.isInstalled("mermod")) {

            ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
            ItemStack necklaceCurio = CuriosCompat.findFirstCurio(player, "necklace", st -> {
                        ResourceLocation k = BuiltInRegistries.ITEM.getKey(st.getItem());return MERMOD_SEA_NECKLACE_ID.equals(k);
                    })
                    .orElse(ItemStack.EMPTY);

            boolean hasNecklaceEquipped = false;
            ItemStack necklaceStack = ItemStack.EMPTY;

            if (!chest.isEmpty()) {
                ResourceLocation key = BuiltInRegistries.ITEM.getKey(chest.getItem());
                if (MERMOD_SEA_NECKLACE_ID.equals(key)) {
                    hasNecklaceEquipped = true;
                    necklaceStack = chest;
                }
            }

            if (!hasNecklaceEquipped && !necklaceCurio.isEmpty()) {
                hasNecklaceEquipped = true;
                necklaceStack = necklaceCurio;
            }

            if (hasNecklaceEquipped) {
                boolean inWater = player.isInWaterOrBubble();

                var moisturizerTag = net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                        ResourceLocation.fromNamespaceAndPath("mermod", "tail_moisturizer_modifier"));

                boolean hasMoisturizerByItemTag = necklaceStack.getTags().anyMatch(t -> t.equals(moisturizerTag));
                boolean hasMoisturizerByComponent = hasMermodMoisturizerComponent(necklaceStack);

                mermodTailActive = inWater || hasMoisturizerByItemTag || hasMoisturizerByComponent;
            }
        }

        /* ---------------------------------------------------------------------------------------------------------------------------------- */



// HEAD
        if (StyleClothingApi.hasSpecificItem(player, ModItems.BALACLAVA.get(), "face")) {
            ItemStack balaclava = StyleClothingApi.getSpecificItem(player, ModItems.BALACLAVA.get(), "face");
            int primaryTint = GarmentData.getPrimaryColor(balaclava, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(balaclava, 0xFFFFFFFF);


            state.addModifier(new SkinModifier(BALACLAVA, BALACLAVA,
                    0xFFFFFFFF, true, HEAD_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(balaclava)) {
                state.addModifier(new SkinModifier(BALACLAVA_DYE1, BALACLAVA_DYE1,
                        primaryTint, true, HEAD_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(balaclava)) {
                state.addModifier(new SkinModifier(BALACLAVA_DYE2, BALACLAVA_DYE2,
                        secondaryTint, true, HEAD_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.GLASSES1.get(), "face") ||
                StyleClothingApi.hasSpecificItem(player, ModItems.GLASSES2.get(), "face")) {

            state.addModifier(new SkinModifier(GLASSES, GLASSES,
                    0xFFFFFFFF, false));
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.MONOVISOR.get(), "face")) {
            ItemStack monovisor = StyleClothingApi.getSpecificItem(player, ModItems.MONOVISOR.get(), "face");
            int primaryTint = GarmentData.getPrimaryColor(monovisor, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(monovisor, 0xFFFFFFFF);


            state.addModifier(new SkinModifier(MONOVISOR, MONOVISOR,
                    0xFFFFFFFF, false));

            if (GarmentData.hasPrimaryColor(monovisor)) {
                state.addModifier(new SkinModifier(MONOVISOR_DYE1, MONOVISOR_DYE1,
                        primaryTint, false));
            }

            if (GarmentData.hasSecondaryColor(monovisor)) {
                state.addModifier(new SkinModifier(MONOVISOR_DYE2, MONOVISOR_DYE2,
                        secondaryTint, false));
            }

            state.addHighlight(new SkinHighlight(MONOVISOR_DYE1, MONOVISOR_DYE1,
                    primaryTint, true, true));
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.GM08.get(), "head")) {

            state.addModifier(new SkinModifier(GM08, GM08,
                    0xFFFFFFFF, true, HEAD_OUTER_HIDE));
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.TB3.get(), "head")) {

            state.addModifier(new SkinModifier(TB3, TB3,
                    0xFFFFFFFF, true, HEAD_OUTER_HIDE));
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.MAXTAC_HELMET.get(), "head")) {
            ItemStack maxTacHelmet = StyleClothingApi.getSpecificItem(player, ModItems.MAXTAC_HELMET.get(), "body");
            int primaryTint = GarmentData.getPrimaryColor(maxTacHelmet, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(maxTacHelmet, 0xFFFFFFFF);

            state.addModifier(new SkinModifier(MAXTAC_HELMET, MAXTAC_HELMET,
                    0xFFFFFFFF, true, HEAD_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(maxTacHelmet)) {
                state.addModifier(new SkinModifier(MAXTAC_HELMET_DYE1, MAXTAC_HELMET_DYE1,
                        primaryTint, true, HEAD_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(maxTacHelmet)) {
                state.addModifier(new SkinModifier(MAXTAC_HELMET_DYE2, MAXTAC_HELMET_DYE2,
                        secondaryTint, true, HEAD_OUTER_HIDE));
            }

            state.addHighlight(new SkinHighlight(MAXTAC_HELMET_DYE2, MAXTAC_HELMET_DYE2,
                    secondaryTint, true, true));
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.TRAUMA_TEAM_HELMET.get(), "head")) {
            ItemStack traumaTeamHelmet = StyleClothingApi.getSpecificItem(player, ModItems.TRAUMA_TEAM_HELMET.get(), "head");
            int primaryTint = GarmentData.getPrimaryColor(traumaTeamHelmet, 0xFFFFFFFF);

            state.addModifier(new SkinModifier(TRAUMA_TEAM_HELMET, TRAUMA_TEAM_HELMET,
                    0xFFFFFFFF, true, HEAD_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(traumaTeamHelmet)) {
                state.addModifier(new SkinModifier(TRAUMA_TEAM_HELMET_DYE1, TRAUMA_TEAM_HELMET_DYE1,
                        primaryTint, true, HEAD_OUTER_HIDE));

                state.addHighlight(new SkinHighlight(TRAUMA_TEAM_HELMET_DYE1, TRAUMA_TEAM_HELMET_DYE1,
                        primaryTint, true, true));
            } else {
                state.addHighlight(new SkinHighlight(TRAUMA_TEAM_HELMET_HIGHLIGHT, TRAUMA_TEAM_HELMET_HIGHLIGHT,
                        0xFFFFFFFF, true, true));
            }
        }
        ItemStack bikeHelmet = StyleClothingApi.getSpecificItem(player, ModItems.BIKE_HELMET.get(), "head");
        if (!bikeHelmet.isEmpty()) {
            state.addModifier(new SkinModifier(BIKE_HELMET, BIKE_HELMET, 0xFFFFFFFF, true, HEAD_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(bikeHelmet)) {
                state.addModifier(new SkinModifier(BIKE_HELMET_DYE1, BIKE_HELMET_DYE1,
                        GarmentData.getPrimaryColor(bikeHelmet, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
            if (GarmentData.hasSecondaryColor(bikeHelmet)) {
                state.addModifier(new SkinModifier(BIKE_HELMET_DYE2, BIKE_HELMET_DYE2,
                        GarmentData.getSecondaryColor(bikeHelmet, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
        }

        ItemStack ushanka = StyleClothingApi.getSpecificItem(player, ModItems.USHANKA.get(), "head");
        if (!ushanka.isEmpty()) {
            state.addModifier(new SkinModifier(USHANKA, USHANKA, 0xFFFFFFFF, true, HEAD_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(ushanka)) {
                state.addModifier(new SkinModifier(USHANKA_DYE1, USHANKA_DYE1,
                        GarmentData.getPrimaryColor(ushanka, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
            if (GarmentData.hasSecondaryColor(ushanka)) {
                state.addModifier(new SkinModifier(USHANKA_DYE2, USHANKA_DYE2,
                        GarmentData.getSecondaryColor(ushanka, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
        }

        ItemStack respirator = StyleClothingApi.getSpecificItem(player, ModItems.RESPIRATOR.get(), "face");
        if (!respirator.isEmpty()) {
            state.addModifier(new SkinModifier(RESPIRATOR, RESPIRATOR, 0xFFFFFFFF, true, HEAD_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(respirator)) {
                state.addModifier(new SkinModifier(RESPIRATOR_DYE1, RESPIRATOR_DYE1,
                        GarmentData.getPrimaryColor(respirator, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
            if (GarmentData.hasSecondaryColor(respirator)) {
                state.addModifier(new SkinModifier(RESPIRATOR_DYE2, RESPIRATOR_DYE2,
                        GarmentData.getSecondaryColor(respirator, 0xFFFFFFFF), true, HEAD_OUTER_HIDE));
            }
        }

        if (StyleClothingApi.hasSpecificItem(player, ModItems.ONI_MASK.get(), "face")) {
            ItemStack oniMask = StyleClothingApi.getSpecificItem(player, ModItems.ONI_MASK.get(), "face");
            int primaryTint = GarmentData.getPrimaryColor(oniMask, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(oniMask, 0xFFFFFFFF);

            state.addModifier(new SkinModifier(ONI_MASK, ONI_MASK,
                    0xFFFFFFFF, false));

            if (GarmentData.hasPrimaryColor(oniMask)) {
                state.addModifier(new SkinModifier(ONI_MASK_DYE1, ONI_MASK_DYE1,
                        primaryTint, false));
            }

            if (GarmentData.hasSecondaryColor(oniMask)) {
                state.addModifier(new SkinModifier(ONI_MASK_DYE2, ONI_MASK_DYE2,
                        secondaryTint, false));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.NETRUNNER_HELM.get(), "head")) {
            ItemStack netrunnerHelm = StyleClothingApi.getSpecificItem(player, ModItems.NETRUNNER_HELM.get(), "head");
            int primaryTint = GarmentData.getPrimaryColor(netrunnerHelm, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(netrunnerHelm, 0xFFFFFFFF);

            state.addModifier(SkinModifier.head(NETRUNNER_HELM, NETRUNNER_HELM, 0xFFFFFFFF));

            if (GarmentData.hasPrimaryColor(netrunnerHelm)) {
                state.addModifier(SkinModifier.head(NETRUNNER_HELM_DYE1, NETRUNNER_HELM_DYE1, primaryTint));
            }

            if (GarmentData.hasSecondaryColor(netrunnerHelm)) {
                state.addModifier(SkinModifier.head(NETRUNNER_HELM_HIGHLIGHT, NETRUNNER_HELM_HIGHLIGHT, secondaryTint));
            }

            state.addHighlight(new SkinHighlight(NETRUNNER_HELM_HIGHLIGHT, NETRUNNER_HELM_HIGHLIGHT,
                    secondaryTint, true, true));
        }


// BODY
        ItemStack fancyDress = StyleClothingApi.getSpecificItem(player, ModItems.FANCY_DRESS.get(), "body");
        if (!fancyDress.isEmpty()) {
            ResourceLocation base = garmentOverlay("fancy_dress");
            state.addModifier(new BodysuitSkinModifier(base, base, 0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(fancyDress)) {
                ResourceLocation dye = garmentOverlay("fancy_dress_dye1");
                state.addModifier(new BodysuitSkinModifier(dye, dye,
                        GarmentData.getPrimaryColor(fancyDress, 0xFFFFFFFF), true, BODY_ONLY_OUTER_HIDE));
            }
        }

        ItemStack jumpsuit = StyleClothingApi.getSpecificItem(player, ModItems.JUMPSUIT.get(), "body");
        if (!jumpsuit.isEmpty()) {
            state.addModifier(new BodysuitSkinModifier(JUMPSUIT_WIDE, JUMPSUIT_SLIM,
                    0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(jumpsuit)) {
                int primaryTint = GarmentData.getPrimaryColor(jumpsuit, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(JUMPSUIT_WIDE_DYE1, JUMPSUIT_SLIM_DYE1,
                        primaryTint, true, BODY_ONLY_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(jumpsuit)) {
                int secondaryTint = GarmentData.getSecondaryColor(jumpsuit, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(JUMPSUIT_WIDE_DYE2, JUMPSUIT_SLIM_DYE2,
                        secondaryTint, true, BODY_ONLY_OUTER_HIDE));
            }
        }

        ItemStack tshirt = StyleClothingApi.getSpecificItem(player, ModItems.TSHIRT.get(), "body");
        if (!tshirt.isEmpty()) {
            state.addModifier(new BodysuitSkinModifier(TSHIRT_WIDE, TSHIRT_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(tshirt)) {
                state.addModifier(new BodysuitSkinModifier(TSHIRT_WIDE_DYE, TSHIRT_SLIM_DYE,
                        GarmentData.getPrimaryColor(tshirt, 0xFFFFFFFF), true, JACKET_OUTER_HIDE));
            }
            if (GarmentData.hasSecondaryColor(tshirt)) {
                ResourceLocation decal = TSHIRT_DECALS.get(GarmentData.getSecondaryColor(tshirt, 0) & 0xFFFFFF);
                if (decal != null) {
                    state.addModifier(new BodysuitSkinModifier(decal, decal, 0xFFFFFFFF, true, JACKET_OUTER_HIDE));
                }
            }
        }

        ItemStack tankTop = StyleClothingApi.getSpecificItem(player, ModItems.TANK_TOP.get(), "body");
        if (!tankTop.isEmpty()) {
            state.addModifier(new BodysuitSkinModifier(TANK_TOP, TANK_TOP,
                    0xFFFFFFFF, true, TORSO_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(tankTop)) {
                int primaryTint = GarmentData.getPrimaryColor(tankTop, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(TANK_TOP_DYE, TANK_TOP_DYE,
                        primaryTint, true, TORSO_OUTER_HIDE));
            }
        }

        ItemStack armoredVest = StyleClothingApi.getSpecificItem(player, ModItems.ARMORED_VEST.get(), "body");
        if (!armoredVest.isEmpty()) {
            state.addModifier(new BodysuitSkinModifier(ARMORED_VEST, ARMORED_VEST,
                    0xFFFFFFFF, true, TORSO_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(armoredVest)) {
                int primaryTint = GarmentData.getPrimaryColor(armoredVest, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(ARMORED_VEST_DYE1, ARMORED_VEST_DYE1,
                        primaryTint, true, TORSO_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(armoredVest)) {
                int secondaryTint = GarmentData.getSecondaryColor(armoredVest, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(ARMORED_VEST_DYE2, ARMORED_VEST_DYE2,
                        secondaryTint, true, TORSO_OUTER_HIDE));
            }
        }

        ItemStack dressShirtAndVest = StyleClothingApi.getSpecificItem(player, ModItems.DRESS_SHIRT_AND_VEST.get(), "body");
        if (!dressShirtAndVest.isEmpty()) {
            ResourceLocation vestWide = garmentOverlay("dress_shirt_and_vest_wide_dye1");
            ResourceLocation vestSlim = garmentOverlay("dress_shirt_and_vest_slim_dye1");
            state.setVestTieMask(new SkinModifier(vestWide, vestSlim));
            state.addModifier(new BodysuitSkinModifier(garmentOverlay("dress_shirt_and_vest_wide"),
                    garmentOverlay("dress_shirt_and_vest_slim"), 0xFFFFFFFF, true, JACKET_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(dressShirtAndVest)) {
                state.addModifier(new BodysuitSkinModifier(vestWide, vestSlim,
                        GarmentData.getPrimaryColor(dressShirtAndVest, 0xFFFFFFFF), true, JACKET_OUTER_HIDE));
            }
            if (GarmentData.hasSecondaryColor(dressShirtAndVest)) {
                state.addModifier(new BodysuitSkinModifier(garmentOverlay("dress_shirt_and_vest_wide_dye2"),
                        garmentOverlay("dress_shirt_and_vest_slim_dye2"),
                        GarmentData.getSecondaryColor(dressShirtAndVest, 0xFFFFFFFF), true, JACKET_OUTER_HIDE));
            }
        }

        ItemStack dressShirt = StyleClothingApi.getSpecificItem(player, ModItems.DRESS_SHIRT.get(), "body");
        if (!dressShirt.isEmpty()) {
            state.addModifier(new BodysuitSkinModifier(DRESS_SHIRT_WIDE, DRESS_SHIRT_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(dressShirt)) {
                int primaryTint = GarmentData.getPrimaryColor(dressShirt, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(DRESS_SHIRT_WIDE_DYE1, DRESS_SHIRT_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(dressShirt)) {
                int secondaryTint = GarmentData.getSecondaryColor(dressShirt, 0xFFFFFFFF);
                state.addModifier(new BodysuitSkinModifier(DRESS_SHIRT_DYE2, DRESS_SHIRT_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.NETRUNNING_BODYSUIT.get(), "body")) {
            ItemStack netrunningBodysuit = StyleClothingApi.getSpecificItem(player, ModItems.NETRUNNING_BODYSUIT.get(), "body");
            int primaryTint = GarmentData.getPrimaryColor(netrunningBodysuit, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(netrunningBodysuit, 0xFFFFFFFF);


            state.addModifier(new BodysuitSkinModifier(NETRUNNING_BODYSUIT_WIDE, NETRUNNING_BODYSUIT_SLIM,
                    0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(netrunningBodysuit)) {
                state.addModifier(new BodysuitSkinModifier(NETRUNNING_BODYSUIT_WIDE_DYE1, NETRUNNING_BODYSUIT_SLIM_DYE1,
                        primaryTint, true, BODY_ONLY_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(netrunningBodysuit)) {
                state.addModifier(new BodysuitSkinModifier(NETRUNNING_BODYSUIT_WIDE_DYE2, NETRUNNING_BODYSUIT_SLIM_DYE2,
                        secondaryTint, true, BODY_ONLY_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.NETRUNNING_UNITARD.get(), "body")) {
            ItemStack netrunningUnitard = StyleClothingApi.getSpecificItem(player, ModItems.NETRUNNING_UNITARD.get(), "body");
            int primaryTint = GarmentData.getPrimaryColor(netrunningUnitard, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(netrunningUnitard, 0xFFFFFFFF);


            state.addModifier(new BodysuitSkinModifier(NET_UNITARD, NET_UNITARD,
                    0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(netrunningUnitard)) {
                state.addModifier(new BodysuitSkinModifier(NET_UNITARD_DYE1, NET_UNITARD_DYE1,
                        primaryTint, true, BODY_ONLY_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(netrunningUnitard)) {
                state.addModifier(new BodysuitSkinModifier(NET_UNITARD_DYE2, NET_UNITARD_DYE2,
                        secondaryTint, true, BODY_ONLY_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.MAXTAC_BODYSUIT.get(), "body")) {
            ItemStack maxTacSuit = StyleClothingApi.getSpecificItem(player, ModItems.MAXTAC_BODYSUIT.get(), "body");
            int primaryTint = GarmentData.getPrimaryColor(maxTacSuit, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(maxTacSuit, 0xFFFFFFFF);


            state.addModifier(new BodysuitSkinModifier(MAXTAC_WIDE, MAXTAC_SLIM,
                    0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(maxTacSuit)) {
                state.addModifier(new BodysuitSkinModifier(MAXTAC_WIDE_DYE1, MAXTAC_SLIM_DYE1,
                        primaryTint, true, BODY_ONLY_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.TRAUMA_TEAM_PADDED_ARMOR.get(), "body")) {
            ItemStack traumaTeamArmor = StyleClothingApi.getSpecificItem(player, ModItems.TRAUMA_TEAM_PADDED_ARMOR.get(), "body");
            int primaryTint = GarmentData.getPrimaryColor(traumaTeamArmor, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(traumaTeamArmor, 0xFFFFFFFF);


            state.addModifier(new BodysuitSkinModifier(TRAUMA_TEAM_WIDE, TRAUMA_TEAM_SLIM,
                    0xFFFFFFFF, true, BODY_ONLY_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(traumaTeamArmor)) {
                state.addModifier(new BodysuitSkinModifier(TRAUMA_TEAM_WIDE_DYE1, TRAUMA_TEAM_SLIM_DYE1,
                        primaryTint, true, BODY_ONLY_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(traumaTeamArmor)) {
                state.addModifier(new BodysuitSkinModifier(TRAUMA_TEAM_WIDE_DYE2, TRAUMA_TEAM_SLIM_DYE2,
                        secondaryTint, true, BODY_ONLY_OUTER_HIDE));
            }
        }

// HANDS
        ItemStack fingerlessGloves = StyleClothingApi.getSpecificItem(player, ModItems.FINGERLESS_GLOVES.get(), "hands");
        if (!fingerlessGloves.isEmpty()) {
            addGloveLayer(state, "fingerless_gloves", "", 0xFFFFFFFF);
            if (GarmentData.hasPrimaryColor(fingerlessGloves)) {
                addGloveLayer(state, "fingerless_gloves", "_dye", GarmentData.getPrimaryColor(fingerlessGloves, 0xFFFFFFFF));
            }
        }

        ItemStack armoredGauntlets = StyleClothingApi.getSpecificItem(player, ModItems.ARMORED_GAUNTLETS.get(), "hands");
        if (!armoredGauntlets.isEmpty()) {
            addGloveLayer(state, "armored_gauntlets", "", 0xFFFFFFFF);
            if (GarmentData.hasPrimaryColor(armoredGauntlets)) {
                addGloveLayer(state, "armored_gauntlets", "_dye1", GarmentData.getPrimaryColor(armoredGauntlets, 0xFFFFFFFF));
            }
            if (GarmentData.hasSecondaryColor(armoredGauntlets)) {
                addGloveLayer(state, "armored_gauntlets", "_dye2", GarmentData.getSecondaryColor(armoredGauntlets, 0xFFFFFFFF));
            }
        }

// BRACELET
        for (var equipped : StyleClothingApi.findAll(player, ModItems.HOLOWATCH.get())) {
            if (!equipped.slotIdentifier().equals("bracelet")) {
                continue;
            }
            boolean leftWrist = equipped.slotIndex() % 2 == 1;
            ItemStack watch = equipped.stack();
            addHolowatchLayer(state, leftWrist, "", 0xFFFFFFFF);
            if (GarmentData.hasPrimaryColor(watch)) {
                addHolowatchLayer(state, leftWrist, "_dye1", GarmentData.getPrimaryColor(watch, 0xFFFFFFFF));
            }
            if (GarmentData.hasSecondaryColor(watch)) {
                addHolowatchLayer(state, leftWrist, "_dye2", GarmentData.getSecondaryColor(watch, 0xFFFFFFFF));
            }
        }

// NECKLACE
        ItemStack ascot = StyleClothingApi.getSpecificItem(player, ModItems.ASCOT.get(), "necklace");
        if (!ascot.isEmpty()) {
            ResourceLocation base = garmentOverlay("ascot");
            state.addNecklaceModifier(new SkinModifier(base, base));
            if (GarmentData.hasPrimaryColor(ascot)) {
                ResourceLocation dye = garmentOverlay("ascot_dye");
                state.addNecklaceModifier(new SkinModifier(dye, dye, GarmentData.getPrimaryColor(ascot, 0xFFFFFFFF), false));
            }
        }

        ItemStack scarf = StyleClothingApi.getSpecificItem(player, ModItems.SCARF.get(), "necklace");
        if (!scarf.isEmpty()) {
            state.addNecklaceModifier(new SkinModifier(SCARF, SCARF));
            if (GarmentData.hasPrimaryColor(scarf)) {
                int tint = GarmentData.getPrimaryColor(scarf, 0xFFFFFFFF);
                state.addNecklaceModifier(new SkinModifier(SCARF_DYE, SCARF_DYE, tint, false));
            }
        }

        if (StyleClothingApi.hasSpecificItem(player, ModItems.GOLD_CHAIN.get(), "necklace")) {
            state.addNecklaceModifier(new SkinModifier(GOLD_CHAIN, GOLD_CHAIN));
        }

        if (StyleClothingApi.hasSpecificItem(player, ModItems.MESSY_TIE.get(), "necklace")) {
            ItemStack messyTie = StyleClothingApi.getSpecificItem(player, ModItems.MESSY_TIE.get(), "necklace");
            int primaryTint = GarmentData.getPrimaryColor(messyTie, 0xFFFFFFFF);

            state.addTieModifier(new SkinModifier(MESSY_TIE, MESSY_TIE,
                    0xFFFFFFFF, false));

            if (GarmentData.hasPrimaryColor(messyTie)) {
                state.addTieModifier(new SkinModifier(MESSY_TIE, MESSY_TIE,
                        primaryTint, false));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.TIE.get(), "necklace")) {
            ItemStack neckTie = StyleClothingApi.getSpecificItem(player, ModItems.TIE.get(), "necklace");
            int primaryTint = GarmentData.getPrimaryColor(neckTie, 0xFFFFFFFF);

            state.addTieModifier(new SkinModifier(TIE, TIE,
                    0xFFFFFFFF, false));

            if (GarmentData.hasPrimaryColor(neckTie)) {
                state.addTieModifier(new SkinModifier(TIE, TIE,
                        primaryTint, false));
            }
        }

// PANTS
        if (StyleClothingApi.hasSpecificItem(player, ModItems.KHAKI_PANTS.get(), "pants")) {
            ResourceLocation base = garmentOverlay("khaki_pants");
            state.addPantsModifier(new SkinModifier(base, base, 0xFFFFFFFF, true, PANTS_OUTER_HIDE));
        }

        ItemStack jeans = StyleClothingApi.getSpecificItem(player, ModItems.JEANS.get(), "pants");
        if (!jeans.isEmpty()) {
            state.addPantsModifier(new SkinModifier(JEANS, JEANS,
                    0xFFFFFFFF, true, PANTS_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(jeans)) {
                int primaryTint = GarmentData.getPrimaryColor(jeans, 0xFFFFFFFF);
                state.addPantsModifier(new SkinModifier(JEANS_DYE, JEANS_DYE,
                        primaryTint, true, PANTS_OUTER_HIDE));
            }
        }

        ItemStack rippedJeans = StyleClothingApi.getSpecificItem(player, ModItems.RIPPED_JEANS.get(), "pants");
        if (!rippedJeans.isEmpty()) {
            state.addPantsModifier(new SkinModifier(RIPPED_JEANS, RIPPED_JEANS,
                    0xFFFFFFFF, true, PANTS_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(rippedJeans)) {
                int primaryTint = GarmentData.getPrimaryColor(rippedJeans, 0xFFFFFFFF);
                state.addPantsModifier(new SkinModifier(RIPPED_JEANS_DYE, RIPPED_JEANS_DYE,
                        primaryTint, true, PANTS_OUTER_HIDE));
            }
        }

        ItemStack techwearPants = StyleClothingApi.getSpecificItem(player, ModItems.TECHWEAR_PANTS.get(), "pants");
        if (!techwearPants.isEmpty()) {
            state.addPantsModifier(new SkinModifier(TECHWEAR_PANTS, TECHWEAR_PANTS,
                    0xFFFFFFFF, true, PANTS_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(techwearPants)) {
                int primaryTint = GarmentData.getPrimaryColor(techwearPants, 0xFFFFFFFF);
                state.addPantsModifier(new SkinModifier(TECHWEAR_PANTS_DYE1, TECHWEAR_PANTS_DYE1,
                        primaryTint, true, PANTS_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(techwearPants)) {
                int secondaryTint = GarmentData.getSecondaryColor(techwearPants, 0xFFFFFFFF);
                state.addPantsModifier(new SkinModifier(TECHWEAR_PANTS_DYE2, TECHWEAR_PANTS_DYE2,
                        secondaryTint, true, PANTS_OUTER_HIDE));
            }
        }

        ItemStack suitTrousers = StyleClothingApi.getSpecificItem(player, ModItems.SUIT_TROUSERS.get(), "pants");
        if (!suitTrousers.isEmpty()) {
            int primaryTint = GarmentData.getPrimaryColor(suitTrousers, 0xFFFFFFFF);
            state.addPantsModifier(new SkinModifier(SUIT_TROUSERS, SUIT_TROUSERS,
                    primaryTint, true, PANTS_OUTER_HIDE));
        }

        if (StyleClothingApi.hasSpecificItem(player, ModItems.CAMO_PANTS.get(), "pants")) {
            ItemStack camoPants = StyleClothingApi.getSpecificItem(player, ModItems.CAMO_PANTS.get(), "pants");
            int primaryTint = GarmentData.getPrimaryColor(camoPants, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(camoPants, 0xFFFFFFFF);

            state.addPantsModifier(new SkinModifier(CAMO_PANTS, CAMO_PANTS,
                    0xFFFFFFFF, true, PANTS_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(camoPants)) {
                state.addPantsModifier(new SkinModifier(CAMO_PANTS_DYE1, CAMO_PANTS_DYE1,
                        primaryTint, true, PANTS_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(camoPants)) {
                state.addPantsModifier(new SkinModifier(CAMO_PANTS_DYE2, CAMO_PANTS_DYE2,
                        secondaryTint, true, PANTS_OUTER_HIDE));
            }
        }

        ItemStack leatherPants = StyleClothingApi.getSpecificItem(player, ModItems.LEATHER_PANTS.get(), "pants");
        if (!leatherPants.isEmpty()) {
            state.addPantsModifier(new SkinModifier(LEATHER_PANTS, LEATHER_PANTS,
                    0xFFFFFFFF, true, PANTS_OUTER_HIDE));
            if (GarmentData.hasPrimaryColor(leatherPants)) {
                state.addPantsModifier(new SkinModifier(LEATHER_PANTS_DYE, LEATHER_PANTS_DYE,
                        GarmentData.getPrimaryColor(leatherPants, 0xFFFFFFFF), true, PANTS_OUTER_HIDE));
            }
        }

// BELT
        ItemStack belt = StyleClothingApi.getSpecificItem(player,
                stack -> BELT_OVERLAYS.contains(BuiltInRegistries.ITEM.getKey(stack.getItem())), "belt");
        if (!belt.isEmpty()) {
            ResourceLocation texture = BuiltInRegistries.ITEM.getKey(belt.getItem())
                    .withPath(path -> "textures/entity/overlays/" + path + ".png");
            state.addPantsCoveringModifier(new SkinModifier(texture, texture));
            if (belt.is(ModItems.THIN_BELT_IRON.get()) && GarmentData.hasPrimaryColor(belt)) {
                state.addPantsCoveringModifier(new SkinModifier(THIN_BELT_IRON_DYE, THIN_BELT_IRON_DYE,
                        GarmentData.getPrimaryColor(belt, 0xFFFFFFFF), false));
            }
            if (belt.is(ModItems.SUSPENDERS.get())) {
                if (GarmentData.hasPrimaryColor(belt)) {
                    state.addPantsCoveringModifier(new SkinModifier(SUSPENDERS_DYE1, SUSPENDERS_DYE1,
                            GarmentData.getPrimaryColor(belt, 0xFFFFFFFF), false));
                }
                if (GarmentData.hasSecondaryColor(belt)) {
                    state.addPantsCoveringModifier(new SkinModifier(SUSPENDERS_DYE2, SUSPENDERS_DYE2,
                            GarmentData.getSecondaryColor(belt, 0xFFFFFFFF), false));
                }
            }
        }

// BACK
        if (StyleClothingApi.hasSpecificItem(player, ModItems.PUNKLIN_JACKET.get(), "back")) {
            ResourceLocation texture = garmentOverlay("punklin_jacket");
            state.addJacketModifier(new SkinModifier(texture, texture, 0xFFFFFFFF, true, JACKET_OUTER_HIDE));
        }

        ItemStack poncho = StyleClothingApi.getSpecificItem(player, ModItems.PONCHO.get(), "back");
        if (!poncho.isEmpty()) {
            EnumSet<SkinModifier.HideVanilla> ponchoHide = EnumSet.copyOf(JACKET_OUTER_HIDE);
            ponchoHide.add(SkinModifier.HideVanilla.HAT);
            state.addJacketModifier(new SkinModifier(PONCHO_WIDE, PONCHO_SLIM, 0xFFFFFFFF, true, ponchoHide));
            if (GarmentData.hasPrimaryColor(poncho)) {
                state.addJacketModifier(new SkinModifier(PONCHO_WIDE_DYE, PONCHO_SLIM_DYE,
                        GarmentData.getPrimaryColor(poncho, 0xFFFFFFFF), true, ponchoHide));
            }
        }

        ItemStack techwearPoncho = StyleClothingApi.getSpecificItem(player, ModItems.TECHWEAR_PONCHO.get(), "back");
        if (!techwearPoncho.isEmpty()) {
            EnumSet<SkinModifier.HideVanilla> ponchoHide = EnumSet.copyOf(JACKET_OUTER_HIDE);
            ponchoHide.add(SkinModifier.HideVanilla.HAT);
            state.addJacketModifier(new SkinModifier(TECHWEAR_PONCHO, TECHWEAR_PONCHO,
                    0xFFFFFFFF, true, ponchoHide));
            if (GarmentData.hasPrimaryColor(techwearPoncho)) {
                state.addJacketModifier(new SkinModifier(TECHWEAR_PONCHO_DYE1, TECHWEAR_PONCHO_DYE1,
                        GarmentData.getPrimaryColor(techwearPoncho, 0xFFFFFFFF), true, ponchoHide));
            }
            if (GarmentData.hasSecondaryColor(techwearPoncho)) {
                state.addJacketModifier(new SkinModifier(TECHWEAR_PONCHO_DYE2, TECHWEAR_PONCHO_DYE2,
                        GarmentData.getSecondaryColor(techwearPoncho, 0xFFFFFFFF), true, ponchoHide));
            }
        }

        ItemStack techwearJacket = StyleClothingApi.getSpecificItem(player, ModItems.TECHWEAR_JACKET.get(), "back");
        if (!techwearJacket.isEmpty()) {
            state.addJacketModifier(new SkinModifier(TECHWEAR_JACKET_WIDE, TECHWEAR_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(techwearJacket)) {
                int primaryTint = GarmentData.getPrimaryColor(techwearJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(TECHWEAR_JACKET_WIDE_DYE1, TECHWEAR_JACKET_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(techwearJacket)) {
                int secondaryTint = GarmentData.getSecondaryColor(techwearJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(TECHWEAR_JACKET_WIDE_DYE2, TECHWEAR_JACKET_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }

        ItemStack trenchcoat = StyleClothingApi.getSpecificItem(player, ModItems.TRENCHCOAT.get(), "back");
        if (!trenchcoat.isEmpty()) {
            state.addJacketModifier(new SkinModifier(TRENCHCOAT_WIDE, TRENCHCOAT_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(trenchcoat)) {
                int primaryTint = GarmentData.getPrimaryColor(trenchcoat, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(TRENCHCOAT_WIDE_DYE1, TRENCHCOAT_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(trenchcoat)) {
                int secondaryTint = GarmentData.getSecondaryColor(trenchcoat, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(TRENCHCOAT_WIDE_DYE2, TRENCHCOAT_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }

        ItemStack leatherTrenchcoat = StyleClothingApi.getSpecificItem(player, ModItems.LEATHER_TRENCHCOAT.get(), "back");
        if (!leatherTrenchcoat.isEmpty()) {
            state.addJacketModifier(new SkinModifier(LEATHER_TRENCHCOAT_WIDE, LEATHER_TRENCHCOAT_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(leatherTrenchcoat)) {
                int primaryTint = GarmentData.getPrimaryColor(leatherTrenchcoat, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(LEATHER_TRENCHCOAT_WIDE_DYE, LEATHER_TRENCHCOAT_SLIM_DYE,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }
        }

        ItemStack bomberJacket = StyleClothingApi.getSpecificItem(player, ModItems.BOMBER_JACKET.get(), "back");
        if (!bomberJacket.isEmpty()) {
            state.addJacketModifier(new SkinModifier(BOMBER_JACKET_WIDE, BOMBER_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(bomberJacket)) {
                int primaryTint = GarmentData.getPrimaryColor(bomberJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(BOMBER_JACKET_WIDE_DYE1, BOMBER_JACKET_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(bomberJacket)) {
                int secondaryTint = GarmentData.getSecondaryColor(bomberJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(BOMBER_JACKET_WIDE_DYE2, BOMBER_JACKET_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }

        ItemStack suitJacket = StyleClothingApi.getSpecificItem(player, ModItems.SUIT_JACKET.get(), "back");
        if (!suitJacket.isEmpty()) {
            state.addJacketModifier(new SkinModifier(SUIT_JACKET_WIDE, SUIT_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(suitJacket)) {
                int primaryTint = GarmentData.getPrimaryColor(suitJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(SUIT_JACKET_WIDE_DYE1, SUIT_JACKET_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(suitJacket)) {
                int secondaryTint = GarmentData.getSecondaryColor(suitJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(SUIT_JACKET_WIDE_DYE2, SUIT_JACKET_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        ItemStack denimJacket = StyleClothingApi.getSpecificItem(player, ModItems.DENIM_JACKET.get(), "back");
        if (!denimJacket.isEmpty()) {
            state.addJacketModifier(new SkinModifier(DENIM_JACKET_WIDE, DENIM_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(denimJacket)) {
                int primaryTint = GarmentData.getPrimaryColor(denimJacket, 0xFFFFFFFF);
                state.addJacketModifier(new SkinModifier(DENIM_JACKET_WIDE_DYE, DENIM_JACKET_SLIM_DYE,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.LEATHER_JACKET1.get(), "back")) {
            ItemStack leatherJacket1 = StyleClothingApi.getSpecificItem(player, ModItems.LEATHER_JACKET1.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(leatherJacket1, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(leatherJacket1, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(LEATHER_JACKET1_WIDE, LEATHER_JACKET1_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(leatherJacket1)) {
                state.addJacketModifier(new SkinModifier(LEATHER_JACKET1_WIDE_DYE1, LEATHER_JACKET1_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(leatherJacket1)) {
                state.addJacketModifier(new SkinModifier(LEATHER_JACKET1_WIDE_DYE2, LEATHER_JACKET1_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }

            state.addJacketHighlight(new SkinHighlight(LEATHER_JACKET1_WIDE_DYE2, LEATHER_JACKET1_SLIM_DYE2,
                    secondaryTint, true, true));

        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.EMT_JACKET.get(), "back")) {
            ItemStack emtJacket = StyleClothingApi.getSpecificItem(player, ModItems.EMT_JACKET.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(emtJacket, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(emtJacket, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(EMT_JACKET_WIDE, EMT_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(emtJacket)) {
                state.addJacketModifier(new SkinModifier(EMT_JACKET_WIDE_DYE1, EMT_JACKET_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(emtJacket)) {
                state.addJacketModifier(new SkinModifier(EMT_JACKET_WIDE_DYE2, EMT_JACKET_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.HIGH_CROPPED_LEATHER_JACKET.get(), "back")) {
            ItemStack highCropJacket = StyleClothingApi.getSpecificItem(player, ModItems.HIGH_CROPPED_LEATHER_JACKET.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(highCropJacket, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(highCropJacket, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(HIGH_CROPPED_LEATHER_JACKET_WIDE, HIGH_CROPPED_LEATHER_JACKET_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(highCropJacket)) {
                state.addJacketModifier(new SkinModifier(HIGH_CROPPED_LEATHER_JACKET_WIDE_DYE1, HIGH_CROPPED_LEATHER_JACKET_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(highCropJacket)) {
                state.addJacketModifier(new SkinModifier(HIGH_CROPPED_LEATHER_JACKET_WIDE_DYE2, HIGH_CROPPED_LEATHER_JACKET_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.LABCOAT1.get(), "back")) {
            ItemStack labcoat1 = StyleClothingApi.getSpecificItem(player, ModItems.LABCOAT1.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(labcoat1, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(labcoat1, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(LABCOAT1_WIDE, LABCOAT1_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(labcoat1)) {
                state.addJacketModifier(new SkinModifier(LABCOAT1_WIDE_DYE1, LABCOAT1_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(labcoat1)) {
                state.addJacketModifier(new SkinModifier(LABCOAT1_WIDE_DYE2, LABCOAT1_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.LABCOAT2.get(), "back")) {
            ItemStack labcoat2 = StyleClothingApi.getSpecificItem(player, ModItems.LABCOAT2.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(labcoat2, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(labcoat2, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(LABCOAT2_WIDE, LABCOAT2_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(labcoat2)) {
                state.addJacketModifier(new SkinModifier(LABCOAT2_WIDE_DYE1, LABCOAT2_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(labcoat2)) {
                state.addJacketModifier(new SkinModifier(LABCOAT2_WIDE_DYE2, LABCOAT2_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));
            }
        }
        if (StyleClothingApi.hasSpecificItem(player, ModItems.BAGGY_SWEATSHIRT.get(), "back")) {
            ItemStack baggySweatshirt = StyleClothingApi.getSpecificItem(player, ModItems.BAGGY_SWEATSHIRT.get(), "back");
            int primaryTint = GarmentData.getPrimaryColor(baggySweatshirt, 0xFFFFFFFF);
            int secondaryTint = GarmentData.getSecondaryColor(baggySweatshirt, 0xFFFFFFFF);

            state.addJacketModifier(new SkinModifier(BAGGY_SWEATSHIRT_WIDE, BAGGY_SWEATSHIRT_SLIM,
                    0xFFFFFFFF, true, JACKET_OUTER_HIDE));

            if (GarmentData.hasPrimaryColor(baggySweatshirt)) {
                state.addJacketModifier(new SkinModifier(BAGGY_SWEATSHIRT_WIDE_DYE1, BAGGY_SWEATSHIRT_SLIM_DYE1,
                        primaryTint, true, JACKET_OUTER_HIDE));
            }

            if (GarmentData.hasSecondaryColor(baggySweatshirt)) {
                state.addJacketModifier(new SkinModifier(BAGGY_SWEATSHIRT_WIDE_DYE2, BAGGY_SWEATSHIRT_SLIM_DYE2,
                        secondaryTint, true, JACKET_OUTER_HIDE));

                state.addJacketHighlight(new SkinHighlight(BAGGY_SWEATSHIRT_WIDE_DYE2, BAGGY_SWEATSHIRT_SLIM_DYE2,
                        secondaryTint, true, true));
            } else {
                state.addJacketHighlight(new SkinHighlight(BAGGY_SWEATSHIRT_WIDE_HIGHLIGHT, BAGGY_SWEATSHIRT_SLIM_HIGHLIGHT,
                        0xFFFFFFFF, true, true));

            }
        }








// FEET
        EnumSet<SkinModifier.OverlayPart> footwearParts = EnumSet.of(
                SkinModifier.OverlayPart.LEFT_LEG, SkinModifier.OverlayPart.RIGHT_LEG,
                SkinModifier.OverlayPart.LEFT_PANTS, SkinModifier.OverlayPart.RIGHT_PANTS);
        ItemStack loafers = StyleClothingApi.getSpecificItem(player, ModItems.LOAFERS.get(), "feet");
        if (!loafers.isEmpty()) {
            ResourceLocation base = garmentOverlay("loafers");
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(base, base, 0xFFFFFFFF, footwearParts));
            if (GarmentData.hasPrimaryColor(loafers)) {
                ResourceLocation dye = garmentOverlay("loafers_dye");
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(dye, dye,
                        GarmentData.getPrimaryColor(loafers, 0xFFFFFFFF), footwearParts));
            }
        }

        ItemStack sneakers = StyleClothingApi.getSpecificItem(player, ModItems.SNEAKERS.get(), "feet");
        if (!sneakers.isEmpty()) {
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(SNEAKERS, SNEAKERS, 0xFFFFFFFF, footwearParts));

            if (GarmentData.hasPrimaryColor(sneakers)) {
                int tint = GarmentData.getPrimaryColor(sneakers, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(SNEAKERS_DYE1, SNEAKERS_DYE1, tint, footwearParts));
            }

            if (GarmentData.hasSecondaryColor(sneakers)) {
                int tint = GarmentData.getSecondaryColor(sneakers, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(SNEAKERS_DYE2, SNEAKERS_DYE2, tint, footwearParts));
            }
        }

        ItemStack highTopSneakers = StyleClothingApi.getSpecificItem(player, ModItems.HIGH_TOP_SNEAKERS.get(), "feet");
        if (!highTopSneakers.isEmpty()) {
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(HIGH_TOP_SNEAKERS, HIGH_TOP_SNEAKERS, 0xFFFFFFFF, footwearParts));

            if (GarmentData.hasPrimaryColor(highTopSneakers)) {
                int tint = GarmentData.getPrimaryColor(highTopSneakers, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(HIGH_TOP_SNEAKERS_DYE1, HIGH_TOP_SNEAKERS_DYE1, tint, footwearParts));
            }

            if (GarmentData.hasSecondaryColor(highTopSneakers)) {
                int tint = GarmentData.getSecondaryColor(highTopSneakers, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(HIGH_TOP_SNEAKERS_DYE2, HIGH_TOP_SNEAKERS_DYE2, tint, footwearParts));
            }
        }

        ItemStack combatBoots = StyleClothingApi.getSpecificItem(player, ModItems.COMBAT_BOOTS.get(), "feet");
        if (!combatBoots.isEmpty()) {
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(COMBAT_BOOTS, COMBAT_BOOTS, 0xFFFFFFFF, footwearParts));

            if (GarmentData.hasPrimaryColor(combatBoots)) {
                int tint = GarmentData.getPrimaryColor(combatBoots, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(COMBAT_BOOTS_DYE1, COMBAT_BOOTS_DYE1, tint, footwearParts));
            }

            if (GarmentData.hasSecondaryColor(combatBoots)) {
                int tint = GarmentData.getSecondaryColor(combatBoots, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(COMBAT_BOOTS_DYE2, COMBAT_BOOTS_DYE2, tint, footwearParts));
            }
        }

        ItemStack leatherCombatBoots = StyleClothingApi.getSpecificItem(player, ModItems.LEATHER_COMBAT_BOOTS.get(), "feet");
        if (!leatherCombatBoots.isEmpty()) {
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(LEATHER_COMBAT_BOOTS, LEATHER_COMBAT_BOOTS, 0xFFFFFFFF, footwearParts));

            if (GarmentData.hasPrimaryColor(leatherCombatBoots)) {
                int tint = GarmentData.getPrimaryColor(leatherCombatBoots, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(LEATHER_COMBAT_BOOTS_DYE, LEATHER_COMBAT_BOOTS_DYE, tint, footwearParts));
            }
        }

        ItemStack leatherHeeledBoots = StyleClothingApi.getSpecificItem(player, ModItems.LEATHER_HEELED_BOOTS.get(), "feet");
        if (!leatherHeeledBoots.isEmpty()) {
            state.addPantsCoveringModifier(SkinModifier.overlayOnly(LEATHER_HEELED_BOOTS, LEATHER_HEELED_BOOTS, 0xFFFFFFFF, footwearParts));

            if (GarmentData.hasPrimaryColor(leatherHeeledBoots)) {
                int tint = GarmentData.getPrimaryColor(leatherHeeledBoots, 0xFFFFFFFF);
                state.addPantsCoveringModifier(SkinModifier.overlayOnly(LEATHER_HEELED_BOOTS_DYE, LEATHER_HEELED_BOOTS_DYE, tint, footwearParts));
            }
        }

        addDatapackClothing(player, state, BODY_ONLY_OUTER_HIDE, JACKET_OUTER_HIDE, PANTS_OUTER_HIDE, HEAD_OUTER_HIDE);
        return state;
    }

    private static void addGloveLayer(SkinModifierState state, String name, String suffix, int color) {
        state.addModifier(new GloveSkinModifier(
                garmentOverlay(name + "_wide" + suffix), garmentOverlay(name + "_slim" + suffix), color));
    }

    private static void addHolowatchLayer(SkinModifierState state, boolean leftWrist, String suffix, int color) {
        String wide = leftWrist ? "holowatch_left_wide" : "holowatch";
        String slim = leftWrist ? "holowatch_left_slim" : "holowatch_right_slim";
        state.addModifier(new BraceletSkinModifier(garmentOverlay(wide + suffix), garmentOverlay(slim + suffix), color, false));
    }

    private static ResourceLocation garmentOverlay(String textureName) {
        return ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "textures/entity/overlays/" + textureName + ".png");
    }

    private static void addDatapackClothing(LivingEntity entity, SkinModifierState state,
                                          EnumSet<SkinModifier.HideVanilla> bodyHide,
                                          EnumSet<SkinModifier.HideVanilla> jacketHide,
                                          EnumSet<SkinModifier.HideVanilla> pantsHide,
                                          EnumSet<SkinModifier.HideVanilla> headHide) {
        for (var equipped : StyleClothingApi.findAll(entity, ModItems.CUSTOM_CLOTHING.get())) {
            var definition = equipped.stack().get(ModDataComponents.DATAPACK_CLOTHING.get());
            if (definition == null || !definition.slot().equals(equipped.slotIdentifier())) continue;

            ResourceLocation wide = definition.wideOverlay().orElseGet(() -> definition.slimOverlay().orElse(null));
            if (wide == null) continue;
            ResourceLocation slim = definition.slimOverlay().orElse(wide);
            var resources = Minecraft.getInstance().getResourceManager();
            boolean hasWide = resources.getResource(wide).isPresent();
            boolean hasSlim = resources.getResource(slim).isPresent();
            if (!hasWide && !hasSlim) continue;
            if (!hasWide) wide = slim;
            if (!hasSlim) slim = wide;

            switch (definition.slot()) {
                case "body" -> state.addModifier(new BodysuitSkinModifier(wide, slim, -1, true, bodyHide));
                case "back" -> state.addJacketModifier(new SkinModifier(wide, slim, -1, true, jacketHide));
                case "pants" -> state.addPantsModifier(new SkinModifier(wide, slim, -1, true, pantsHide));
                case "head" -> state.addModifier(new SkinModifier(wide, slim, -1, true, headHide));
                case "necklace" -> state.addNecklaceModifier(new SkinModifier(wide, slim));
                case "bracelet" -> state.addModifier(new BraceletSkinModifier(wide, slim, definition.overJacket()));
                case "hands" -> state.addModifier(new GloveSkinModifier(wide, slim, -1));
                case "feet" -> state.addPantsCoveringModifier(new SkinModifier(wide, slim));
                default -> state.addModifier(new SkinModifier(wide, slim));
            }
        }
    }



    /* ---------------------------------------------------------------------------------------------------------------------------------- */

    private static boolean isItem(ItemStack stack, ResourceLocation itemId) {
        if (stack == null || stack.isEmpty() || itemId == null) return false;

        ResourceLocation stackId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return itemId.equals(stackId);
    }

    private static boolean hasMermodMoisturizerComponent(ItemStack necklace) {
        DataComponentType<?> type = getMermodNecklaceModifiersComponentType();
        if (type == null) return false;
        Object componentValue = necklace.get(type);
        if (componentValue == null) return false;
        return componentContainsMoisturizer(componentValue);
    }
    private static DataComponentType<?> getMermodNecklaceModifiersComponentType() {
        if (MERMOD_NECKLACE_MODIFIERS_COMPONENT != null) return MERMOD_NECKLACE_MODIFIERS_COMPONENT;
        DataComponentType<?> t;

        t = BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.fromNamespaceAndPath("mermod", "necklace_modifiers"));
        if (t != null) return MERMOD_NECKLACE_MODIFIERS_COMPONENT = t;

        t = BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.fromNamespaceAndPath("mermod", "necklace_modifiers_component_type"));
        if (t != null) return MERMOD_NECKLACE_MODIFIERS_COMPONENT = t;

        t = BuiltInRegistries.DATA_COMPONENT_TYPE.get(ResourceLocation.fromNamespaceAndPath("mermod", "necklace_modifiers_component"));
        if (t != null) return MERMOD_NECKLACE_MODIFIERS_COMPONENT = t;

        DataComponentType<?> best = null;
        int bestScore = -1;

        for (ResourceLocation id : BuiltInRegistries.DATA_COMPONENT_TYPE.keySet()) {
            if (!"mermod".equals(id.getNamespace())) continue;
            String p = id.getPath();

            int score = 0;
            if (p.contains("necklace")) score += 3;
            if (p.contains("modifier")) score += 3;
            if (p.contains("modifiers")) score += 2;
            if (p.contains("component")) score += 1;

            if (score > bestScore) {
                DataComponentType<?> candidate = BuiltInRegistries.DATA_COMPONENT_TYPE.get(id);
                if (candidate != null) {
                    best = candidate;
                    bestScore = score;
                }
            }
        }

        MERMOD_NECKLACE_MODIFIERS_COMPONENT = best;
        return best;
    }
    private static boolean componentContainsMoisturizer(Object necklaceModifiersComponent) {
        if (MERMOD_REFLECTION_FAILED) return false;
        if (!MERMOD_REFLECTION_READY) {
            try {
                MERMOD_COMPONENT_MODIFIERS_METHOD = necklaceModifiersComponent.getClass().getMethod("modifiers");

                Class<?> necklaceModifierClass = Class.forName("io.github.thatpreston.mermod.item.modifier.NecklaceModifier");
                MERMOD_MODIFIER_ID_METHOD = necklaceModifierClass.getMethod("id");
                MERMOD_REFLECTION_READY = true;
            } catch (Throwable t) {
                MERMOD_REFLECTION_FAILED = true;
                return false;
            }
        }

        try {
            Object mapObj = MERMOD_COMPONENT_MODIFIERS_METHOD.invoke(necklaceModifiersComponent);
            if (!(mapObj instanceof Map<?, ?> map)) return false;

            Collection<?> values = map.values();
            for (Object mod : values) {
                if (mod == null) continue;

                Object idObj = MERMOD_MODIFIER_ID_METHOD.invoke(mod);
                if (!(idObj instanceof String rawId)) continue;

                if (isMoisturizerId(rawId)) return true;
            }
        } catch (Throwable ignored) {}

        return false;
    }
    private static boolean isMoisturizerId(String rawId) {
        if (rawId == null || rawId.isBlank()) return false;
        String s = rawId;

        int colon = s.indexOf(':');
        if (colon >= 0 && colon + 1 < s.length()) s = s.substring(colon + 1);

        if (s.endsWith("_modifier")) s = s.substring(0, s.length() - "_modifier".length());

        return "tail_moisturizer".equals(s);
    }

    static PlayerCyberwareData getVisualCyberware(AbstractClientPlayer player) {
        PlayerCyberwareData data = PlayerCyberwareData.getForVisual(player, player.registryAccess());
        return data != null ? data : tryBuildCyberwareDataFromSnapshot(player);
    }

    private static PlayerCyberwareData tryBuildCyberwareDataFromSnapshot(AbstractClientPlayer player) {
        if (player == null) {
            return null;
        }

        CompoundTag pd = player.getPersistentData();

        if (!pd.contains(PlayerCyberwareData.HOLO_SNAPSHOT_CYBERWARE, net.minecraft.nbt.Tag.TAG_COMPOUND)) {
            return null;
        }

        CompoundTag snap = pd.getCompound(PlayerCyberwareData.HOLO_SNAPSHOT_CYBERWARE);
        if (snap.isEmpty()) {
            return null;
        }

        return PlayerCyberwareData.fromSnapshotTag(snap, player.registryAccess());
    }
}
