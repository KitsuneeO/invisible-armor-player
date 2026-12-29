package dev.kitsunee.invisiblearmor;

import com.sunelib.api.SuneConfig;
import com.sunelib.api.SuneOption;
import com.sunelib.api.SunelibEntrypoint;
import net.minecraft.network.chat.Component;

/**
 * SuneLib-backed configuration for Invisible Armor Player.
 *
 * <p>Registered through the {@code sunelib} entrypoint and stored in
 * {@code config/sunelib/invisiblearmorplayer.json}. SuneLib's menu labels are plain strings, so
 * the config is rebuilt once after the client resources have loaded to show the labels in the
 * selected game language (English / Polish).</p>
 */
public final class InvisibleArmorConfig implements SunelibEntrypoint {
    private static final int ACCENT_COLOR = 0x9B7BFF;
    private static final String FALLBACK_NAME = "Invisible Armor Player";

    private static volatile SuneConfig config;

    @Override
    public void registerConfigs() {
        synchronized (InvisibleArmorConfig.class) {
            if (config == null) {
                rebuild(false);
            }
        }
    }

    public static SuneConfig config() {
        SuneConfig current = config;
        if (current != null) {
            return current;
        }
        synchronized (InvisibleArmorConfig.class) {
            if (config != null) {
                return config;
            }
            return rebuild(false);
        }
    }

    /**
     * Re-registers the config with localized labels. Called once on the first client tick, after
     * the language resources are available. Stored values are loaded again by SuneLib.
     */
    public static void refreshLocalized() {
        synchronized (InvisibleArmorConfig.class) {
            rebuild(true);
        }
    }

    private static SuneConfig rebuild(boolean localized) {
        SuneConfig built = SuneConfig.builder(InvisibleArmorPlayerClient.MOD_ID,
                        text(localized, "config.invisiblearmorplayer.title", FALLBACK_NAME))
                .description(text(localized,
                        "config.invisiblearmorplayer.description",
                        "Hide armor on your own player model. Client-side only."))
                .icon("IA")
                .accentColor(ACCENT_COLOR)
                .page(InvisibleArmorPlayerClient.CONFIG_PAGE,
                        text(localized,
                                "config.invisiblearmorplayer.page.general.title",
                                "General"),
                        text(localized,
                                "config.invisiblearmorplayer.page.general.description",
                                "Armor visibility for your own player model"),
                        "G",
                        page -> page
                                .toggle(InvisibleArmorPlayerClient.OPTION_ENABLED,
                                        text(localized,
                                                "config.invisiblearmorplayer.enabled.label",
                                                "Hide armor"),
                                        text(localized,
                                                "config.invisiblearmorplayer.enabled.description",
                                                "Skip the armor layer on your own player model. Other players still see your armor."),
                                        false))
                .register();
        config = built;
        return built;
    }

    public static boolean enabled() {
        SuneOption option = config().option(InvisibleArmorPlayerClient.CONFIG_PAGE, InvisibleArmorPlayerClient.OPTION_ENABLED);
        return option != null && option.getBoolean();
    }

    public static void setEnabled(boolean enabled) {
        SuneConfig current = config();
        SuneOption option = current.option(InvisibleArmorPlayerClient.CONFIG_PAGE, InvisibleArmorPlayerClient.OPTION_ENABLED);
        if (option == null || option.getBoolean() == enabled) {
            return;
        }
        option.setValue(enabled);
        current.save();
    }

    private static String text(boolean localized, String key, String fallback) {
        if (!localized) {
            return fallback;
        }
        try {
            String translated = Component.translatable(key).getString();
            if (translated != null && !translated.isEmpty() && !translated.equals(key)) {
                return translated;
            }
        } catch (Throwable ignored) {
            // Resources are not ready yet (or the translation is missing); use English.
        }
        return fallback;
    }
}
