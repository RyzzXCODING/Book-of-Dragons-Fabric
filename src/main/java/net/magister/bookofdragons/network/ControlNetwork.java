package net.magister.bookofdragons.network;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

import java.util.function.BiConsumer;

public class ControlNetwork {
    private static final String PROTOCOL_VERSION = "7";
    
    // Packet IDs
    public static final ResourceLocation OPEN_DRAGON_GUI_FROM_BOOK = packetId("open_dragon_gui_from_book");
    public static final ResourceLocation SYNC_DISCOVERY_DATA = packetId("sync_discovery_data");
    public static final ResourceLocation DISCOVERY_LEVEL_UPDATE = packetId("discovery_level_update");
    public static final ResourceLocation SYNC_TAMED_DRAGONS = packetId("sync_tamed_dragons");
    public static final ResourceLocation OPEN_DRAGON_GUI = packetId("open_dragon_gui");
    public static final ResourceLocation SAVE_NOTES = packetId("save_notes");
    public static final ResourceLocation BOOK_READ = packetId("book_read");
    public static final ResourceLocation REQUEST_TAMED_DRAGONS = packetId("request_tamed_dragons");
    public static final ResourceLocation REQUEST_DRAGON_PAGE = packetId("request_dragon_page");
    public static final ResourceLocation DRAGON_PAGE = packetId("dragon_page");
    public static final ResourceLocation RELEASE_DRAGON = packetId("release_dragon");
    public static final ResourceLocation GIVE_DRAGON = packetId("give_dragon");
    public static final ResourceLocation RENAME_DRAGON = packetId("rename_dragon");
    public static final ResourceLocation STRIP_LINE = packetId("strip_line");
    public static final ResourceLocation BOOK_STRIP = packetId("book_strip");
    public static final ResourceLocation REQUEST_PAINTED = packetId("request_painted");
    public static final ResourceLocation PAINTED_DRAGONS = packetId("painted_dragons");
    public static final ResourceLocation PIN_DRAGON = packetId("pin_dragon");
    public static final ResourceLocation PINNED_PLACES = packetId("pinned_places");
    public static final ResourceLocation REMOVE_PAINTED = packetId("remove_painted");

    private static ResourceLocation packetId(String name) {
        return ResourceLocation.fromNamespaceAndPath("bookofdragons", name);
    }

    public static void register() {
        // Server-bound packets
        ServerPlayNetworking.registerGlobalReceiver(OPEN_DRAGON_GUI_FROM_BOOK, (server, player, handler, buf, responseSender) -> {
            OpenDragonGUIFromBookMessage message = OpenDragonGUIFromBookMessage.decode(buf);
            OpenDragonGUIFromBookMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(OPEN_DRAGON_GUI, (server, player, handler, buf, responseSender) -> {
            OpenDragonGUIMessage message = OpenDragonGUIMessage.decode(buf);
            OpenDragonGUIMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(SAVE_NOTES, (server, player, handler, buf, responseSender) -> {
            SaveNotesMessage message = SaveNotesMessage.decode(buf);
            SaveNotesMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(BOOK_READ, (server, player, handler, buf, responseSender) -> {
            BookReadMessage message = BookReadMessage.decode(buf);
            BookReadMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(REQUEST_TAMED_DRAGONS, (server, player, handler, buf, responseSender) -> {
            RequestTamedDragonsMessage message = RequestTamedDragonsMessage.decode(buf);
            RequestTamedDragonsMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(REQUEST_DRAGON_PAGE, (server, player, handler, buf, responseSender) -> {
            RequestDragonPageMessage message = RequestDragonPageMessage.decode(buf);
            RequestDragonPageMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(RELEASE_DRAGON, (server, player, handler, buf, responseSender) -> {
            ReleaseDragonMessage message = ReleaseDragonMessage.decode(buf);
            ReleaseDragonMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(GIVE_DRAGON, (server, player, handler, buf, responseSender) -> {
            GiveDragonMessage message = GiveDragonMessage.decode(buf);
            GiveDragonMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(RENAME_DRAGON, (server, player, handler, buf, responseSender) -> {
            RenameDragonMessage message = RenameDragonMessage.decode(buf);
            RenameDragonMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(REQUEST_PAINTED, (server, player, handler, buf, responseSender) -> {
            RequestPaintedMessage message = RequestPaintedMessage.decode(buf);
            RequestPaintedMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(PIN_DRAGON, (server, player, handler, buf, responseSender) -> {
            PinDragonMessage message = PinDragonMessage.decode(buf);
            PinDragonMessage.handle(message, player);
        });
        
        ServerPlayNetworking.registerGlobalReceiver(REMOVE_PAINTED, (server, player, handler, buf, responseSender) -> {
            RemovePaintedMessage message = RemovePaintedMessage.decode(buf);
            RemovePaintedMessage.handle(message, player);
        });
    }

    // Client-bound packet senders
    public static void sendToAllClients(FriendlyByteBuf buf, ResourceLocation packetId) {
        // Would send to all players in a real implementation
    }
    
    public static void sendToPlayer(ServerPlayer player, FriendlyByteBuf buf, ResourceLocation packetId) {
        ServerPlayNetworking.send(player, packetId, buf);
    }
    
    public static void sendToClientsTracking(Entity entityToTrack, FriendlyByteBuf buf, ResourceLocation packetId) {
        // Would send to clients tracking the entity
    }
    
    public static void sendToClientsNear(ServerLevel level, double x, double y, double z, double radius, FriendlyByteBuf buf, ResourceLocation packetId) {
        // Would send to clients near the position
    }
    
    // Helper methods for sending packets
    public static void sendSyncDiscoveryData(ServerPlayer player, SyncDiscoveryDataMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, SYNC_DISCOVERY_DATA);
    }
    
    public static void sendDiscoveryLevelUpdate(ServerPlayer player, DiscoveryLevelUpdateMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, DISCOVERY_LEVEL_UPDATE);
    }
    
    public static void sendSyncTamedDragons(ServerPlayer player, SyncTamedDragonsMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, SYNC_TAMED_DRAGONS);
    }
    
    public static void sendDragonPage(ServerPlayer player, DragonPageMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, DRAGON_PAGE);
    }
    
    public static void sendStripLine(ServerPlayer player, StripLineMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, STRIP_LINE);
    }
    
    public static void sendBookStrip(ServerPlayer player, BookStripMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, BOOK_STRIP);
    }
    
    public static void sendPaintedDragons(ServerPlayer player, PaintedDragonsMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, PAINTED_DRAGONS);
    }
    
    public static void sendPinnedPlaces(ServerPlayer player, PinnedPlacesMessage message) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        message.encode(buf);
        sendToPlayer(player, buf, PINNED_PLACES);
    }
}