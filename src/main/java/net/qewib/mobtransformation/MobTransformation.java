package net.qewib.mobtransformation;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.qewib.mobtransformation.network.ChaosEvents;

@Mod(MobTransformation.MOD_ID)
public final class MobTransformation {
    public static final String MOD_ID = "mobtransformation";

    // Retained for legacy payload classes that remain in the source set.
    public static final String[] FORMS = {
        "zombie", "skeleton", "spider", "wolf", "cow",
        "creeper", "enderman", "bat", "warden"
    };

    public MobTransformation(IEventBus modBus) {
        NeoForge.EVENT_BUS.addListener(ChaosEvents::onLevelTick);
    }
}
