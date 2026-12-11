package com.clacyworld.cwchance;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class CWchance extends JavaPlugin implements Listener {

    private double emeraldChance;
    private double totemChance;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        emeraldChance = readChance("drops.emerald.chance", 10.0);
        totemChance = readChance("drops.totem.chance", 100.0);

        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("CWchance enabled.");
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onEvokerDeath(EntityDeathEvent event) {
        if (event.getEntity().getType() != EntityType.EVOKER) {
            return;
        }

        List<ItemStack> drops = event.getDrops();

        // Replace the evoker's vanilla totem drop with the configured chances.
        // Emeralds are also managed here so the configured chance is authoritative.
        drops.removeIf(item -> item.getType() == Material.EMERALD
                || item.getType() == Material.TOTEM_OF_UNDYING);

        addDropIfRolled(drops, Material.EMERALD, emeraldChance);
        addDropIfRolled(drops, Material.TOTEM_OF_UNDYING, totemChance);
    }

    private double readChance(String path, double defaultChance) {
        double chance = getConfig().getDouble(path, defaultChance);

        if (!Double.isFinite(chance)) {
            getLogger().warning("Invalid chance at '" + path
                    + "'; using " + defaultChance + "%.");
            return defaultChance;
        }

        if (chance < 0.0 || chance > 100.0) {
            double clamped = Math.max(0.0, Math.min(100.0, chance));
            getLogger().warning("Chance at '" + path
                    + "' must be between 0 and 100; clamped to "
                    + clamped + "%.");
            return clamped;
        }

        return chance;
    }

    private void addDropIfRolled(List<ItemStack> drops, Material material, double chance) {
        if (chance >= 100.0
                || (chance > 0.0 && ThreadLocalRandom.current().nextDouble(100.0) < chance)) {
            drops.add(new ItemStack(material, 1));
        }
    }
}
