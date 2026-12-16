package com.example.modclient.module.impl;

import com.example.modclient.module.Module;
import net.minecraft.client.Minecraft;

public class FpsBoosterModule extends Module {
    private Boolean previousSmoothLighting;

    public FpsBoosterModule() {
        super("FpsBooster");
    }

    @Override
    public void onEnable() {
        Minecraft client = Minecraft.getInstance();
        if (client.options != null) {
            previousSmoothLighting = client.options.ambientOcclusion().get();
            client.options.ambientOcclusion().set(false);
        }
    }

    @Override
    public void onDisable() {
        Minecraft client = Minecraft.getInstance();
        if (client.options != null && previousSmoothLighting != null) {
            client.options.ambientOcclusion().set(previousSmoothLighting);
        }
    }
}
