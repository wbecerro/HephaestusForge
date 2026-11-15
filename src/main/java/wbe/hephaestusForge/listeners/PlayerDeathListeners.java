package wbe.hephaestusForge.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import wbe.hephaestusForge.HephaestusForge;
import wbe.hephaestusForge.items.DeathItem;

public class PlayerDeathListeners implements Listener {

    @EventHandler(priority = EventPriority.NORMAL)
    public void useDeathItem(PlayerDeathEvent event) {
        Player player = event.getEntity();

        if(player.getInventory().containsAtLeast(new DeathItem(), 1)) {
            if(HephaestusForge.config.deathItemSaveItems) {
                event.setKeepInventory(true);
                event.getDrops().clear();
            }

            if(HephaestusForge.config.deathItemSaveXp) {
                event.setKeepLevel(true);
                event.setDroppedExp(0);
            }

            player.getInventory().removeItem(new ItemStack[]{new DeathItem()});
            player.sendMessage(HephaestusForge.messages.usedDeathItem);
        }
    }
}
