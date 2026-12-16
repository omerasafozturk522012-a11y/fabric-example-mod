package com.example;

import com.example.gui.ClickGuiScreen;
import com.example.module.ModuleManager;
import com.example.module.impl.FpsBoosterModule;
import com.example.module.impl.KillAuraModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;

public class ModClientEntrypoint implements ClientModInitializer {
    private static ModuleManager moduleManager;
    private boolean rShiftWasDown = false;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();
        moduleManager.register(new KillAuraModule());
        moduleManager.register(new FpsBoosterModule());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && moduleManager != null) {
                moduleManager.onTick();
            }

            if (client.getWindow() != null) {
                long windowHandle = client.getWindow().getWindow();
                boolean rShiftDown = GLFW.glfwGetKey(windowHandle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

                if (rShiftDown && !rShiftWasDown && client.screen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
                rShiftWasDown = rShiftDown;
            }
        });
    }

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }
}
