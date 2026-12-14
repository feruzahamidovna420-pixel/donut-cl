package com.donutclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public class DonutClient implements ClientModInitializer {
    public static boolean targetInfo = true;
    public static boolean coordinates = true;
    public static boolean fps = true;

    public static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.donut.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F12,
                "category.donut"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen instanceof DonutScreen) {
                    client.setScreen(null);
                } else if (client.currentScreen == null) {
                    client.setScreen(new DonutScreen());
                }
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            if (clientMissing()) return;
            var client = net.minecraft.client.MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int y = 8;
            if (fps) {
                drawContext.drawText(client.textRenderer,
                        "DONUT | FPS: " + client.getCurrentFps(), 8, y, 0xFFB78CFF, true);
                y += 12;
            }
            if (coordinates) {
                var p = client.player.getBlockPos();
                drawContext.drawText(client.textRenderer,
                        "XYZ: " + p.getX() + " / " + p.getY() + " / " + p.getZ(),
                        8, y, 0xFFFFFFFF, true);
                y += 12;
            }
            if (targetInfo && client.crosshairTarget != null
                    && client.crosshairTarget.getType() == HitResult.Type.BLOCK) {
                var hit = (BlockHitResult) client.crosshairTarget;
                var state = client.world.getBlockState(hit.getBlockPos());
                String blockName = state.getBlock().getName().getString();
                double distance = client.player.getEyePos().distanceTo(hit.getPos());
                drawContext.drawText(client.textRenderer,
                        "Target: " + blockName + " (" + String.format("%.1f", distance) + "m)",
                        8, y, 0xFF72E6A1, true);
            }
        });
    }

    private boolean clientMissing() {
        return net.minecraft.client.MinecraftClient.getInstance() == null;
    }
}
