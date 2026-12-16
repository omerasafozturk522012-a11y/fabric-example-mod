package com.example.modclient;

import com.example.modclient.gui.ClickGuiScreen;
import com.example.modclient.module.ModuleManager;
import com.example.modclient.module.impl.FpsBoosterModule;
import com.example.modclient.module.impl.KillAuraModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class ModClientEntrypoint implements ClientModInitializer {
    private static ModuleManager moduleManager;
    private boolean rightShiftWasDown = false;

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();
        moduleManager.register(new KillAuraModule());
        moduleManager.register(new FpsBoosterModule());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client == null || client.player == null) {
                return;
            }

            long windowHandle = client.getWindow().getWindow();
            boolean rightShiftDown = GLFW.glfwGetKey(windowHandle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

            if (rightShiftDown && !rightShiftWasDown && client.screen == null) {
                client.setScreen(new ClickGuiScreen());
            }
            rightShiftWasDown = rightShiftDown;

            moduleManager.onTick(client);
        });
    }
}
