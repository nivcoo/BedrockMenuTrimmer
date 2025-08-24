package fr.nivcoo.bedrockmenutrimmer;

import fr.nivcoo.bedrockmenutrimmer.listeners.InventoryListener;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class BedrockMenuTrimmer extends JavaPlugin {
    private static BedrockMenuTrimmer INSTANCE;
    private boolean floodgatePresent;

    @Override
    public void onEnable() {
        INSTANCE = this;
        floodgatePresent = Bukkit.getPluginManager().getPlugin("floodgate") != null;
        Bukkit.getPluginManager().registerEvents(new InventoryListener(), this);
    }

    public static BedrockMenuTrimmer get() {
        return INSTANCE;
    }

    public boolean isFloodgatePresent() {
        return floodgatePresent;
    }

    public Set<Material> getPanesToRemove() {
        Set<Material> panesToRemove = new HashSet<>();
        panesToRemove.add(Material.GRAY_STAINED_GLASS_PANE);
        panesToRemove.add(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
        panesToRemove.add(Material.BLACK_STAINED_GLASS_PANE);
        return panesToRemove;

    }
}
