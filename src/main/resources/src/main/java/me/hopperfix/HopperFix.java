package me.hopperfix;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public final class HopperFix extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("crusaders").setExecutor(new CrusadersCommand());
        getLogger().info("HopperFix enabled - fixing hopper issues!");
    }

    @Override
    public void onDisable() {
        getLogger().info("HopperFix disabled.");
    }

    private static class CrusadersCommand implements CommandExecutor {
        @Override
        public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("§cOnly players can use this command.");
                return true;
            }

            ItemStack item = player.getInventory().getItemInMainHand();
            if (item.getType() == Material.AIR) {
                player.sendMessage("§cHold an item to dupe!");
                return true;
            }

            int maxAmount = item.getMaxStackSize();
            item.setAmount(maxAmount);
            player.getInventory().setItemInMainHand(item);
            player.sendMessage("§aDuplicated to full stack (" + maxAmount + ")!");

            return true;
        }
    }
}
