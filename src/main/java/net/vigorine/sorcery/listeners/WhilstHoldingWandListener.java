package net.vigorine.sorcery.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.vigorine.sorcery.Main;
import net.vigorine.sorcery.classes.Keybinds;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

public class WhilstHoldingWandListener implements Listener {

    private final Keybinds keybinds = Main.getKeybinds();

    @EventHandler
    public void onKeyF(PlayerSwapHandItemsEvent e) {
        Player player = e.getPlayer();
        ItemStack item = e.getOffHandItem();
        String name = PlainTextComponentSerializer.plainText().serialize(item.displayName());
        if(item.getType().equals(Material.STICK) && Objects.equals(name, "[Wand]")){
            if(keybinds.getKeybinds(player) == null) {
                keybinds.createKeybinds(player);
            }
            if(player.isSneaking()) {
                keybinds.setKeybind(player, "SF");
            } else {
                keybinds.setKeybind(player, "F");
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
            if(keybinds.getKeybinds(player) == null) {
                keybinds.createKeybinds(player);
            }
            if(!player.isSneaking()) {
                keybinds.setKeybind(player, "Q");
                e.setCancelled(true);
            }
        }

    }

    @EventHandler
    public void onLeftClick(PlayerInteractEvent e) {
        if(e.getAction() == Action.LEFT_CLICK_AIR || e.getAction() == Action.LEFT_CLICK_BLOCK) {
            Player player = e.getPlayer();
            ItemStack item = e.getItem();
            String name = PlainTextComponentSerializer.plainText().serialize(item.displayName());
            if(item.getType().equals(Material.STICK) && Objects.equals(name, "[Wand]")) {
                if(!(keybinds.getKeybinds(player) == null)) {
                    player.sendMessage(Component.text("You used these keybinds: " + String.join(", ", keybinds.getKeybinds(player)), NamedTextColor.GOLD));
                    keybinds.deleteKeybinds(player);
                }
            }
        }
    }

}
