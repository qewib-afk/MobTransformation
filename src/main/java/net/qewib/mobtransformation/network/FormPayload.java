package net.qewib.mobtransformation.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.qewib.mobtransformation.MobTransformation;

public record FormPayload(String form) implements CustomPacketPayload {
    public static final Type<FormPayload> TYPE = new Type<>(
        Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "set_form"));
    public static final StreamCodec<RegistryFriendlyByteBuf, FormPayload> STREAM_CODEC =
        StreamCodec.composite(ByteBufCodecs.STRING_UTF8, FormPayload::form, FormPayload::new);

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
            .playToServer(TYPE, STREAM_CODEC, FormPayload::handle);
    }

    private static void handle(FormPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) return;
        String requested = payload.form().toLowerCase(java.util.Locale.ROOT);
        if (!requested.equals("human") && !java.util.Arrays.asList(MobTransformation.FORMS).contains(requested)) return;
        player.getPersistentData().putString("mobtransformation.form", requested);
        player.displayClientMessage(Component.literal(
            requested.equals("human") ? "Returned to human form." : "Selected form: " + requested), true);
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
            case "skeleton" -> {
                if (now % 40 == 0) player.getPersistentData().putBoolean("mobtransformation.bone_archer", true);
            }
            case "spider" -> {
                if (player.horizontalCollision && player.isCrouching()) player.setDeltaMovement(
                    player.getDeltaMovement().x, Math.max(player.getDeltaMovement().y, 0.18), player.getDeltaMovement().z);
            }
            case "wolf" -> {
                if (player.isSprinting() && now % 20 == 0) player.setSprinting(true);
            }
            case "bat" -> {
                if (!player.onGround() && !player.getAbilities().flying) {
                    player.setDeltaMovement(player.getDeltaMovement().x,
                        Math.max(player.getDeltaMovement().y, -0.08), player.getDeltaMovement().z);
                }
            }
            case "creeper", "cow", "enderman", "warden" -> { }
            default -> { }
        }
    }

    public static void send(String form) {\n        net.qewib.mobtransformation.client.ClientFormState.set(form);\n        PacketDistributor.sendToServer(new FormPayload(form));\n    }
}
