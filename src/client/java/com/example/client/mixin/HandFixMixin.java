package com.example.client.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class HandFixMixin {
	@Inject(method = "renderItemInHand", at = @At("HEAD"))
	private void handfix$clearDepth(CallbackInfo ci) {
		RenderTarget target = Minecraft.getInstance().getMainRenderTarget();
		RenderSystem.getDevice()
			.createCommandEncoder()
			.clearDepthTexture(target.getDepthTexture(), 1.0);
	}
}
