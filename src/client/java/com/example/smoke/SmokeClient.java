package com.example.smoke;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;

public class SmokeClient implements ClientModInitializer {
    private boolean homeWasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            SmokeState.tick(client);

            boolean down = GLFW.glfwGetKey(client.getWindow().handle(),
                    GLFW.GLFW_KEY_HOME) == GLFW.GLFW_PRESS;
            if (down && !homeWasDown && client.screen == null) {
                client.setScreen(new SmokeScreen());
            }
            homeWasDown = down;
        });
    }
}
