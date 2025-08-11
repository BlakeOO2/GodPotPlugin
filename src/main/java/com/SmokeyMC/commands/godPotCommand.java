package com.SmokeyMC.commands;

import com.SmokeyMC.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class godPotCommand implements CommandExecutor {

    private final Main plugin;

    public godPotCommand(Main pluign) {
        this.plugin = pluign;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        plugin.debug("Executing command God Pot");

        if (!(sender instanceof Player)) {
            plugin.getLogger().info("Only players can use this command");
            return false;
        }


        if (sender.hasPermission("godpot.use")) {
            if (args.length == 0) {
                Player player = (Player) sender;
                plugin.getPotionToggleGUI().openPotionToggleGUI(player);
                return true;
            }
        } else {
            sender.sendMessage("§CYou do not have permission to use this command");
            sender.sendMessage("§aUse /buy to purchase a subscription to use this feature!");
            return false;
        }
        return false;
    }
}

