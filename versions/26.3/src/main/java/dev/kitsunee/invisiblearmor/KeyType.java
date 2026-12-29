package dev.kitsunee.invisiblearmor;

import com.mojang.blaze3d.platform.InputConstants;

/**
 * Minecraft 26.3+ switched to SDL keyboard scancodes; InputConstants.KEY_H/KEY_I carry the
 * matching scancode constants and KeyMapping expects the KEYBOARD type.
 */
public final class KeyType {
    private KeyType() {
    }

    public static InputConstants.Type keyboard() {
        return InputConstants.Type.KEYBOARD;
    }
}
