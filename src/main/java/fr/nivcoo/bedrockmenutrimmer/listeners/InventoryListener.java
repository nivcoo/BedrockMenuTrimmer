package fr.nivcoo.bedrockmenutrimmer.listeners;

import fr.nivcoo.bedrockmenutrimmer.BedrockMenuTrimmer;
import fr.nivcoo.bedrockmenutrimmer.BedrockUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class InventoryListener implements Listener {

    @EventHandler
    public void onOpen(InventoryOpenEvent e) {
        if (!(e.getPlayer() instanceof Player p)) return;
        if (!BedrockUtil.isBedrock(p)) return;

        Inventory inv = e.getView().getTopInventory();
        if (!isCustomInventory(inv)) return;

        Set<Material> targets = BedrockMenuTrimmer.get().getPanesToRemove();
        if (targets.isEmpty()) return;

        for (int i = 0; i < inv.getSize(); i++) {
            ItemStack it = inv.getItem(i);
            if (it == null) continue;
            if (targets.contains(it.getType())) {
                inv.setItem(i, null);
            }
        }
    }

    private boolean isCustomInventory(Inventory inv) {

        return inv.getType() == InventoryType.CHEST
                && inv.getLocation() == null;

    }
}
