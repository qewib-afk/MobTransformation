package net.qewib.mobtransformation.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.neoforged.neoforge.event.entity.EntityEvent;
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
        player.refreshDimensions();
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(player,
            new FormSyncPayload(player.getId(), requested));
    }

    public static void onEntitySize(EntityEvent.Size event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        String form = player.getPersistentData().getString("mobtransformation.form").orElse("");
        if (form.isEmpty() || form.equals("human")) return;
        if (event.getPose() != Pose.STANDING && event.getPose() != Pose.CROUCHING) return;
        float width, height, eye;
        switch (form) {
            case "spider" -> { width = 1.35F; height = 0.9F; eye = 0.72F; }
            case "bat" -> { width = 0.55F; height = 0.9F; eye = 0.68F; }
            case "wolf" -> { width = 0.75F; height = 0.95F; eye = 0.72F; }
            case "cow" -> { width = 0.9F; height = 1.4F; eye = 1.15F; }
            case "enderman" -> { width = 0.6F; height = 2.9F; eye = 2.55F; }
            case "warden" -> { width = 0.9F; height = 2.9F; eye = 2.45F; }
            case "creeper" -> { width = 0.6F; height = 1.7F; eye = 1.45F; }
            case "skeleton" -> { width = 0.6F; height = 1.99F; eye = 1.74F; }
            default -> { width = 0.6F; height = 1.95F; eye = 1.62F; }
        }
        if (event.getPose() == Pose.CROUCHING) {
            height = Math.min(height, 1.5F);
            eye = Math.min(eye, 1.27F);
        }
        event.setNewSize(EntityDimensions.scalable(width, height).withEyeHeight(eye));
    }

    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer tracker
            && event.getTarget() instanceof ServerPlayer target) {
            String form = target.getPersistentData().getString("mobtransformation.form").orElse("human");
            PacketDistributor.sendToPlayer(tracker, new FormSyncPayload(target.getId(), form));
        }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (player.level().isClientSide() || !player.isAlive()) return;
        String form = player.getPersistentData().getString("mobtransformation.form").orElse("");
        if (form.isEmpty() || form.equals("human")) return;
        long now = player.level().getGameTime();
        switch (form) {
            case "zombie" -> {
                if (player.getHealth() < player.getMaxHealth() && now % 100 == 0) player.heal(1.0F);
                // Vanilla zombie daylight burning, including rain/water and helmet protection.
                if (player.level().isBrightOutside() && player.level().canSeeSky(player.blockPosition())
                    && player.level().getMaxLocalRawBrightness(player.blockPosition()) > 11
                    && !player.isInWater() && !player.level().isRainingAt(player.blockPosition())
                    && player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).isEmpty()
                    && player.getRandom().nextInt(30) == 0) {
                    player.setRemainingFireTicks(160);
                }
                MobBehaviorEvents.tickZombieRelations(player);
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
        net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(new FormPayload(form));
    }
}