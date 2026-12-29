package dev.kitsunee.invisiblearmor;

import com.mojang.blaze3d.platform.InputConstants;

/**
 * Keyboard input type used for KeyMapping defaults. GLFW key codes are used up to 26.2;
 * the 26.3 layer overrides this with the SDL keyboard type.
 */
public final class KeyType {
    private KeyType() {
    }

    public static InputConstants.Type keyboard() {
        return InputConstants.Type.KEYSYM;
    }
}
