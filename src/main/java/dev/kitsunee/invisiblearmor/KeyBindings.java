package dev.kitsunee.invisiblearmor;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

/**
 * Registers the mod's key bindings in their own Controls category (Minecraft 26.1+ layout).
 */
public final class KeyBindings {
    public static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(InvisibleArmorPlayerClient.MOD_ID, "general"));

    public static KeyMapping toggle;
    public static KeyMapping openSettings;

    private KeyBindings() {
    }

    public static void register() {
        toggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.invisiblearmorplayer.toggle",
                KeyType.keyboard(),
                InputConstants.KEY_H,
                CATEGORY
        ));
        openSettings = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.invisiblearmorplayer.settings",
                KeyType.keyboard(),
                InputConstants.KEY_I,
                CATEGORY
        ));
    }
}
