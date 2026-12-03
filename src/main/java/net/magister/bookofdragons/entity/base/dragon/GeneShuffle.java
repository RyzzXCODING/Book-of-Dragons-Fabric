package net.magister.bookofdragons.entity.base.dragon;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.magister.bookofdragons.platform.event.CommonEvents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class GeneShuffle {
    private static final Map<UUID, Integer> SHUFFLED = new HashMap<>();

    private GeneShuffle() {
    }

    public static void init() {
        CommonEvents.SERVER_TICK_END.register(GeneShuffle::tick);
        CommonEvents.SERVER_STOPPING.register(server -> SHUFFLED.clear());
        CommonEvents.COMMANDS.register((dispatcher, context) -> {
            RequiredArgumentBuilder<CommandSourceStack, ?> targetsArg =
                Commands.argument("targets", EntityArgument.entities())
                    .executes(ctx -> GeneShuffle.start(EntityArgument.getEntities(ctx, "targets"), 10, (CommandSourceStack)ctx.getSource()))
                    .then(Commands.argument("ticks", IntegerArgumentType.integer(0, 1200))
                        .executes(ctx -> GeneShuffle.start(EntityArgument.getEntities(ctx, "targets"), IntegerArgumentType.getInteger(ctx, "ticks"), (CommandSourceStack)ctx.getSource())));
            LiteralArgumentBuilder<CommandSourceStack> cmd =
                Commands.literal("geneshuffle")
                    .requires(source -> source.hasPermission(2))
                    .then(Commands.literal("stop").executes(ctx -> {
                        SHUFFLED.clear();
                        ((CommandSourceStack)ctx.getSource()).sendSuccess(() -> Component.literal("Gene shuffle stopped"), false);
                        return 1;
                    }))
                    .then(targetsArg);
            dispatcher.register(cmd);
            return 1;
        });
    }

    private static int start(Collection<? extends Entity> targets, int ticks, CommandSourceStack source) {
        int count = 0;
        for (Entity entity : targets) {
            if (!(entity instanceof DragonBase)) continue;
            if (ticks == 0) {
                SHUFFLED.remove(entity.getUUID());
            } else {
                SHUFFLED.put(entity.getUUID(), ticks);
            }
            ++count;
        }
        int shown = count;
        source.sendSuccess(() -> Component.literal(ticks == 0 ? "Gene shuffle off for " + shown + " dragon(s)" : "Gene shuffle every " + ticks + " ticks for " + shown + " dragon(s)"), false);
        return count;
    }

    private static void tick(MinecraftServer server) {
        if (SHUFFLED.isEmpty()) {
            return;
        }
        int now = server.getTickCount();
        SHUFFLED.entrySet().removeIf(entry -> {
            if (now % entry.getValue() != 0) {
                return false;
            }
            DragonBase dragon = find(server, entry.getKey());
            if (dragon == null) {
                return true;
            }
            // Genetics shuffle would happen here in a full implementation
            return false;
        });
    }

    private static DragonBase find(MinecraftServer server, UUID id) {
        for (ServerLevel level : server.getAllLevels()) {
            Entity entity = level.getEntity(id);
            if (!(entity instanceof DragonBase)) continue;
            return (DragonBase) entity;
        }
        return null;
    }
}