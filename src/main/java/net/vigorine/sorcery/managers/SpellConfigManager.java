package net.vigorine.sorcery.managers;

import net.vigorine.sorcery.Main;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.util.ArrayList;

public class SpellConfigManager {

    private final static SpellConfigManager instance = new SpellConfigManager();

    private File file;
    private YamlConfiguration config;

    private SpellConfigManager() {

    }

    public void load() {
        Plugin plugin = Main.getInstance();
        file = new File(plugin.getDataFolder(), "spells.yml");

        if(!file.exists()) {
            plugin.saveResource("spells.yml", false);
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

    public ArrayList<String> getSpells() {
        return new ArrayList<String>(config.getKeys(false));
    }

    public static SpellConfigManager getInstance() {
        return instance;
    }

}