package net.vigorine.sorcery.listeners;

import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.vigorine.sorcery.Main;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

public class KeybindWhilstHoldingWandListener implements Listener {

    private final Main plugin;

    public KeybindWhilstHoldingWandListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onKeyF(PlayerSwapHandItemsEvent e) {
        Player player = e.getPlayer();
        ItemStack item = e.getOffHandItem();
        String name = PlainTextComponentSerializer.plainText().serialize(item.displayName());
        if(item.getType().equals(Material.STICK) && Objects.equals(name, "[Wand]")){
            if(player.isSneaking()) {
                player.sendMessage("Test2");
            } else {
                player.sendMessage("Test1");
            }

            e.setCancelled(true);
        }

    }

    @EventHandler
    public void onKeyQ(PlayerDropItemEvent e) {
        Player player = (Player) e.getPlayer();
        ItemStack item = e.getItemDrop().getItemStack();
        String name = PlainTextComponentSerializer.plainText().serialize(item.displayName());
        if(item.getType().equals(Material.STICK) && Objects.equals(name, "[Wand]")){
            if(player.isSneaking()) {
                player.sendMessage("Test4");
            } else {
                player.sendMessage("Test3");
            }

            e.setCancelled(true);
        }

    }

}
