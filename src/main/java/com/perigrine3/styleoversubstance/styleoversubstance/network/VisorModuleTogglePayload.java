package com.perigrine3.styleoversubstance.styleoversubstance.network;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorModuleToggles;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public record VisorModuleTogglePayload(int wheelIndex, boolean enabled) implements CustomPacketPayload {
    private static final Type<VisorModuleTogglePayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "toggle_visor_module"));
    private static final StreamCodec<ByteBuf, VisorModuleTogglePayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, VisorModuleTogglePayload::wheelIndex,
            ByteBufCodecs.BOOL, VisorModuleTogglePayload::enabled,
            VisorModuleTogglePayload::new);

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, (payload, context) ->
                VisorModuleToggles.setEnabled(context.player(), payload.wheelIndex(), payload.enabled()));
    }

    @Override
    public Type<VisorModuleTogglePayload> type() {
        return TYPE;
    }
}
