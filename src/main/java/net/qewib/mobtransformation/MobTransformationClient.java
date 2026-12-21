package net.qewib.mobtransformation;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.qewib.mobtransformation.client.ClientKeys;
import net.qewib.mobtransformation.client.FormSelectionScreen;
import net.qewib.mobtransformation.network.AbilityPayload;

@Mod(value = MobTransformation.MOD_ID, dist = Dist.CLIENT)
public final class MobTransformationClient {
    public MobTransformationClient(IEventBus modBus) {
        modBus.addListener(ClientKeys::register);
        NeoForge.EVENT_BUS.addListener(this::clientTick);
    }

    private void clientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.gui.screen() != null) return;
        while (ClientKeys.OPEN_MENU.consumeClick()) {
            minecraft.gui.setScreen(new FormSelectionScreen());
        }
        while (ClientKeys.RANDOM_PRANK.consumeClick()) {
            AbilityPayload.send("random");
        }
    }
}
