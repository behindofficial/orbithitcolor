package com.orbit.custom.hitcolor;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.opengl.GL11;

public final class HitColorMod implements ClientModInitializer {
    public static final HitColorConfig CONFIG = new HitColorConfig();
    private static boolean toggleWasDown;

    /**
     * Set by the living-renderer mixin while the targeted entity's body model is
     * being drawn, when "With Armor" is off, so the model mixin tints only the
     * body and leaves armor layers untouched.
     */
    public static boolean bodyTintActive;

    @Override
    public void onInitializeClient() {
        CONFIG.preload();
    }

    public static void tick() {
        if (KeybindUtil.screenOpen()) {
            toggleWasDown = false;
            return;
        }

        boolean down = KeybindUtil.isDown(CONFIG.toggleKey);
        if (down && !toggleWasDown) {
            CONFIG.enabled = !CONFIG.enabled;
            CONFIG.save();
        }
        toggleWasDown = down;
    }

    public static boolean isTarget(Entity entity) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!CONFIG.enabled || CONFIG.opacity <= 0.0F || minecraft.player == null || minecraft.level == null) {
            return false;
        }
        if (!(entity instanceof LivingEntity) || entity == minecraft.getCameraEntity()) {
            return false;
        }
        if (CONFIG.playersOnly && !(entity instanceof Player)) {
            return false;
        }
        return minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() == entity;
    }

    /** Applies the tint as shader color; returns whether blending was already on. */
    public static boolean applyTint() {
        boolean wasBlending = GL11.glIsEnabled(GL11.GL_BLEND);
        int color = CONFIG.color.getArgb();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        RenderSystem.setShaderColor(((color >> 16) & 255) / 255.0F, ((color >> 8) & 255) / 255.0F,
                (color & 255) / 255.0F, CONFIG.opacity);
        return wasBlending;
    }

    public static void resetTint(boolean wasBlending) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        if (!wasBlending) {
            RenderSystem.disableBlend();
        }
    }
}
