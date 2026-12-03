package net.magister.bookofdragons.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.ResourceLocation;

public class ModNetworking {
    public static void register() {
        ControlNetwork.register();
    }
    
    public static void registerClient() {
        // Client-side networking registration
    }
}