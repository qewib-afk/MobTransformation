package net.qewib.mobtransformation.network;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.qewib.mobtransformation.MobTransformation;

import java.util.List;

public record AbilityPayload(String prank) implements CustomPacketPayload {
    public static final Type<AbilityPayload> TYPE = new Type<>(
        Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "prank"));
    public static final StreamCodec<RegistryFriendlyByteBuf, AbilityPayload> STREAM_CODEC =
        StreamCodec.composite(ByteBufCodecs.STRING_UTF8, AbilityPayload::prank, AbilityPayload::new);
    private static final List<String> PRANKS = List.of(
        "confetti", "boing", "float", "fake_boom", "zoom",
        "ghost", "disco", "slime", "villager", "oops"
    );

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, STREAM_CODEC, AbilityPayload::handle);
    }

    private static void handle(AbilityPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player) || !player.isAlive()) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        String selected = payload.prank();
        if ("random".equals(selected)) {
            selected = PRANKS.get(player.getRandom().nextInt(PRANKS.size()));
        }
        if (!PRANKS.contains(selected)) return;

        long now = level.getGameTime();
        long ready = player.getPersistentData().getLong("mobtransformation.prank_ready").orElse(0L);
        if (now < ready) {
            message(player, "§cПриколы на перезарядке!");
            return;
        }
        player.getPersistentData().putLong("mobtransformation.prank_ready", now + 40);
        playPrank(player, level, selected);
    }

    private static void playPrank(ServerPlayer player, ServerLevel level, String prank) {
        switch (prank) {
            case "confetti" -> {
                burst(level, player, ParticleTypes.FIREWORK, 48);
                burst(level, player, ParticleTypes.HAPPY_VILLAGER, 24);
                sound(player, "entity.player.levelup", 0.8F, 1.4F);
                message(player, "§eПРАЗДНИК! Даже крипер не ожидал.");
            }
            case "boing" -> {
                player.setDeltaMovement(player.getDeltaMovement().x, 1.05, player.getDeltaMovement().z);
                player.hurtMarked = true;
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 0));
                burst(level, player, ParticleTypes.CLOUD, 18);
                sound(player, "entity.slime.jump", 1.0F, 0.7F);
                message(player, "§aБОООИНГ!");
            }
            case "float" -> {
                player.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 70, 0));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 180, 0));
                burst(level, player, ParticleTypes.END_ROD, 28);
                sound(player, "entity.allay.ambient_with_item", 0.8F, 1.2F);
                message(player, "§bГравитация сегодня не работает.");
            }
            case "fake_boom" -> {
                level.sendParticles(ParticleTypes.EXPLOSION, player.getX(), player.getY() + 0.8,
                    player.getZ(), 1, 0, 0, 0, 0);
                burst(level, player, ParticleTypes.SMOKE, 32);
                sound(player, "entity.creeper.primed", 1.0F, 0.8F);
                message(player, "§cБУМ! Шутка. Блоки целы.");
            }
            case "zoom" -> {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 240, 2));
                player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 240, 1));
                burst(level, player, ParticleTypes.CRIT, 20);
                sound(player, "entity.firework_rocket.launch", 0.8F, 1.5F);
                message(player, "§6РЕЖИМ СОНИКА АКТИВИРОВАН.");
            }
            case "ghost" -> {
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 160, 0));
                burst(level, player, ParticleTypes.SOUL, 24);
                sound(player, "entity.enderman.teleport", 0.8F, 1.6F);
                message(player, "§7Бу! Где я? А, точно, невидимый.");
            }
            case "disco" -> {
                player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 180, 0));
                burst(level, player, ParticleTypes.NOTE, 36);
                burst(level, player, ParticleTypes.WAX_ON, 18);
                sound(player, "block.note_block.pling", 1.0F, 1.8F);
                message(player, "§dТАНЦУЙ, ПОКА НЕ УПАЛ!");
            }
            case "slime" -> {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 300, 3));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 300, 0));
                burst(level, player, ParticleTypes.ITEM_SLIME, 30);
                sound(player, "entity.slime.squish", 1.0F, 1.0F);
                message(player, "§2Ты официально желе.");
            }
            case "villager" -> {
                sound(player, "entity.villager.no", 1.0F, 0.8F + player.getRandom().nextFloat() * 0.5F);
                burst(level, player, ParticleTypes.ANGRY_VILLAGER, 12);
                message(player, "§fХРММММММ. Сделка отменена.");
            }
            case "oops" -> {
                double dx = (player.getRandom().nextDouble() - 0.5) * 10.0;
                double dz = (player.getRandom().nextDouble() - 0.5) * 10.0;
                boolean moved = player.randomTeleport(player.getX() + dx, player.getY(), player.getZ() + dz, true);
                if (moved) {
                    burst(level, player, ParticleTypes.PORTAL, 24);
                    sound(player, "entity.enderman.teleport", 1.0F, 1.0F);
                    message(player, "§5Ой. Кажется, координаты перепутались.");
                } else {
                    message(player, "§5Телепорт не нашёл безопасное место. В этот раз повезло.");
                }
            }
        }
    }

    private static void burst(ServerLevel level, ServerPlayer player,
                              net.minecraft.core.particles.ParticleOptions particle, int count) {
        level.sendParticles(particle, player.getX(), player.getY() + 0.9, player.getZ(),
            count, 0.55, 0.65, 0.55, 0.08);
    }

    private static void sound(ServerPlayer player, String id, float volume, float pitch) {
        var sound = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(
            Identifier.fromNamespaceAndPath("minecraft", id));
        if (sound != null) {
            player.level().playSound(null, player.blockPosition(), sound, SoundSource.PLAYERS, volume, pitch);
        }
    }

    private static void message(ServerPlayer player, String text) {
        player.connection.send(new net.minecraft.network.protocol.game.ClientboundSystemChatPacket(Component.literal(text), true));
    }

    public static void send(String prank) {
        net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(new AbilityPayload(prank));
    }
}
