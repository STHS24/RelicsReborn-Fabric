package io.github.sths24.relicsreborn.command;

import io.github.sths24.relicsreborn.keeper.KeeperItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class RelicCommands {

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {
                    dispatcher.register(
                            Commands.literal("relics")
                                    .executes(context -> {

                                        context.getSource().sendSuccess(
                                                () -> Component.literal("RelicsReborn is running!"),
                                                false);

                                        return Command.SINGLE_SUCCESS;
                                    })
                                    .then(
                                        Commands.literal("keeper")
                                            .executes(context -> {
                                                ServerPlayer player = context.getSource().getPlayerOrException();
                                                ItemStack keeper = KeeperItem.create();
                                                boolean added = player.getInventory().add(keeper);

                                                if (!added) {
                                                    context.getSource().sendFailure(
                                                        Component.literal("Your invnetory is full.")
                                                    );

                                                    return 0;
                                                }

                                                return Command.SINGLE_SUCCESS;
                                            })
                                    )
                                    
                    );
                });
    }
}