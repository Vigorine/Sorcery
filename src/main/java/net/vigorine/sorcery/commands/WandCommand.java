package net.vigorine.sorcery.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.vigorine.sorcery.Main;
import net.vigorine.sorcery.managers.PlayerConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WandCommand {

    private static String argument;
    private static final PlayerConfigManager playerConfigManager = PlayerConfigManager.getPlayerManager();

    public static LiteralCommandNode<CommandSourceStack> create() {

        return Commands.literal("wand")
                .then(Commands.literal("find")
                        .then(Commands.argument("target", ArgumentTypes.player())
                                .executes(context -> {

                                    PlayerSelectorArgumentResolver resolver = context.getArgument("target", PlayerSelectorArgumentResolver.class);
                                    Player target = resolver.resolve(context.getSource()).getFirst();
                                    CommandSourceStack source = context.getSource();

                                    if(!(source.getExecutor() instanceof Player p)) {
                                        error(source);
                                        return 0;
                                    }

                                    PlayerConfigManager playerConfigManager = PlayerConfigManager.getPlayerManager();

                                    String wood = playerConfigManager.get(target.getUniqueId() + ".wand.wood").toString();
                                    String core = playerConfigManager.get(target.getUniqueId() + ".wand.core").toString();

                                    if(Objects.equals(wood, "null") || Objects.equals(core, "null")) {
                                        source.getSender().sendMessage(Component.text(
                                                "Player does not have a wand.",
                                                NamedTextColor.RED
                                        ));
                                        return 0;
                                    }

                                    source.getSender().sendMessage(Component.text(
                                            target.getName() + "'s wand is: " + wood + " wood with " + core + " core.",
                                            NamedTextColor.GOLD
                                    ));

                                    return Command.SINGLE_SUCCESS;

                                })))
                .then(Commands.literal("set")
                        .then(Commands.argument("target", ArgumentTypes.player())
                                .then(Commands.argument("wood/core", StringArgumentType.word())
                                        .executes(context -> {
                                            Plugin plugin = Main.getInstance();
                                            FileConfiguration config = plugin.getConfig();
                                            ArrayList<String> woods = new ArrayList<>(config.getStringList("woods"));
                                            ArrayList<String> cores = new ArrayList<>(config.getStringList("cores"));

                                            argument = "null";

                                            String arg = context.getArgument("wood/core", String.class);
                                            PlayerSelectorArgumentResolver resolver = context.getArgument("target", PlayerSelectorArgumentResolver.class);
                                            Player target = resolver.resolve(context.getSource()).getFirst();

                                            for (int i = 0; i < woods.toArray().length; i++) {
                                                String wood = woods.get(i);
                                                if(Objects.equals(arg, wood.toLowerCase())) {
                                                    argument = wood;
                                                }
                                            }

                                            if(Objects.equals(argument, "null")) {
                                                for (int i = 0; i < cores.toArray().length; i++) {
                                                    String core = cores.get(i).replaceAll("\\s","").toLowerCase();
                                                    if(Objects.equals(arg, core)) {
                                                        argument = cores.get(i);
                                                    }
                                                }
                                                if(Objects.equals(argument, "null")) return 0;
                                                return setWandCore(context.getSource(), argument, target);
                                            }

                                            return setWandWood(context.getSource(), argument, target);
                                        }))))
                .then(Commands.literal("get")
                        .then(Commands.argument("target", ArgumentTypes.player())
                                .executes(context -> {
                                    PlayerSelectorArgumentResolver resolver = context.getArgument("target", PlayerSelectorArgumentResolver.class);
                                    Player target = resolver.resolve(context.getSource()).getFirst();
                                    CommandSourceStack source = context.getSource();

                                    if(!(source.getExecutor() instanceof Player p)) {
                                        error(source);
                                        return 0;
                                    }

                                    String wood = playerConfigManager.get(target.getUniqueId() + ".wand.wood").toString();
                                    String core = playerConfigManager.get(target.getUniqueId() + ".wand.core").toString();

                                    ItemStack wand = new ItemStack(Material.STICK);
                                    ItemMeta wandMeta = wand.getItemMeta();
                                    wandMeta.customName(Component.text("Wand").color(NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false));
                                    wandMeta.lore(List.of(
                                            Component.text(wood).color(NamedTextColor.DARK_PURPLE).decoration(TextDecoration.ITALIC, false),
                                            Component.text(core).color(NamedTextColor.DARK_PURPLE).decoration(TextDecoration.ITALIC, false),
                                            Component.text(target.getName()).color(NamedTextColor.DARK_PURPLE).decoration(TextDecoration.ITALIC, false)
                                    ));
                                    wand.setItemMeta(wandMeta);

                                    p.getInventory().addItem(wand);
                                    p.sendMessage(Component.text("Received " + target.getName() + "'s wand!", NamedTextColor.GOLD));

                                    return Command.SINGLE_SUCCESS;
                                })))
                .build();

    }

    private static void error(CommandSourceStack source) {
        source.getSender().sendMessage(Component.text(
                "Only a player can use this command.",
                NamedTextColor.RED
        ));
    }

    private static int setWandWood(CommandSourceStack source, String wood, Player target) {
        if(!(source.getExecutor() instanceof Player p)) {
            error(source);
            return 0;
        }

        playerConfigManager.set(target.getUniqueId() + ".wand.wood", wood);
        source.getSender().sendMessage(Component.text(
                "Successfully changed " + target.getName() + "'s wand wood to: " + wood,
                NamedTextColor.GOLD
        ));

        return Command.SINGLE_SUCCESS;
    }

    private static int setWandCore(CommandSourceStack source, String core, Player target) {
        if(!(source.getExecutor() instanceof Player p)) {
            error(source);
            return 0;
        }

        playerConfigManager.set(target.getUniqueId() + ".wand.core", core);
        source.getSender().sendMessage(Component.text(
                "Successfully changed " + target.getName() + "'s wand core to: " + core,
                NamedTextColor.GOLD
        ));

        return Command.SINGLE_SUCCESS;
    }
}
