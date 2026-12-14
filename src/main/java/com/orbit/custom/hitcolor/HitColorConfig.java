package com.orbit.custom.hitcolor;

import org.polyfrost.compose.render.PolyColor;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Color;
import org.polyfrost.oneconfig.api.config.v1.annotations.Keybind;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.ui.v1.keybind.KeybindHelper;
import org.polyfrost.oneconfig.api.ui.v1.keybind.OneConfigKeybind;

public final class HitColorConfig extends Config {
    @Switch(title = "Enabled", description = "Tint the living entity under your crosshair.")
    public boolean enabled = false;

    @Color(title = "Color", description = "The tint applied to the targeted entity.", alpha = false)
    public PolyColor color = new PolyColor(0xFF35A7FF, false, 1.0F);

    @Slider(title = "Opacity", description = "How strongly the tint is applied.", min = 0.0F, max = 1.0F, step = 0.01F)
    public float opacity = 0.55F;

    @Switch(title = "Players Only", description = "Only tint players instead of every living entity.")
    public boolean playersOnly = false;

    @Switch(title = "With Armor", description = "Also tint the armor worn by the targeted entity (players, zombies, and any other living entity).")
    public boolean withArmor = false;

    @Keybind(title = "Toggle Key", description = "Toggles the HitColor tint.", mirrorToVanilla = false)
    public OneConfigKeybind toggleKey = KeybindHelper.builder().build();

    public HitColorConfig() {
        super("orbit-hitcolor.json", "HitColor", Category.COMBAT);
    }
}
