package net.qewib.mobtransformation.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.qewib.mobtransformation.MobTransformation;

public final class ClientKeys {
    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MobTransformation.MOD_ID, "main"));
    public static final KeyMapping OPEN_MENU = new KeyMapping(
        "key.mobtransformation.menu", InputConstants.Type.KEYSYM, InputConstants.KEY_V, CATEGORY);
    public static final KeyMapping RANDOM_PRANK = new KeyMapping(
        "key.mobtransformation.random_prank", InputConstants.Type.KEYSYM, InputConstants.KEY_J, CATEGORY);

    private ClientKeys() {}

    public static void register(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
        event.register(RANDOM_PRANK);
    }
}
