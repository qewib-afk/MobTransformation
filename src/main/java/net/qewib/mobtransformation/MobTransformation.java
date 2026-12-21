package net.qewib.mobtransformation;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.qewib.mobtransformation.network.AbilityPayload;

@Mod(MobTransformation.MOD_ID)
public final class MobTransformation {
    public static final String MOD_ID = "mobtransformation";

    // Kept only so legacy transformation classes still compile; they are no longer registered.
    public static final String[] FORMS = {
        "zombie", "skeleton", "spider", "wolf", "cow",
        "creeper", "enderman", "bat", "warden"
    };

    public MobTransformation(IEventBus modBus) {
        modBus.addListener(AbilityPayload::register);
    }
}
