package dev.doorsdabeater.axiomobile.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record BuilderRequest(int action, float value) implements CustomPacketPayload {
    public static final Type<BuilderRequest> TYPE = new Type<>(Identifier.fromNamespaceAndPath("axiomobile", "builder_request"));
    public static final StreamCodec<RegistryFriendlyByteBuf, BuilderRequest> CODEC = StreamCodec.of(
        (buf, packet) -> { buf.writeVarInt(packet.action); buf.writeFloat(packet.value); },
        buf -> new BuilderRequest(buf.readVarInt(), buf.readFloat())
    );
    @Override public Type<BuilderRequest> type() { return TYPE; }
}
