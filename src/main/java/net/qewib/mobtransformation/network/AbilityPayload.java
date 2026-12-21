package net.qewib.mobtransformation.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.qewib.mobtransformation.MobTransformation;

public record AbilityPayload(boolean activate) implements CustomPacketPayload {
    public static final Type<AbilityPayload> TYPE = new Type<>(
        Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "use_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, AbilityPayload> STREAM_CODEC =
        StreamCodec.unit(new AbilityPayload(true));

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, STREAM_CODEC, AbilityPayload::handle);
    }

    private static void handle(AbilityPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player) || !player.isAlive()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        String form = player.getPersistentData().getString("mobtransformation.form").orElse("");
        if (!java.util.Arrays.asList(MobTransformation.FORMS).contains(form)) return;
        long now = level.getGameTime();
        long ready = player.getPersistentData().getLong("mobtransformation.ability_ready").orElse(0L);
        if (now < ready) return;
        player.getPersistentData().putLong("mobtransformation.ability_ready", now + 60);
        playFormSound(player, form);
        switch (form) {
            case "creeper" -> {
                level.explode(player, player.getX(), player.getY(), player.getZ(), 4.0F,
                    net.minecraft.world.level.Level.ExplosionInteraction.NONE);
                player.hurt(player.damageSources().generic(), 6.0F);
            }
            case "warden" -> sonicBoom(player, level);
            case "enderman" -> {
                boolean moved = false;
                for (int attempt = 0; attempt < 12 && !moved; attempt++) {
                    double dx = (player.getRandom().nextDouble() - 0.5) * 24.0;
                    double dz = (player.getRandom().nextDouble() - 0.5) * 24.0;
                    moved = player.randomTeleport(player.getX() + dx, player.getY(), player.getZ() + dz, true);
                }
                if (!moved) player.getPersistentData().putLong("mobtransformation.ability_ready", now);
            }
            case "wolf" -> {
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.SPEED, 200, 1));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.JUMP_BOOST, 200, 0));
            }
            case "zombie" -> {
                player.heal(6.0F);
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.RESISTANCE, 100, 0));
            }
            case "bat" -> {
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.SLOW_FALLING, 300, 0));
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.SPEED, 160, 0));
            }
            case "spider" -> {
                for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class,
                    player.getBoundingBox().inflate(5), e -> e != player && e.isAlive() && player.hasLineOfSight(e))) {
                    target.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                        net.minecraft.world.effect.MobEffects.SLOWNESS, 80, 2));
                }
            }
            case "cow" -> {
                player.getFoodData().eat(6, 0.6F);
                player.heal(2.0F);
            }
            case "skeleton" -> {
                Vec3 look = player.getLookAngle();
                Vec3 start = player.getEyePosition();
                Vec3 end = start.add(look.scale(18));
                for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class,
                    new AABB(start, end).inflate(1.2), e -> e != player && e.isAlive())) {
                    Vec3 to = target.getBoundingBox().getCenter().subtract(start);
                    double along = to.dot(look);
                    if (along > 0 && along < 18 && to.subtract(look.scale(along)).length() < 1.0) {
                        target.hurt(player.damageSources().playerAttack(player), 6.0F);
                        break;
                    }
                }
            }
            default -> { }
        }
    }

    private static void playFormSound(ServerPlayer player, String form) {
        net.minecraft.sounds.SoundEvent sound = switch (form) {
            case "zombie" -> net.minecraft.sounds.SoundEvents.ZOMBIE_AMBIENT;
            case "skeleton" -> net.minecraft.sounds.SoundEvents.SKELETON_SHOOT;
            case "spider" -> net.minecraft.sounds.SoundEvents.SPIDER_AMBIENT;
            case "wolf" -> net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(
                Identifier.fromNamespaceAndPath("minecraft", "entity.wolf.growl"));
            case "cow" -> net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(
                Identifier.fromNamespaceAndPath("minecraft", "entity.cow.ambient"));
            case "creeper" -> net.minecraft.sounds.SoundEvents.CREEPER_PRIMED;
            case "enderman" -> net.minecraft.sounds.SoundEvents.ENDERMAN_TELEPORT;
            case "bat" -> net.minecraft.sounds.SoundEvents.BAT_TAKEOFF;
            case "warden" -> net.minecraft.sounds.SoundEvents.WARDEN_SONIC_BOOM;
            default -> null;
        };
        if (sound != null) {
            float pitch = 0.9F + player.getRandom().nextFloat() * 0.2F;
            player.level().playSound(null, player.blockPosition(), sound,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, pitch);
        }
    }

    private static void sonicBoom(ServerPlayer player, ServerLevel level) {
        Vec3 start = player.getEyePosition();
        Vec3 direction = player.getLookAngle().normalize();
        Vec3 end = start.add(direction.scale(18.0));
        level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.WARDEN_SONIC_BOOM,
            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.SONIC_BOOM,
            end.x, end.y, end.z, 1, 0, 0, 0, 0);
        AABB search = new AABB(start, end).inflate(1.5);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, search,
            e -> e != player && e.isAlive())) {
            Vec3 offset = target.getBoundingBox().getCenter().subtract(start);
            double distance = offset.dot(direction);
            if (distance < 0 || distance > 18) continue;
            if (offset.subtract(direction.scale(distance)).length() > 1.35) continue;
            target.hurt(player.damageSources().sonicBoom(player), 10.0F);
        }
    }

    public static void send() {
        net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(new AbilityPayload(true));
    }
}