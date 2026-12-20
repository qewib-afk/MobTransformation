package net.qewib.mobtransformation.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.qewib.mobtransformation.MobTransformation;

public record FormSyncPayload(int entityId, String form) implements CustomPacketPayload {
    public static final Type<FormSyncPayload> TYPE = new Type<>(
        Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "sync_form"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FormSyncPayload> STREAM_CODEC =
        StreamCodec.composite(ByteBufCodecs.VAR_INT, FormSyncPayload::entityId,
            ByteBufCodecs.STRING_UTF8, FormSyncPayload::form, FormSyncPayload::new);
    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(TYPE, STREAM_CODEC);
    }
}
