package net.qewib.mobtransformation.network;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.List;

/**
 * Unpredictable world chaos. Events are selected and executed only by the server,
 * once every 6,000 game ticks (five real-time minutes at 20 TPS).
 */
public final class ChaosEvents {
    private static final long EVENT_INTERVAL = 6_000L;
    private static final int EVENT_COUNT = 36;

    private ChaosEvents() {}

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (level.dimension() != Level.OVERWORLD || level.players().isEmpty()) return;

        long gameTime = level.getGameTime();
        if (gameTime == 0L || gameTime % EVENT_INTERVAL != 0L) return;

        int eventId = level.getRandom().nextInt(EVENT_COUNT);
        runEvent(level, eventId);
    }

    private static void runEvent(ServerLevel level, int id) {
        List<ServerPlayer> players = List.copyOf(level.players());
        broadcast(players, "§6§l⚠ МИР СХОДИТ С УМА! §eСлучайное событие началось...");
        for (ServerPlayer player : players) {
            switch (id) {
                case 0 -> disappearingGround(level, player);
                case 1 -> mobsVanish(level, player);
                case 2 -> effect(player, MobEffects.SLOW_FALLING, 360, 0);
                case 3 -> effect(player, MobEffects.LEVITATION, 100, 0);
                case 4 -> nuclearSurprise(level, player);
                case 5 -> chickenParty(level, player);
                case 6 -> zombieInvasion(level, player);
                case 7 -> randomTeleport(level, player);
                case 8 -> effect(player, MobEffects.INVISIBILITY, 360, 0);
                case 9 -> effect(player, MobEffects.GLOWING, 360, 0);
                case 10 -> effect(player, MobEffects.SPEED, 360, 2);
                case 11 -> effect(player, MobEffects.SLOWNESS, 260, 2);
                case 12 -> effect(player, MobEffects.NAUSEA, 260, 0);
                case 13 -> sandWorld(level, player);
                case 14 -> slimeWorld(level, player);
                case 15 -> magmaWorld(level, player);
                case 16 -> iceAge(level, player);
                case 17 -> nightFalls(level, player);
                case 18 -> sunrise(level, player);
                case 19 -> storm(level);
                case 20 -> thunderFlash(level, player);
                case 21 -> spiderSwarm(level, player);
                case 22 -> hungerGames(player);
                case 23 -> feast(player);
                case 24 -> blindness(level, player);
                case 25 -> superJump(level, player);
                case 26 -> tinyPanic(player);
                case 27 -> sheepRain(level, player);
                case 28 -> creeperVisitors(level, player);
                case 29 -> skeletonSquad(level, player);
                case 30 -> worldParty(level, player);
                case 31 -> randomPotion(player);
                case 32 -> speedAndDarkness(player);
                case 33 -> mobGlow(level, player);
                case 34 -> dirtSwap(level, player);
                case 35 -> luckyEscape(level, player);
                default -> throw new IllegalStateException("Unknown chaos event " + id);
            }
        }
    }

    private static void disappearingGround(ServerLevel level, ServerPlayer player) {
        int changed = 0;
        BlockPos center = player.blockPosition().below();
        for (int x = -6; x <= 6; x++) for (int z = -6; z <= 6; z++) {
            BlockPos pos = center.offset(x, 0, z);
            var block = level.getBlockState(pos).getBlock();
            if (block == Blocks.DIRT || block == Blocks.GRASS_BLOCK || block == Blocks.COARSE_DIRT
                || block == Blocks.ROOTED_DIRT || block == Blocks.SAND || block == Blocks.GRAVEL) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                changed++;
            }
        }
        effect(player, MobEffects.SLOW_FALLING, 240, 0);
        burst(level, player, ParticleTypes.POOF, 45);
        message(player, "§cЗЕМЛЯ ИСЧЕЗАЕТ! §fПод ногами больше нет привычной почвы. (" + changed + " блоков)");
    }

    private static void mobsVanish(ServerLevel level, ServerPlayer player) {
        int removed = 0;
        for (Mob mob : level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(40),
            candidate -> candidate.isAlive())) {
            mob.discard();
            removed++;
        }
        burst(level, player, ParticleTypes.SOUL, 35);
        message(player, "§7ПУФ! §fВсе мобы поблизости исчезли: " + removed);
    }

    private static void nuclearSurprise(ServerLevel level, ServerPlayer player) {
        double x = player.getX(), y = player.getY() + 1.0, z = player.getZ();
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, x, y, z, 1, 0, 0, 0, 0);
        level.sendParticles(ParticleTypes.EXPLOSION, x, y + 2, z, 12, 1, 1, 1, 0.1);
        level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 180, 7, 3, 7, 0.08);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, x, y, z, 120, 5, 2, 5, 0.06);
        effect(player, MobEffects.BLINDNESS, 100, 0);
        effect(player, MobEffects.SLOW_FALLING, 160, 0);
        effect(player, MobEffects.RESISTANCE, 240, 2);
        sound(level, player.blockPosition(), "entity.generic.explode", 4.0F, 0.55F);
        message(player, "§4§lЯДЕРНАЯ ТРЕВОГА! §cГрибовидное облако! Укрывайся!");
    }

    private static void chickenParty(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "chicken", 24, 9);
        burst(level, player, ParticleTypes.POOF, 30);
        message(player, "§eКУРИНАЯ ВЕЧЕРИНКА! §fКуда ни глянь — одни куры.");
    }

    private static void zombieInvasion(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "zombie", 10, 14);
        message(player, "§2ЗОМБИ-АПОКАЛИПСИС! §fОни пришли без приглашения.");
    }

    private static void randomTeleport(ServerLevel level, ServerPlayer player) {
        boolean moved = player.randomTeleport(player.getX() + (level.getRandom().nextDouble() - .5) * 36,
            player.getY(), player.getZ() + (level.getRandom().nextDouble() - .5) * 36, true);
        if (moved) {
            burst(level, player, ParticleTypes.PORTAL, 45);
            message(player, "§5ТЕЛЕПОРТ-РУЛЕТКА! §fТы уже не там, где был.");
        } else message(player, "§5Телепорт не нашёл безопасное место. Повезло!");
    }

    private static void sandWorld(ServerLevel level, ServerPlayer player) {
        replaceSurface(level, player, Blocks.SAND.defaultBlockState(), 7);
        burst(level, player, ParticleTypes.CLOUD, 60);
        message(player, "§6ПУСТЫНЯ! §fЗемля вокруг превратилась в песок.");
    }

    private static void slimeWorld(ServerLevel level, ServerPlayer player) {
        replaceSurface(level, player, Blocks.SLIME_BLOCK.defaultBlockState(), 5);
        effect(player, MobEffects.JUMP_BOOST, 360, 2);
        burst(level, player, ParticleTypes.ITEM_SLIME, 60);
        message(player, "§aСЛИЗНЕВЫЙ МИР! §fТеперь всё пружинит.");
    }

    private static void magmaWorld(ServerLevel level, ServerPlayer player) {
        replaceSurface(level, player, Blocks.MAGMA_BLOCK.defaultBlockState(), 4);
        effect(player, MobEffects.FIRE_RESISTANCE, 360, 0);
        burst(level, player, ParticleTypes.FLAME, 45);
        message(player, "§cПОЛ ПРЕВРАТИЛСЯ В МАГМУ! §fНе стой на месте.");
    }

    private static void iceAge(ServerLevel level, ServerPlayer player) {
        BlockPos center = player.blockPosition();
        int frozen = 0;
        for (int x = -8; x <= 8; x++) for (int z = -8; z <= 8; z++) {
            for (int y = -1; y <= 1; y++) {
                BlockPos pos = center.offset(x, y, z);
                if (level.getBlockState(pos).is(Blocks.WATER)) {
                    level.setBlockAndUpdate(pos, Blocks.ICE.defaultBlockState());
                    frozen++;
                }
            }
        }
        effect(player, MobEffects.SLOWNESS, 160, 0);
        burst(level, player, ParticleTypes.SNOWFLAKE, 50);
        message(player, "§bЛЕДНИКОВЫЙ ПЕРИОД! §fВода замерзает. Льда: " + frozen);
    }

    private static void nightFalls(ServerLevel level, ServerPlayer player) {
        effect(player, MobEffects.DARKNESS, 240, 0);
        effect(player, MobEffects.BLINDNESS, 60, 0);
        message(player, "§8ВНЕЗАПНАЯ ТЬМА! §fКто выключил солнце?");
    }

    private static void sunrise(ServerLevel level, ServerPlayer player) {
        effect(player, MobEffects.NIGHT_VISION, 360, 0);
        burst(level, player, ParticleTypes.END_ROD, 35);
        message(player, "§eЛОЖНЫЙ РАССВЕТ! §fВсё внезапно засветилось.");
    }

    private static void storm(ServerLevel level) {
        level.getServer().setWeatherParameters(0, 7_000, true, true);
        for (ServerPlayer player : level.players()) message(player, "§9СУПЕРШТОРМ! §fГром и молнии на горизонте.");
    }

    private static void thunderFlash(ServerLevel level, ServerPlayer player) {
        level.sendParticles(ParticleTypes.ELECTRIC_SPARK, player.getX(), player.getY() + 1,
            player.getZ(), 90, 5, 3, 5, 0.25);
        sound(level, player.blockPosition(), "entity.lightning_bolt.thunder", 2.0F, 1.2F);
        effect(player, MobEffects.GLOWING, 240, 0);
        message(player, "§bЭЛЕКТРИЧЕСКИЙ СБОЙ! §fВоздух искрит.");
    }

    private static void spiderSwarm(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "spider", 14, 12);
        message(player, "§4ПАУЧИЙ ДЕСАНТ! §fСмотри под ноги и над головой.");
    }

    private static void hungerGames(ServerPlayer player) {
        player.getFoodData().setFoodLevel(1);
        player.getFoodData().setSaturation(0);
        message(player, "§cГОЛОДНЫЕ ИГРЫ! §fЗапас еды внезапно закончился.");
    }

    private static void feast(ServerPlayer player) {
        player.getFoodData().setFoodLevel(20);
        player.getFoodData().setSaturation(20);
        effect(player, MobEffects.REGENERATION, 180, 1);
        message(player, "§aПИР! §fКто-то оставил тебе целый буфет.");
    }

    private static void blindness(ServerLevel level, ServerPlayer player) {
        effect(player, MobEffects.BLINDNESS, 160, 0);
        effect(player, MobEffects.NIGHT_VISION, 200, 0);
        burst(level, player, ParticleTypes.SMOKE, 50);
        message(player, "§8ТЬМА! §fНо не волнуйся, это временно... наверное.");
    }

    private static void superJump(ServerLevel level, ServerPlayer player) {
        effect(player, MobEffects.JUMP_BOOST, 360, 5);
        effect(player, MobEffects.SLOW_FALLING, 360, 0);
        player.setDeltaMovement(player.getDeltaMovement().x, 1.1, player.getDeltaMovement().z);
        player.hurtMarked = true;
        burst(level, player, ParticleTypes.CLOUD, 40);
        message(player, "§aЛУННЫЙ ПРЫЖОК! §fПроверяй потолок.");
    }

    private static void tinyPanic(ServerPlayer player) {
        effect(player, MobEffects.NAUSEA, 180, 0);
        effect(player, MobEffects.SLOWNESS, 180, 1);
        effect(player, MobEffects.GLOWING, 180, 0);
        message(player, "§dМИР ПОПЛЫЛ! §fКажется, ты немного не в себе.");
    }

    private static void sheepRain(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "sheep", 18, 10);
        burst(level, player, ParticleTypes.CLOUD, 40);
        message(player, "§fОВЕЧИЙ ДОЖДЬ! §fБееее!");
    }

    private static void creeperVisitors(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "creeper", 5, 16);
        message(player, "§2ТИХО... §fСлишком тихо. Кажется, рядом криперы.");
    }

    private static void skeletonSquad(ServerLevel level, ServerPlayer player) {
        spawn(level, player, "skeleton", 8, 14);
        message(player, "§7СКЕЛЕТНЫЙ ОТРЯД! §fОни явно пришли на тренировку.");
    }

    private static void worldParty(ServerLevel level, ServerPlayer player) {
        burst(level, player, ParticleTypes.NOTE, 100);
        burst(level, player, ParticleTypes.FIREWORK, 70);
        effect(player, MobEffects.GLOWING, 300, 0);
        sound(level, player.blockPosition(), "entity.player.levelup", 2.0F, 1.0F);
        message(player, "§d§lДИСКО В МАЙНКРАФТЕ! §fТанцуют все.");
    }

    private static void randomPotion(ServerPlayer player) {
        MobEffectInstance[] effects = {
            new MobEffectInstance(MobEffects.SPEED, 400, 1),
            new MobEffectInstance(MobEffects.JUMP_BOOST, 400, 2),
            new MobEffectInstance(MobEffects.HASTE, 400, 1),
            new MobEffectInstance(MobEffects.RESISTANCE, 300, 1),
            new MobEffectInstance(MobEffects.LEVITATION, 80, 0),
            new MobEffectInstance(MobEffects.SLOW_FALLING, 400, 0),
            new MobEffectInstance(MobEffects.GLOWING, 400, 0),
            new MobEffectInstance(MobEffects.INVISIBILITY, 300, 0)
        };
        player.addEffect(effects[player.getRandom().nextInt(effects.length)]);
        message(player, "§dЗЕЛЬЕ-РУЛЕТКА! §fУгадай, что выпало.");
    }

    private static void speedAndDarkness(ServerPlayer player) {
        effect(player, MobEffects.SPEED, 300, 3);
        effect(player, MobEffects.DARKNESS, 180, 0);
        message(player, "§5СЛЕПОЙ СПРИНТ! §fБеги на ощупь.");
    }

    private static void mobGlow(ServerLevel level, ServerPlayer player) {
        int count = 0;
        for (Mob mob : level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(48))) {
            mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 500, 0));
            count++;
        }
        message(player, "§eПОДСВЕТКА МОБОВ! §fТеперь никого не потеряешь. Мобов: " + count);
    }

    private static void dirtSwap(ServerLevel level, ServerPlayer player) {
        replaceSurface(level, player, Blocks.COARSE_DIRT.defaultBlockState(), 7);
        effect(player, MobEffects.SLOW_FALLING, 180, 0);
        message(player, "§6ЗЕМЛЯ ПЕРЕМЕШАЛАСЬ! §fПочва вокруг стала странной.");
    }

    private static void luckyEscape(ServerLevel level, ServerPlayer player) {
        effect(player, MobEffects.RESISTANCE, 260, 3);
        effect(player, MobEffects.REGENERATION, 260, 1);
        burst(level, player, ParticleTypes.HAPPY_VILLAGER, 50);
        message(player, "§aНЕВЕРОЯТНОЕ ВЕЗЕНИЕ! §fСегодня удача на твоей стороне.");
    }

    private static void replaceSurface(ServerLevel level, ServerPlayer player,
                                       net.minecraft.world.level.block.state.BlockState replacement, int radius) {
        BlockPos center = player.blockPosition().below();
        for (int x = -radius; x <= radius; x++) for (int z = -radius; z <= radius; z++) {
            BlockPos pos = center.offset(x, 0, z);
            var state = level.getBlockState(pos);
            if (!state.isAir() && state.getFluidState().isEmpty()
                && state.getDestroySpeed(level, pos) >= 0) {
                level.setBlockAndUpdate(pos, replacement);
            }
        }
    }

    private static void spawn(ServerLevel level, ServerPlayer player, String entityId,
                              int count, int radius) {
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(
            Identifier.fromNamespaceAndPath("minecraft", entityId));
        if (type == null) return;
        for (int i = 0; i < count; i++) {
            double x = player.getX() + (level.getRandom().nextDouble() - .5) * radius * 2;
            double z = player.getZ() + (level.getRandom().nextDouble() - .5) * radius * 2;
            BlockPos pos = BlockPos.containing(x, player.getY(), z);
            int y = level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                pos.getX(), pos.getZ());
            Entity entity = type.create(level, EntitySpawnReason.EVENT);
            if (entity instanceof Mob mob) {
                mob.snapTo(x, y, z, level.getRandom().nextFloat() * 360.0F, 0.0F);
                level.addFreshEntity(mob);
            }
        }
    }

    private static void effect(ServerPlayer player, net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect,
                               int duration, int amplifier) {
        player.addEffect(new MobEffectInstance(effect, duration, amplifier));
    }

    private static void burst(ServerLevel level, ServerPlayer player,
                              net.minecraft.core.particles.ParticleOptions particle, int count) {
        level.sendParticles(particle, player.getX(), player.getY() + 1, player.getZ(),
            count, 1.4, 1.1, 1.4, 0.12);
    }

    private static void sound(ServerLevel level, BlockPos pos, String id, float volume, float pitch) {
        var sound = net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(
            Identifier.fromNamespaceAndPath("minecraft", id));
        if (sound != null) level.playSound(null, pos, sound, SoundSource.AMBIENT, volume, pitch);
    }

    private static void message(ServerPlayer player, String text) {
        player.connection.send(new net.minecraft.network.protocol.game.ClientboundSystemChatPacket(
            Component.literal(text), true));
    }

    private static void broadcast(List<ServerPlayer> players, String text) {
        for (ServerPlayer player : players) message(player, text);
    }
}
