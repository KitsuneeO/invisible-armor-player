package dev.kitsunee.invisiblearmor;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

/** Small version bridge for the action bar status message (26.1+ layout). */
public final class ChatFeedback {
    private ChatFeedback() {
    }

    public static void actionBar(Minecraft minecraft, Component message) {
        if (minecraft.player != null) {
            minecraft.player.sendOverlayMessage(message);
        }
    }
}
