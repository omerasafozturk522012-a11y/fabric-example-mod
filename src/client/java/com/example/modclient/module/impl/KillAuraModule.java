package com.example.modclient.module.impl;

import com.example.modclient.module.Module;

public class KillAuraModule extends Module {
    private double range = 3.2;
    private double fov = 90.0;

    public KillAuraModule() {
        super("KillAura", "Combat");
    }

    public double getRange() {
        return range;
    }

    public double getFov() {
        return fov;
    }

    @Override
    public void onTick() {
        // 1.21.11 istemci sınıf isimleriyle hedef tarama, FOV açı kontrolü ve cooldown kontrolü eklenecek
    }
}
