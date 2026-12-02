package com.perigrine3.styleoversubstance.styleoversubstance.network;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class ChemSkinColor {
    public static final int DEFAULT = 0xFFFFFF;
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Styleoversubstance.MODID);
    private static final Supplier<AttachmentType<Integer>> COLOR = ATTACHMENTS.register("chemskin_color",
            () -> AttachmentType.builder(() -> DEFAULT).serialize(Codec.intRange(0, DEFAULT))
                    .copyOnDeath().sync(ByteBufCodecs.INT).build());

    private ChemSkinColor() {}

    public static int get(Player player) {
        return player.getExistingData(COLOR).orElse(DEFAULT);
    }

    public static void set(Player player, int rgb) {
        int color = rgb & DEFAULT;
        if (get(player) != color) player.setData(COLOR, color);
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(SetColor.TYPE, SetColor.CODEC,
                (payload, context) -> set(context.player(), payload.rgb()));
    }

    public record SetColor(int rgb) implements CustomPacketPayload {
        private static final Type<SetColor> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "set_chemskin_color"));
        private static final StreamCodec<ByteBuf, SetColor> CODEC =
                StreamCodec.composite(ByteBufCodecs.INT, SetColor::rgb, SetColor::new);

        @Override
        public Type<SetColor> type() {
            return TYPE;
        }
    }
}
