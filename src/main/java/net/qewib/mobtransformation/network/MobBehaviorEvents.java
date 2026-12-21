package net.qewib.mobtransformation.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.spider.CaveSpider;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.Zoglin;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;

/** Makes a player disguise participate in the basic mob-versus-mob target rules. */
public final class MobBehaviorEvents {
    private MobBehaviorEvents() {}

    public static void onLivingChangeTarget(LivingChangeTargetEvent event) {
        if (!(event.getNewAboutToBeSetTarget() instanceof ServerPlayer player)) return;
        String form = player.getPersistentData().getString("mobtransformation.form").orElse("human");
        if (!form.equals("zombie")) return;

        // These vanilla families do not treat zombies as prey or enemies.
        if (event.getEntity() instanceof Zombie
            || event.getEntity() instanceof AbstractSkeleton
            || event.getEntity() instanceof Spider
            || event.getEntity() instanceof CaveSpider) {
            event.setNewAboutToBeSetTarget(null);
        }
    }

    public static void tickZombieRelations(ServerPlayer player) {
        if (player.tickCount % 10 != 0 || !player.isAlive()) return;
        for (Mob mob : player.level().getEntitiesOfClass(Mob.class,
            player.getBoundingBox().inflate(16.0),
            candidate -> candidate.isAlive() && candidate.getTarget() == player)) {
            if (mob instanceof Zombie || mob instanceof AbstractSkeleton
                || mob instanceof Spider || mob instanceof CaveSpider) {
                mob.setTarget(null);
            }
        }

        // Iron golems and zoglins naturally fight zombies; disguise the player as
        // a zombie for their target selection too (without touching other mobs).
        for (Mob mob : player.level().getEntitiesOfClass(Mob.class,
            player.getBoundingBox().inflate(16.0),
            candidate -> candidate.isAlive() && candidate.getTarget() == null
                && (candidate instanceof IronGolem || candidate instanceof Zoglin))) {
            mob.setTarget(player);
        }
    }
}
