package club.warjorn.disablevillagers;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.Merchant;
import org.bukkit.plugin.java.JavaPlugin;

public class DisableVillagers extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        // Do not remove villagers — block trading/interactions per-world instead
    }

    @EventHandler
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (event.getRightClicked() != null && event.getRightClicked().getType() == EntityType.VILLAGER) {
            String worldName = event.getPlayer().getWorld().getName();
            if (getConfig().getBoolean("worlds." + worldName, false)) {
                event.setCancelled(true);
                // optional: notify player
                // event.getPlayer().sendMessage("Villager trading is disabled in this world.");
            }
        }
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (event.getEntityType() == EntityType.VILLAGER) {
            String worldName = event.getLocation().getWorld().getName();
            if (getConfig().getBoolean("worlds." + worldName, false)) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onInventoryOpen(InventoryOpenEvent event) {
        if (event.getInventory().getHolder() instanceof Merchant) {
            String worldName = event.getPlayer().getWorld().getName();
            if (getConfig().getBoolean("worlds." + worldName, false)) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() instanceof Merchant) {
            String worldName = event.getWhoClicked().getWorld().getName();
            if (getConfig().getBoolean("worlds." + worldName, false)) {
                event.setCancelled(true);
            }
        }
    }
}