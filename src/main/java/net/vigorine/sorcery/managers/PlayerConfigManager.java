package net.vigorine.sorcery.managers;

import net.vigorine.sorcery.Main;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.util.ArrayList;

public class PlayerConfigManager {

    private final static PlayerConfigManager instance = new PlayerConfigManager();

    private File file;
    private YamlConfiguration config;

    private PlayerConfigManager() {

    }

    public void load() {
        Plugin plugin = Main.getInstance();
        file = new File(plugin.getDataFolder(), "players.yml");

        if(!file.exists()) {
            plugin.saveResource("players.yml", false);
        }

        config = new YamlConfiguration();
        config.options().parseComments(true);

        try {
            config.load(file);
            save();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try {
            config.save(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Object get(String path) {
        return config.get(path);
    }

    public void set(String path, Object value) {
        config.set(path, value);

        save();
    }

    public ArrayList<String> getPlayers() {
        return new ArrayList<>(config.getKeys(true));
    }

    public static PlayerConfigManager getPlayerManager() {
        return instance;
    }

}