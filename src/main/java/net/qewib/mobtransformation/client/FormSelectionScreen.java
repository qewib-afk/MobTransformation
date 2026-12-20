package net.qewib.mobtransformation.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.qewib.mobtransformation.MobTransformation;
import net.qewib.mobtransformation.network.FormPayload;

public final class FormSelectionScreen extends Screen {
    public FormSelectionScreen() { super(Component.literal("Choose your mob form")); }

    @Override
    protected void init() {
        int w = 150, h = 20, gap = 6, cols = 2;
        int left = (width - (cols * w + gap)) / 2;
        int top = Math.max(42, (height - 5 * (h + gap)) / 2);
        for (int i = 0; i < MobTransformation.FORMS.length; i++) {
            String form = MobTransformation.FORMS[i];
            int x = left + (i % cols) * (w + gap);
            int y = top + (i / cols) * (h + gap);
            addRenderableWidget(Button.builder(Component.literal(capitalize(form)), b -> {
                FormPayload.send(form);
                onClose();
            }).bounds(x, y, w, h).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Human"), b -> {
            FormPayload.send("human");
            onClose();
        }).bounds((width - w) / 2, height - 30, w, h).build());
    }

    private static String capitalize(String s) {
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, 18, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
