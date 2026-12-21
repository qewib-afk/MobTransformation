package net.qewib.mobtransformation.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.qewib.mobtransformation.network.AbilityPayload;

public final class FormSelectionScreen extends Screen {
    private static final String[][] PRANKS = {
        {"confetti", "§eКонфетти-бомба"},
        {"boing", "§aПружинка"},
        {"float", "§bПолет фантазии"},
        {"fake_boom", "§cФальшивый ТНТ"},
        {"zoom", "§6Турбо-режим"},
        {"ghost", "§7Призрак"},
        {"disco", "§dДиско"},
        {"slime", "§2Слизневый прыжок"},
        {"villager", "§fХммм..."},
        {"oops", "§5Ой, не туда!"}
    };

    public FormSelectionScreen() {
        super(Component.literal("§lМЕНЮ УГАРА"));
    }

    @Override
    protected void init() {
        int w = Math.min(190, (width - 30) / 2);
        int h = 24, gap = 6, cols = 2;
        int left = (width - (cols * w + gap)) / 2;
        int top = Math.max(34, (height - 5 * (h + gap)) / 2);
        for (int i = 0; i < PRANKS.length; i++) {
            String id = PRANKS[i][0];
            String label = PRANKS[i][1];
            int x = left + (i % cols) * (w + gap);
            int y = top + (i / cols) * (h + gap);
            addRenderableWidget(Button.builder(Component.literal(label), b -> {
                AbilityPayload.send(id);
                onClose();
            }).bounds(x, y, w, h).build());
        }
        addRenderableWidget(Button.builder(Component.literal("§dСЛУЧАЙНЫЙ ПРИКОЛ"), b -> {
            AbilityPayload.send("random");
            onClose();
        }).bounds((width - w) / 2, Math.min(height - 30, top + 5 * (h + gap)), w, h).build());
    }

    @Override
    public void render(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, 14, 0xFFFF55);
        graphics.drawCenteredString(font, Component.literal("Выбирай прикол. Мир не пострадает."), width / 2, 25, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
