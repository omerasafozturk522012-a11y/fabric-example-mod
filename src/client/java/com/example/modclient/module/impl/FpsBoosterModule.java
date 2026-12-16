package com.example.modclient.module.impl;

import com.example.modclient.module.Module;

public class FpsBoosterModule extends Module {
    public FpsBoosterModule() {
        super("FpsBooster", "Render");
    }

    @Override
    protected void onEnable() {
        // İstemci tarafı hafif optimizasyon bayrakları burada açılır
    }

    @Override
    protected void onDisable() {
        // İstemci tarafı ayarlar varsayılan haline döndürülür
    }
}
