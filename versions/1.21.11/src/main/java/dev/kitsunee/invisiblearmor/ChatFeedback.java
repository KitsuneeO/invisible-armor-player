package dev.kitsunee.invisiblearmor;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

/** Small version bridge for the action bar status message (1.21 - 1.21.11 layout). */
public final class ChatFeedback {
    private ChatFeedback() {
    }

    public static void actionBar(Minecraft minecraft, Component message) {
        if (minecraft.player != null) {
            minecraft.player.displayClientMessage(message, true);
        }
    }
}
