package net.magister.bookofdragons.network.message;

import net.magister.bookofdragons.datagen.data.DragonDiscoveryData;
import net.minecraft.network.FriendlyByteBuf;

public class SyncDiscoveryDataMessage {
    private final DragonDiscoveryData data;

    public SyncDiscoveryDataMessage(DragonDiscoveryData data) {
        this.data = data;
    }

    public static void encode(SyncDiscoveryDataMessage message, FriendlyByteBuf buffer) {
        CompoundTag tag = new CompoundTag();
        message.data.saveToNBT(tag);
        buffer.writeNbt(tag);
    }

    public static SyncDiscoveryDataMessage decode(FriendlyByteBuf buffer) {
        CompoundTag tag = buffer.readNbt();
        DragonDiscoveryData data = new DragonDiscoveryData();
        data.loadFromNBT(tag);
        return new SyncDiscoveryDataMessage(data);
    }

    public static void handle(SyncDiscoveryDataMessage message, net.minecraft.server.level.ServerPlayer player) {
        // Client-bound packet, handled on client
    }
    
    public DragonDiscoveryData getData() { return data; }
}