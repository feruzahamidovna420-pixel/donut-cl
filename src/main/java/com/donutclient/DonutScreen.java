package com.donutclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class DonutScreen extends Screen {
    private int left;
    private int top;

    public DonutScreen() {
        super(Text.literal("DONUT CLIENT"));
    }

    @Override
    protected void init() {
        left = (width - 280) / 2;
        top = (height - 230) / 2;
        int x = left + 25;
        int y = top + 62;
        int w = 230;

        addDrawableChild(toggle("Target Block Info", DonutClient.targetInfo, y,
                value -> DonutClient.targetInfo = value));
        addDrawableChild(toggle("Coordinates HUD", DonutClient.coordinates, y + 31,
                value -> DonutClient.coordinates = value));
        addDrawableChild(toggle("FPS HUD", DonutClient.fps, y + 62,
                value -> DonutClient.fps = value));

        addDrawableChild(ButtonWidget.builder(Text.literal("Close (F12)"), b -> close())
                .dimensions(x, y + 112, w, 20).build());
    }

    private ButtonWidget toggle(String label, boolean initial, int y,
                                java.util.function.Consumer<Boolean> setter) {
        return ButtonWidget.builder(toggleText(label, initial), b -> {
            boolean next = !b.getMessage().getString().endsWith("ON");
            setter.accept(next);
            b.setMessage(toggleText(label, next));
        }).dimensions(left + 25, y, 230, 22).build();
    }

    private Text toggleText(String label, boolean enabled) {
        return Text.literal(label + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        context.fill(0, 0, width, height, 0x99000000);
        context.fill(left, top, left + 280, top + 230, 0xFF171321);
        context.fill(left, top, left + 280, top + 4, 0xFF9B59FF);
        context.drawCenteredTextWithShadow(textRenderer, "DONUT CLIENT",
                width / 2, top + 20, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, "ADVANCED 1.1 | FABRIC 1.20.1",
                width / 2, top + 40, 0xFFBCA7D8);
        super.render(context, mouseX, mouseY, delta);
    }

    // Keybindings are not polled while a screen is open, so handle the
    // menu key here to make "Close (F12)" actually work.
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (DonutClient.menuKey != null && DonutClient.menuKey.matchesKey(keyCode, scanCode)) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
