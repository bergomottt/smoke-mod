package com.example.smoke;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SmokeScreen extends Screen {
    public SmokeScreen() {
        super(Component.literal("Smoke Menu"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;
        this.addRenderableWidget(Button.builder(Component.literal("Затянуться"), b -> {
            SmokeState.startPuff();
            this.onClose();
        }).bounds(cx - 60, cy - 24, 120, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Закрыть"),
                b -> this.onClose()).bounds(cx - 60, cy + 4, 120, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, "Затяжек: " + SmokeState.totalPuffs,
                this.width / 2, this.height / 2 - 44, 0xFFFFFFFF);
    }
}
