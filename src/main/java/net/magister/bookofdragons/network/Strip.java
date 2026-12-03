package net.magister.bookofdragons.network;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class Strip {
    public static void say(ServerPlayer player, Component message) {
        player.displayClientMessage(message, true);
    }
}