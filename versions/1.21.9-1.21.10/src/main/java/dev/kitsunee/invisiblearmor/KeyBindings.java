package dev.kitsunee.invisiblearmor;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;

/**
 * Registers the mod's key bindings in their own Controls category (1.21.9 - 1.21.10 layout).
 */
public final class KeyBindings {
    public static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath(InvisibleArmorPlayerClient.MOD_ID, "general"));

    public static KeyMapping toggle;
    public static KeyMapping openSettings;

    private KeyBindings() {
    }

    public static void register() {
        toggle = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.invisiblearmorplayer.toggle",
                KeyType.keyboard(),
                InputConstants.KEY_H,
                CATEGORY
        ));
        openSettings = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.invisiblearmorplayer.settings",
                KeyType.keyboard(),
                InputConstants.KEY_I,
                CATEGORY
        ));
    }
}
