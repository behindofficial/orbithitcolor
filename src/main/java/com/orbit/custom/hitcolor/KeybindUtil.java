package com.orbit.custom.hitcolor;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.polyfrost.oneconfig.api.ui.v1.keybind.OneConfigKeybind;

public final class KeybindUtil {
    private KeybindUtil() {
    }

    public static boolean isDown(OneConfigKeybind keybind) {
        if (keybind == null || !keybind.isBound()) {
            return false;
        }

        // Window.getWindow() is the GLFW handle accessor on 1.20.4 (handle() on newer versions)
        long window = Minecraft.getInstance().getWindow().getWindow();
        if (window == 0) {
            return false;
        }

        Set<Integer> keys = new HashSet<>();
        for (int key = 0; key <= GLFW.GLFW_KEY_LAST; key++) {
            if (GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS) {
                keys.add(key);
            }
        }

        Set<Integer> mouse = new HashSet<>();
        for (int button = 0; button < 8; button++) {
            if (GLFW.glfwGetMouseButton(window, button) == GLFW.GLFW_PRESS) {
                mouse.add(button);
            }
        }

        byte mods = 0;
        if (isDown(window, GLFW.GLFW_KEY_LEFT_SHIFT) || isDown(window, GLFW.GLFW_KEY_RIGHT_SHIFT)) {
            mods |= 1;
        }
        if (isDown(window, GLFW.GLFW_KEY_LEFT_CONTROL) || isDown(window, GLFW.GLFW_KEY_RIGHT_CONTROL)) {
            mods |= 2;
        }
        if (isDown(window, GLFW.GLFW_KEY_LEFT_ALT) || isDown(window, GLFW.GLFW_KEY_RIGHT_ALT)) {
            mods |= 4;
        }
        if (isDown(window, GLFW.GLFW_KEY_LEFT_SUPER) || isDown(window, GLFW.GLFW_KEY_RIGHT_SUPER)) {
            mods |= 8;
        }

        return keybind.test(keys, mouse, mods);
    }

    private static boolean isDown(long window, int key) {
        return GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
    }

    public static boolean screenOpen() {
        return Minecraft.getInstance().screen != null;
    }
}
