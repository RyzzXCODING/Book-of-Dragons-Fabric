package net.magister.bookofdragons.network.message;

import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.network.FriendlyByteBuf;

public class DiscoveryLevelUpdateMessage {
    private final DragonType dragonType;
    private final boolean encountered;
    private final boolean killed;
    private final boolean tamed;
    private final boolean bonded;

    public DiscoveryLevelUpdateMessage(DragonType dragonType, boolean encountered, boolean killed, boolean tamed, boolean bonded) {
        this.dragonType = dragonType;
        this.encountered = encountered;
        this.killed = killed;
        this.tamed = tamed;
        this.bonded = bonded;
    }

    public static void encode(DiscoveryLevelUpdateMessage message, FriendlyByteBuf buffer) {
        buffer.writeUtf(message.dragonType.getSerializedName());
        buffer.writeBoolean(message.encountered);
        buffer.writeBoolean(message.killed);
        buffer.writeBoolean(message.tamed);
        buffer.writeBoolean(message.bonded);
    }

    public static DiscoveryLevelUpdateMessage decode(FriendlyByteBuf buffer) {
        String type = buffer.readUtf();
        boolean encountered = buffer.readBoolean();
        boolean killed = buffer.readBoolean();
        boolean tamed = buffer.readBoolean();
        boolean bonded = buffer.readBoolean();
        return new DiscoveryLevelUpdateMessage(net.magister.bookofdragons.entity.data.DragonType.fromString(type), encountered, killed, tamed, bonded);
    }

    public static void handle(DiscoveryLevelUpdateMessage message, net.minecraft.server.level.ServerPlayer player) {
        // Client-bound packet, handled on client
    }
    
    public DragonType getDragonType() { return dragonType; }
    public boolean isEncountered() { return encountered; }
    public boolean isKilled() { return killed; }
    public boolean isTamed() { return tamed; }
    public boolean isBonded() { return bonded; }
}