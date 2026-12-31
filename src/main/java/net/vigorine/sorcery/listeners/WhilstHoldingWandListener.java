package net.vigorine.sorcery.listeners;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.vigorine.sorcery.Main;
import net.vigorine.sorcery.classes.Keybinds;
import net.vigorine.sorcery.managers.SpellConfigManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class WhilstHoldingWandListener implements Listener {

    private final Keybinds keybinds = Main.getKeybinds();
    private HashMap<Player, String> spellMessage = new HashMap<>();

    @EventHandler
    public void onKeyF(PlayerSwapHandItemsEvent e) {
        Player player = e.getPlayer();
        ItemStack item = e.getOffHandItem();
        String name = PlainTextComponentSerializer.plainText().serialize(item.displayName());
        if(item.getType().equals(Material.STICK) && Objects.equals(name, "[Wand]")){
            ArrayList<String> keys = keybinds.getKeybinds(player);
            if(keys == null) {
                keybinds.createKeybinds(player);
            }
            if(player.isSneaking()) {
                keybinds.setKeybind(player, "SF");
                if(keys == null) {
                    player.sendMessage(Component.text(
                            "SF",
                            NamedTextColor.LIGHT_PURPLE
                    ));
                } else {
                    player.sendMessage(Component.text(
                            String.join("->", keys),
                            NamedTextColor.LIGHT_PURPLE
                    ));
                }
            } else {
                keybinds.setKeybind(player, "F");
                if(keys == null) {
                    player.sendMessage(Component.text(
                            "F",
                            NamedTextColor.LIGHT_PURPLE
                    ));
                } else {
                    player.sendMessage(Component.text(
                            String.join("->", keys),
                            NamedTextColor.LIGHT_PURPLE
                    ));
                }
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
            ArrayList<String> keys = keybinds.getKeybinds(player);
            if(keys == null) {
                keybinds.createKeybinds(player);
            }
            if(!player.isSneaking()) {
                keybinds.setKeybind(player, "Q");
                if(keys == null) {
                    player.sendMessage(Component.text(
                            "Q",
                            NamedTextColor.LIGHT_PURPLE
                    ));
                } else {
                    player.sendMessage(Component.text(
                            String.join("->", keys),
                            NamedTextColor.LIGHT_PURPLE
                    ));
                }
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
                    String msg = spellMessage.get(player);
                    ArrayList<String> finalKeybinds = keybinds.getKeybinds(player);
                    player.sendMessage(Component.text("You used these keybinds: " + String.join(", ", finalKeybinds), NamedTextColor.GOLD));
                    SpellConfigManager spellConfigManager = SpellConfigManager.getInstance();
                    ArrayList<String> spells = (ArrayList<String>) spellConfigManager.get("spells");
                    for (int i = 0; i < spells.toArray().length; i++) {
                        String spell = spells.get(i);
                        ArrayList<String> combo = (ArrayList<String>) spellConfigManager.get(spell + ".combination");
                        if(Objects.equals(finalKeybinds, combo)) {
                            if(msg != null && msg.equals(spell)) {
                                player.sendMessage(Component.text(
                                        "Successfully casted " + spell,
                                        NamedTextColor.GOLD
                                ));
                                keybinds.deleteKeybinds(player);
                                spellMessage.remove(player);
                                return;
                            }
                        }
                    }
                    if(msg != null) {
                        player.sendMessage(Component.text(
                                "That combination doesn't create a spell",
                                NamedTextColor.RED
                        ));
                    } else {
                        player.sendMessage(Component.text(
                                "You forgot to say the spell!",
                                NamedTextColor.RED
                        ));
                    }
                    spellMessage.remove(player);
                    keybinds.deleteKeybinds(player);
                }
            }
        }
    }

    @EventHandler
    public void onPlayerMessage(AsyncChatEvent e) {

        Player player = e.getPlayer();
        String message = PlainTextComponentSerializer.plainText().serialize(e.message());

        spellMessage.put(player, message.toUpperCase());
        player.sendMessage(message);

    }

}
