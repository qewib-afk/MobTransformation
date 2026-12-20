package net.qewib.mobtransformation;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.qewib.mobtransformation.client.ClientKeys;
import net.qewib.mobtransformation.client.DisguiseClientEvents;
import net.qewib.mobtransformation.client.FormSelectionScreen;
import net.qewib.mobtransformation.network.AbilityPayload;

@Mod(value = MobTransformation.MOD_ID, dist = Dist.CLIENT)
public final class MobTransformationClient {
    public MobTransformationClient(IEventBus modBus) {
        modBus.addListener(ClientKeys::register);
        modBus.addListener(DisguiseClientEvents::registerPayloads);
        modBus.addListener(DisguiseClientEvents::registerModels);
        modBus.addListener(DisguiseClientEvents::addPlayerLayers);

        NeoForge.EVENT_BUS.addListener(this::clientTick);
        NeoForge.EVENT_BUS.addListener(DisguiseClientEvents::onSize);
        NeoForge.EVENT_BUS.addListener(DisguiseClientEvents::beforePlayer);
        NeoForge.EVENT_BUS.addListener(DisguiseClientEvents::afterPlayer);
        NeoForge.EVENT_BUS.addListener(DisguiseClientEvents::renderFirstPersonArm);
    }

    private void clientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        while (ClientKeys.OPEN_MENU.consumeClick()) {
            if (minecraft.player != null && minecraft.gui.screen() == null)
                minecraft.gui.setScreen(new FormSelectionScreen());
        }
        while (ClientKeys.RESET.consumeClick()) {
            if (minecraft.player != null)
                net.qewib.mobtransformation.network.FormPayload.send("human");
        }
        while (ClientKeys.ABILITY.consumeClick()) {
            if (minecraft.player != null) AbilityPayload.send();
        }
    }
}