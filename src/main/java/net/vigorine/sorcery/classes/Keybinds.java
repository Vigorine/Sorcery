package net.vigorine.sorcery.classes;

import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;

public class Keybinds {

    HashMap<Player, ArrayList<String>> keybinds = new HashMap<>();

    public void createKeybinds(Player player) {
        setKeybinds(player, new ArrayList<>());
    }

    public void deleteKeybinds(Player player) {
        this.keybinds.remove(player);
    }

    public ArrayList<String> getKeybinds(Player player) {
        if(!this.keybinds.containsKey(player)) {
            return null;
        }
        return this.keybinds.get(player);
    }

    public void setKeybinds(Player player, ArrayList<String> keybinds) {
        this.keybinds.put(player, keybinds);
    }

    public void setKeybind(Player player, String keybind) {
        ArrayList<String> keybinds = getKeybinds(player);
        keybinds.add(keybind);
        this.keybinds.put(player, keybinds);
    }

}
