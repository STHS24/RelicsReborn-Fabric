package io.github.sths24.relicsreborn.command;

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
                                false
                            );

                            return Command.SINGLE_SUCCESS;
                    })
                );
            }
        );
    }
}