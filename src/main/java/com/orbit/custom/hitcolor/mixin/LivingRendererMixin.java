package com.orbit.custom.hitcolor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.orbit.custom.hitcolor.HitColorMod;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingRendererMixin {
    @Unique
    private boolean orbitApplied;
    @Unique
    private boolean orbitWasBlending;

    @Inject(method = "render", at = @At("HEAD"))
    private void orbitBeginTint(LivingEntity entity, float entityYaw, float partialTicks, PoseStack poseStack,
                                MultiBufferSource bufferSource, int packedLight, CallbackInfo ci) {
        if (!HitColorMod.isTarget(entity)) {
            return;
        }

        if (HitColorMod.CONFIG.withArmor) {
            // Tint the whole render (body + armor layers + held items).
            orbitApplied = true;
            orbitWasBlending = HitColorMod.applyTint();
        } else {
            // Body only: the model mixin tints just the model draw below.
            HitColorMod.bodyTintActive = true;
        }
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void orbitEndTint(LivingEntity entity, float entityYaw, float partialTicks, PoseStack poseStack,
                              MultiBufferSource bufferSource, int packedLight, CallbackInfo ci) {
        if (HitColorMod.CONFIG.withArmor) {
            if (!orbitApplied) {
                return;
            }
            orbitApplied = false;
            HitColorMod.resetTint(orbitWasBlending);
        } else {
            HitColorMod.bodyTintActive = false;
        }
    }
}
