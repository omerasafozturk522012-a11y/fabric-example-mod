package com.example.modclient;

import com.example.modclient.module.ModuleManager;
import com.example.modclient.module.impl.FpsBoosterModule;
import com.example.modclient.module.impl.KillAuraModule;
import net.fabricmc.api.ClientModInitializer;

public class ModClientEntrypoint implements ClientModInitializer {
    private static ModuleManager moduleManager;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();
        moduleManager.register(new KillAuraModule());
        moduleManager.register(new FpsBoosterModule());
    }

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }
}
