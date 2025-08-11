package com.SmokeyMC;

import com.SmokeyMC.commands.godPotCommand;
import com.SmokeyMC.gui.PotionToggleGUI;
import com.SmokeyMC.listeners.GuiListener;
import com.SmokeyMC.listeners.joinLeaveListener;
import org.bukkit.plugin.java.JavaPlugin;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends JavaPlugin {

    private PotionToggleGUI potionToggleGUI;
    private GuiListener guiListener;
    private static Main instance;


    public void onEnable(){
        this.instance =  this;
        this.potionToggleGUI = new PotionToggleGUI(this);
        this.guiListener = new GuiListener(this);
        registerCommand();
        registerListener();
    }

    public void onDisable(){

    }

    public void onReload(){

    }

    private void registerCommand(){
        getCommand("godpot").setExecutor(new godPotCommand(this));
    }

    private void registerListener(){
        getServer().getPluginManager().registerEvents(new GuiListener(this), this);
        getServer().getPluginManager().registerEvents(new joinLeaveListener(), this);
    }
    public void debug(String message){
        if(getConfig().getBoolean("debug")){
            getLogger().info("[Debug]"+ message);
        }
    }

    public PotionToggleGUI getPotionToggleGUI(){
        return this.potionToggleGUI;
    }

    public static Main getInstance() {
        return instance;
    }

}