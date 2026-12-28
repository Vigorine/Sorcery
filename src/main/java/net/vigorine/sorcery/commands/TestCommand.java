package net.vigorine.sorcery.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import net.vigorine.sorcery.Main;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class TestCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {

        return Commands.literal("test")
                .then(Commands.argument("argument", StringArgumentType.word())
                        .executes(context -> {
                            CommandSender sender = context.getSource().getSender();
                            String arg = StringArgumentType.getString(context, "argument");
                            sender.sendMessage(Component.text(
                                    arg
                            ));
                            return Command.SINGLE_SUCCESS;
                        }))
                .build();
    }

}
