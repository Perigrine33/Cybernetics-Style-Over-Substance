package com.perigrine3.styleoversubstance.styleoversubstance.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;
import java.util.Set;

public record DatapackClothing(String slot, Optional<ResourceLocation> wideOverlay, Optional<ResourceLocation> slimOverlay,
                              boolean overJacket) {
    private static final Set<String> SLOTS = Set.of("head", "necklace", "back", "body", "pants", "feet",
            "hands", "bracelet", "ring", "belt", "charm", "bundle", "quiver");

    public static final Codec<DatapackClothing> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.validate(slot -> SLOTS.contains(slot)
                    ? DataResult.success(slot) : DataResult.error(() -> "Unsupported clothing slot: " + slot))
                    .fieldOf("slot").forGetter(DatapackClothing::slot),
            ResourceLocation.CODEC.optionalFieldOf("wide_overlay").forGetter(DatapackClothing::wideOverlay),
            ResourceLocation.CODEC.optionalFieldOf("slim_overlay").forGetter(DatapackClothing::slimOverlay),
            Codec.BOOL.optionalFieldOf("over_jacket", false).forGetter(DatapackClothing::overJacket)
    ).apply(instance, DatapackClothing::new));
}
