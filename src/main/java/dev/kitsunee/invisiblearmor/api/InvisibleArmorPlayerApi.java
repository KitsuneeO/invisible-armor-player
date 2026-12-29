package dev.kitsunee.invisiblearmor.api;

import dev.kitsunee.invisiblearmor.InvisibleArmorPlayerClient;

/**
 * Stable entry points for other client-side mods that want to drive Invisible Armor Player
 * (for example a menu or keybind mod).
 *
 * <p>All methods are client-only and should be called on the client thread. The state is
 * persisted to the SuneLib config file, just like using the built-in keybind or SuneLib menu.
 */
public final class InvisibleArmorPlayerApi {
    private InvisibleArmorPlayerApi() {
    }

    /**
     * @return {@code true} when the local player's armor is currently hidden on this client.
     */
    public static boolean isEnabled() {
        return InvisibleArmorPlayerClient.isEnabled();
    }

    /**
     * Turns armor hiding on or off and saves the choice immediately.
     * Passing the current value is a no-op.
     */
    public static void setEnabled(boolean enabled) {
        InvisibleArmorPlayerClient.setEnabled(enabled);
    }

    /**
     * Flips armor hiding on or off.
     *
     * @return the new enabled state
     */
    public static boolean toggle() {
        boolean enabled = !isEnabled();
        setEnabled(enabled);
        return enabled;
    }
}
