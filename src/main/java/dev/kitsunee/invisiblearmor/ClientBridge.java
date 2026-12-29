package dev.kitsunee.invisiblearmor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/** Small version bridge for reading and switching the current screen (26.2+ layout). */
public final class ClientBridge {
    private ClientBridge() {
    }

    public static Screen currentScreen(Minecraft minecraft) {
        return minecraft.gui.screen();
    }

    public static void setScreen(Minecraft minecraft, Screen screen) {
        minecraft.gui.setScreen(screen);
    }
}
