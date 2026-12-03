package net.magister.bookofdragons.client.util;

import net.magister.bookofdragons.client.gui.book.BookOfDragonsScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.util.UUID;

public class BookOfDragonsClientHelper {
    public static void openBookScreen(UUID dragonId) {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.execute(() -> {
            Screen currentScreen = minecraft.screen;
            if (currentScreen != null) {
                currentScreen.onClose();
            }
            minecraft.setScreen(new BookOfDragonsScreen(dragonId));
        });
    }
}