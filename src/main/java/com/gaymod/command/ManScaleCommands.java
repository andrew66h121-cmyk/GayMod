package com.gaymod.command;

import com.gaymod.body.ManScale;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ManScaleCommands {
    private static final Map<UUID, ManScale> PLAYER_SCALES = new HashMap<>();

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("gaymod")
            .then(Commands.literal("manscale")
                .then(Commands.literal("get")
                    .executes(ctx -> {
                        ServerPlayer player = ctx.getSource().getPlayerOrException();
                        ManScale scale = getOrCreate(player);
                        ctx.getSource().sendSuccess(() -> Component.literal(
                            "Man Scale: " + scale.getValue() + " (" + scale.getRank() + ")"
                        ), false);
                        return 1;
                    })
                )
                .then(Commands.literal("set")
                    .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("value", IntegerArgumentType.integer(0, 100))
                            .executes(ctx -> {
                                ServerPlayer target = EntityArgument.getPlayer(ctx, "player");
                                int value = IntegerArgumentType.getInteger(ctx, "value");
                                ManScale scale = getOrCreate(target);
                                scale.setValue(value);
                                ctx.getSource().sendSuccess(() -> Component.literal(
                                    "Man Scale de " + target.getName().getString() + " puesto a " + value
                                ), true);
                                return 1;
                            })
                        )
                    )
                )
                .then(Commands.literal("add")
                    .then(Commands.argument("amount", IntegerArgumentType.integer(-50, 50))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            int amount = IntegerArgumentType.getInteger(ctx, "amount");
                            ManScale scale = getOrCreate(player);
                            scale.add(amount);
                            ctx.getSource().sendSuccess(() -> Component.literal(
                                "Man Scale ahora: " + scale.getValue() + " (" + scale.getRank() + ")"
                            ), false);
                            return 1;
                        })
                    )
                )
            )
        );
    }

    public static ManScale getOrCreate(ServerPlayer player) {
        return PLAYER_SCALES.computeIfAbsent(player.getUUID(), k -> new ManScale(30));
    }

    public static ManScale getForMob(int base) {
        return new ManScale(base);
    }
}
