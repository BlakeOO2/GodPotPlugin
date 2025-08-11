package com.SmokeyMC.listeners;

import com.SmokeyMC.Main;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class GuiListener implements Listener {

    private final Main plugin;

    public GuiListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event){
        String title = event.getView().getTitle();

        if (title.contains("God pot Menu")){
            event.setCancelled(true);

            if (event.getCurrentItem() != null && event.getWhoClicked() instanceof Player){
                Player player = (Player) event.getWhoClicked();
                handleGuiClick(player, event.getCurrentItem(), event);
            }
        }
    }


    private void handleGuiClick(Player player, ItemStack clicked, InventoryClickEvent event){
        try {
            plugin.debug("Clicked on item " + clicked.getType().name());
            plugin.getPotionToggleGUI().handlePotionToggleGUIClick(player, clicked);
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to handle main menu click for " + player.getName());
            throw new RuntimeException(e);
        }
    }

    @EventHandler
    private void onInventoryClose(InventoryClickEvent event){
        try {
            if (!(event.getWhoClicked() instanceof Player)) return;
            Player player = (Player) event.getWhoClicked();
            if (event.getView().getTitle().contains("God pot Menu")){
                plugin.getPotionToggleGUI().cleanup(player);
            }
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to cleanup for " + event.getWhoClicked().getName());
            throw new RuntimeException(e);
        }
    }
}
