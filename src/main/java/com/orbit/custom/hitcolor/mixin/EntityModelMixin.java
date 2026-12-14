package com.orbit.custom.hitcolor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.orbit.custom.hitcolor.HitColorMod;
import net.minecraft.client.model.EntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Body-only tint used when "With Armor" is off: the living renderer mixin sets
 * {@link HitColorMod#bodyTintActive} while the targeted entity renders, and this
 * mixin tints only the entity-model draw (not the armor layer draws after it).
 */
@Mixin(EntityModel.class)
public abstract class EntityModelMixin {
    @Unique
    private boolean orbitApplied;
    @Unique
    private boolean orbitWasBlending;

    @Inject(method = "renderToBuffer", at = @At("HEAD"))
    private void orbitApplyBodyTint(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                                    float red, float green, float blue, float alpha, CallbackInfo ci) {
        if (!HitColorMod.bodyTintActive) {
            return;
        }

        orbitApplied = true;
        orbitWasBlending = HitColorMod.applyTint();
    }

    @Inject(method = "renderToBuffer", at = @At("RETURN"))
    private void orbitResetBodyTint(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                                    float red, float green, float blue, float alpha, CallbackInfo ci) {
        if (!orbitApplied) {
            return;
        }

        orbitApplied = false;
        HitColorMod.resetTint(orbitWasBlending);
    }
}
