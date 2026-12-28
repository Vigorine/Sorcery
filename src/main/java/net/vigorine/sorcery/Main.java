package net.vigorine.sorcery;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.vigorine.sorcery.commands.SetWandCommand;
import net.vigorine.sorcery.commands.TestCommand;
import net.vigorine.sorcery.listeners.JoinListener;
import net.vigorine.sorcery.managers.PlayerConfigManager;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class Main extends JavaPlugin {

    public static Plugin getInstance() {
        return getPlugin(Main.class);
    }

    @Override
    public void onEnable() {
        // Plugin startup logic

        saveDefaultConfig();
        getConfig();
        PlayerConfigManager.getPlayerManager().load();

        getServer().getPluginManager().registerEvents(new JoinListener(this), this);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(SetWandCommand.create());
            event.registrar().register(TestCommand.create());
        });

        getLogger().log(Level.INFO, "Sorcery Plugin has loaded!");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        saveConfig();
        PlayerConfigManager.getPlayerManager().save();

        getLogger().log(Level.INFO, "Sorcery Plugin has unloaded!");

    }
}
