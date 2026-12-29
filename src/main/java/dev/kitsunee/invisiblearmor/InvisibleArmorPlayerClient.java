package dev.kitsunee.invisiblearmor;

import com.sunelib.api.SuneConfig;
import com.sunelib.client.ui.SuneConfigScreen;
import dev.kitsunee.invisiblearmor.api.InvisibleArmorPlayerApi;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entrypoint for Invisible Armor Player.
 *
 * <p>When enabled, this client skips the armor render layer for its own player model
 * (third-person view and inventory preview). No packets are sent and other players still see
 * the armor normally. The toggle lives in SuneLib's config menu and can also be flipped with
 * the toggle key.</p>
 */
public final class InvisibleArmorPlayerClient implements ClientModInitializer {
    public static final String MOD_ID = "invisiblearmorplayer";
    public static final String CONFIG_PAGE = "general";
    public static final String OPTION_ENABLED = "enabled";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static boolean localizedConfigLoaded;

    @Override
    public void onInitializeClient() {
        KeyBindings.register();
        ClientTickEvents.END_CLIENT_TICK.register(InvisibleArmorPlayerClient::onEndClientTick);
        LOGGER.info("Invisible Armor Player ready (enabled={})", isEnabled());
    }

    private static void onEndClientTick(Minecraft client) {
        if (!localizedConfigLoaded) {
            localizedConfigLoaded = true;
            InvisibleArmorConfig.refreshLocalized();
        }
        while (KeyBindings.toggle.consumeClick()) {
            if (ClientBridge.currentScreen(client) == null) {
                boolean enabled = InvisibleArmorPlayerApi.toggle();
                ChatFeedback.actionBar(client, Component.translatable(enabled
                                ? "message.invisiblearmorplayer.enabled"
                                : "message.invisiblearmorplayer.disabled")
                        .withStyle(enabled ? ChatFormatting.GREEN : ChatFormatting.RED));
            }
        }
        while (KeyBindings.openSettings.consumeClick()) {
            if (ClientBridge.currentScreen(client) == null) {
                SuneConfig config = InvisibleArmorConfig.config();
                ClientBridge.setScreen(client, new SuneConfigScreen(null, config));
            }
        }
    }

    public static boolean isEnabled() {
        return InvisibleArmorConfig.enabled();
    }

    public static void setEnabled(boolean enabled) {
        InvisibleArmorConfig.setEnabled(enabled);
    }

    /**
     * Called from the armor-layer mixin. Only the local player is affected.
     *
     * @param entityId network/entity id of the player model being rendered
     */
    public static boolean shouldHideArmor(int entityId) {
        if (!isEnabled()) {
            return false;
        }
        Minecraft client = Minecraft.getInstance();
        return client != null && client.player != null && client.player.getId() == entityId;
    }
}
