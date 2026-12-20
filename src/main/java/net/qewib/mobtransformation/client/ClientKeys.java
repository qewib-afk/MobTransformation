package net.qewib.mobtransformation.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.qewib.mobtransformation.MobTransformation;
import net.qewib.mobtransformation.network.FormPayload;

public final class ClientKeys {
    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "main"));
    private static final KeyMapping OPEN_MENU = new KeyMapping(
        "key.mobtransformation.menu", InputConstants.Type.KEYSYM, InputConstants.KEY_V, CATEGORY);
    private static final KeyMapping RESET = new KeyMapping(
        "key.mobtransformation.reset", InputConstants.Type.KEYSYM, InputConstants.KEY_R, CATEGORY);
    private static final KeyMapping ABILITY = new KeyMapping(
        "key.mobtransformation.ability", InputConstants.Type.KEYSYM, InputConstants.KEY_G, CATEGORY);

    private ClientKeys() {}

    @EventBusSubscriber(modid = MobTransformation.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static class ModEvents {
        @SubscribeEvent
        public static void registerKeys(RegisterKeyMappingsEvent event) {
            event.register(OPEN_MENU);
            event.register(RESET);
            event.register(ABILITY);
        }
    }

    @EventBusSubscriber(modid = MobTransformation.MOD_ID, value = Dist.CLIENT)
    public static class GameEvents {
        @SubscribeEvent
        public static void clientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            while (OPEN_MENU.consumeClick()) {
                if (mc.player != null && mc.screen == null) mc.setScreen(new FormSelectionScreen());
            }
            while (RESET.consumeClick()) {
                if (mc.player != null) FormPayload.send("human");
            }
            while (ABILITY.consumeClick()) {
                if (mc.player != null) net.qewib.mobtransformation.network.AbilityPayload.send();
            }
        }
    }
}
