package net.vigorine.sorcery.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.vigorine.sorcery.Main;
import net.vigorine.sorcery.managers.PlayerConfigManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final Main plugin;

    public JoinListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        FileConfiguration config = this.plugin.getConfig();
        PlayerConfigManager playerConfigManager = PlayerConfigManager.getPlayerManager();

        if (!config.getBoolean("join-effects.enabled", true)) {
            return;
        }

        Player player = e.getPlayer();

        if(!config.contains(player.getUniqueId().toString())) {
            String message = this.plugin.getConfig().getString("join-effects.message");
            var component = Component.text(message.replace("{name}", player.getName())).color(NamedTextColor.GOLD).decorate(TextDecoration.BOLD);
            e.getPlayer().sendMessage(component);
            config.set(player.getUniqueId() + ".joined", true);
            playerConfigManager.set(player.getUniqueId() + ".wand.core", "null");
            playerConfigManager.set(player.getUniqueId() + ".wand.wood", "null");
            playerConfigManager.set(player.getUniqueId() + ".wand.length", "null");
            this.plugin.saveConfig();
        }
    }

}