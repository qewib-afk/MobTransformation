package net.qewib.mobtransformation;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Client entry point: key bindings and the transformation selection screen.
 */
@Mod(value = MobTransformation.MOD_ID, dist = Dist.CLIENT)
public final class MobTransformationClient {
    private static final KeyMapping OPEN_MENU = new KeyMapping(
            "key.mobtransformation.menu", GLFW.GLFW_KEY_V, KeyMapping.Category.MISC);
    private static final KeyMapping RESET_FORM = new KeyMapping(
            "key.mobtransformation.reset", GLFW.GLFW_KEY_R, KeyMapping.Category.MISC);

    private MobTransformationClient() {
    }

    @EventBusSubscriber(modid = MobTransformation.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class ModBusEvents {
        private ModBusEvents() {}

        @SubscribeEvent
        public static void registerKeys(RegisterKeyMappingsEvent event) {
            event.register(OPEN_MENU);
            event.register(RESET_FORM);
        }
    }

    @EventBusSubscriber(modid = MobTransformation.MOD_ID, value = Dist.CLIENT)
    public static final class ClientEvents {
        private ClientEvents() {}

        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft minecraft = Minecraft.getInstance();
            while (OPEN_MENU.consumeClick()) {
                if (minecraft.player != null && minecraft.screen == null) {
                    minecraft.setScreen(new FormSelectionScreen());
                }
            }
            while (RESET_FORM.consumeClick()) {
                if (minecraft.player != null) {
                    MobFormState.setForm("human");
                    minecraft.player.displayClientMessage(Component.literal("You returned to human form."), true);
                }
            }
        }
    }

    public static final class MobFormState {
        private static String currentForm = "human";

        private MobFormState() {}

        public static String getForm() {
            return currentForm;
        }

        public static void setForm(String form) {
            currentForm = form;
        }
    }

    private static final class FormSelectionScreen extends Screen {
        private static final String[][] FORMS = {
                {"zombie", "Zombie"}, {"skeleton", "Skeleton"},
                {"spider", "Spider"}, {"wolf", "Wolf"},
                {"cow", "Cow"}, {"creeper", "Creeper"},
                {"enderman", "Enderman"}, {"bat", "Bat"},
                {"warden", "Warden"}
        };

        protected FormSelectionScreen() {
            super(Component.literal("Mob Transformations"));
        }

        @Override
        protected void init() {
            int buttonWidth = 150;
            int buttonHeight = 24;
            int gap = 8;
            int columns = 3;
            int totalWidth = columns * buttonWidth + (columns - 1) * gap;
            int startX = (this.width - totalWidth) / 2;
            int startY = Math.max(50, (this.height - 3 * (buttonHeight + gap)) / 2);

            for (int i = 0; i < FORMS.length; i++) {
                final String id = FORMS[i][0];
                final String label = FORMS[i][1];
                int x = startX + (i % columns) * (buttonWidth + gap);
                int y = startY + (i / columns) * (buttonHeight + gap);
                addRenderableWidget(Button.builder(Component.literal(label), button -> {
                    MobFormState.setForm(id);
                    if (minecraft.player != null) {
                        minecraft.player.displayClientMessage(
                                Component.literal("Selected form: " + label), true);
                    }
                    onClose();
                }).bounds(x, y, buttonWidth, buttonHeight).build());
            }

            addRenderableWidget(Button.builder(Component.literal("Human / Reset"), button -> {
                MobFormState.setForm("human");
                if (minecraft.player != null) {
                    minecraft.player.displayClientMessage(Component.literal("You returned to human form."), true);
                }
                onClose();
            }).bounds((this.width - 180) / 2, startY + 3 * (buttonHeight + gap) + 8, 180, 24).build());
        }

        @Override
        public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            renderBackground(graphics, mouseX, mouseY, partialTick);
            graphics.drawCenteredString(this.font, this.title, this.width / 2, 24, 0xFFFFFF);
            graphics.drawCenteredString(this.font,
                    Component.literal("Current selection: " + MobFormState.getForm()),
                    this.width / 2, 38, 0xB0B0B0);
            super.render(graphics, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
