package net.vigorine.sorcery;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.vigorine.sorcery.classes.Keybinds;
import net.vigorine.sorcery.commands.TestCommand;
import net.vigorine.sorcery.commands.WandCommand;
import net.vigorine.sorcery.listeners.JoinListener;
import net.vigorine.sorcery.listeners.WhilstHoldingWandListener;
import net.vigorine.sorcery.managers.PlayerConfigManager;
import net.vigorine.sorcery.managers.SpellConfigManager;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class Main extends JavaPlugin {

    public static Plugin getInstance() {
        return getPlugin(Main.class);
    }
    private static Keybinds keybinds = new Keybinds();

    @Override
    public void onEnable() {
        // Plugin startup logic

        saveDefaultConfig();
        getConfig();
        PlayerConfigManager.getInstance().load();
        SpellConfigManager.getInstance().load();

        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
        getServer().getPluginManager().registerEvents(new WhilstHoldingWandListener(), this);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(TestCommand.create());
            event.registrar().register(WandCommand.create());
        });

        getLogger().log(Level.INFO, "Sorcery Plugin has loaded!");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        saveConfig();
        PlayerConfigManager.getInstance().save();
        SpellConfigManager.getInstance().save();

        getLogger().log(Level.INFO, "Sorcery Plugin has unloaded!");

    }

    public static Keybinds getKeybinds() {
        return keybinds;
    }

    public void setKeybinds(Keybinds keybinds) {
        Main.keybinds = keybinds;
    }
}
