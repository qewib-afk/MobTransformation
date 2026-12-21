package net.qewib.mobtransformation;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.qewib.mobtransformation.network.AbilityPayload;

@Mod(MobTransformation.MOD_ID)
public final class MobTransformation {
    public static final String MOD_ID = "mobtransformation";

    public MobTransformation(IEventBus modBus) {
        modBus.addListener(AbilityPayload::register);
    }
}
