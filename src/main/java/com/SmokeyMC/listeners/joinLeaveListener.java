package com.SmokeyMC.listeners;

import com.SmokeyMC.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffect;

public class joinLeaveListener implements Listener {

    private int twoDaysInTicket = 1728000 *2;

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        for (PotionEffect effect : event.getPlayer().getActivePotionEffects()){
            if (effect.getDuration() > twoDaysInTicket && !event.getPlayer().hasPermission("godpot.bypass")){
                event.getPlayer().removePotionEffect(effect.getType());
                Main.getInstance().debug("Removed effect " + effect.getType().getName() + " for " + event.getPlayer().getName());
            }
        }
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event){

    }
}
