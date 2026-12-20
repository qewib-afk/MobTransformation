package net.qewib.mobtransformation.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.qewib.mobtransformation.MobTransformation;

public record FormPayload(String form) implements CustomPacketPayload {
    public static final Type<FormPayload> TYPE = new Type<>(
        Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "set_form"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FormPayload> STREAM_CODEC =
        StreamCodec.composite(ByteBufCodecs.STRING_UTF8, FormPayload::form, FormPayload::new);

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, STREAM_CODEC, FormPayload::handle);
    }

    private static void handle(FormPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) return;
        String requested = payload.form().toLowerCase(java.util.Locale.ROOT);
        if (!requested.equals("human") && !java.util.Arrays.asList(MobTransformation.FORMS).contains(requested)) return;
        player.getPersistentData().putString("mobtransformation.form", requested);
        player.displayClientMessage(Component.literal(
            requested.equals("human") ? "Returned to human form." : "Selected form: " + requested), true);
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(player,
            new FormSyncPayload(player.getId(), requested));
    }

    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer tracker
            && event.getTarget() instanceof ServerPlayer target) {
            String form = target.getPersistentData().getString("mobtransformation.form");
            if (form.isEmpty()) form = "human";
            PacketDistributor.sendToPlayer(tracker, new FormSyncPayload(target.getId(), form));
        }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.level().isClientSide() || !player.isAlive()) return;
        String form = player.getPersistentData().getString("mobtransformation.form");
        if (form.isEmpty() || form.equals("human")) return;
        long now = player.level().getGameTime();
        switch (form) {
            case "zombie" -> {
                if (player.getHealth() < player.getMaxHealth() && now % 100 == 0) player.heal(1.0F);
            }
            case "spider" -> {
                if (player.horizontalCollision && player.isCrouching()) player.setDeltaMovement(
                    player.getDeltaMovement().x, Math.max(player.getDeltaMovement().y, 0.18), player.getDeltaMovement().z);
            }
            case "bat" -> {
                if (!player.onGround() && !player.getAbilities().flying) {
                    player.setDeltaMovement(player.getDeltaMovement().x,
                        Math.max(player.getDeltaMovement().y, -0.08), player.getDeltaMovement().z);
                }
            }
            default -> { }
        }
    }

    public static void send(String form) {
        PacketDistributor.sendToServer(new FormPayload(form));
    }
}
