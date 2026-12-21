package net.qewib.mobtransformation;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.qewib.mobtransformation.network.FormPayload;

@Mod(MobTransformation.MOD_ID)
public final class MobTransformation {
    public static final String MOD_ID = "mobtransformation";
    public static final String[] FORMS = {
        "zombie", "skeleton", "spider", "wolf", "cow",
        "creeper", "enderman", "bat", "warden"
    };

    public MobTransformation(IEventBus modBus) {
        modBus.addListener(FormPayload::register);
        modBus.addListener(net.qewib.mobtransformation.network.FormSyncPayload::register);
        modBus.addListener(net.qewib.mobtransformation.network.AbilityPayload::register);
        NeoForge.EVENT_BUS.addListener(FormPayload::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(FormPayload::onEntitySize);
        NeoForge.EVENT_BUS.addListener(FormPayload::onStartTracking);
        NeoForge.EVENT_BUS.addListener(net.qewib.mobtransformation.network.MobBehaviorEvents::onLivingChangeTarget);
    }
}
