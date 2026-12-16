package com.example.module.impl;

import com.example.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;

public class KillAuraModule extends Module {
    private double range = 3.2;
    private double fov = 90.0;
    private LivingEntity target;

    public KillAuraModule() {
        super("KillAura", "Combat");
    }

    public double getRange() {
        return range;
    }

    public void setRange(double range) {
        this.range = range;
    }

    public double getFov() {
        return fov;
    }

    public void setFov(double fov) {
        this.fov = fov;
    }

    public LivingEntity getTarget() {
        return target;
    }

    @Override
    protected void onDisable() {
        target = null;
    }

    @Override
    public void onTick() {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null) {
            target = null;
            return;
        }

        AABB searchBox = client.player.getBoundingBox().inflate(range);
        List<LivingEntity> candidates = client.level.getEntitiesOfClass(
                LivingEntity.class,
                searchBox,
                entity -> isValidTarget(client, entity)
        );

        target = candidates.stream()
                .min(Comparator.comparingDouble(entity -> client.player.distanceToSqr(entity)))
                .orElse(null);
    }

    private boolean isValidTarget(Minecraft client, LivingEntity entity) {
        if (entity == null || entity == client.player || !entity.isAlive() || entity.isRemoved()) {
            return false;
        }

        double maxDistSq = range * range;
        if (client.player.distanceToSqr(entity) > maxDistSq) {
            return false;
        }

        return isWithinFov(client, entity, fov);
    }

    private boolean isWithinFov(Minecraft client, Entity entity, double maxFovDegrees) {
        if (client.player == null) {
            return false;
        }

        Vec3 eyePos = client.player.getEyePosition(1.0F);
        Vec3 targetCenter = entity.getBoundingBox().getCenter();
        Vec3 toTarget = targetCenter.subtract(eyePos).normalize();
        Vec3 lookVec = client.player.getLookAngle().normalize();

        double dot = Math.max(-1.0, Math.min(1.0, lookVec.dot(toTarget)));
        double angleDegrees = Math.toDegrees(Math.acos(dot));
        return angleDegrees <= (maxFovDegrees * 0.5);
    }
}
