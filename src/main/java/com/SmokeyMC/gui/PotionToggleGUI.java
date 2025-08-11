package com.SmokeyMC.gui;

import com.SmokeyMC.Main;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

import java.util.*;

import static org.bukkit.potion.PotionType.SWIFTNESS;

public class PotionToggleGUI {

    private Main plugin;
    private final Map<UUID, Inventory> potionMenu;

    public PotionToggleGUI(Main plugin){
        this.plugin = plugin;
        this.potionMenu = new HashMap<>();
    }


    public void openPotionToggleGUI(Player player){
        try {
            plugin.debug("Opening main menu for " + player.getName());

            Inventory inv = plugin.getServer().createInventory(null, 27, "§cGod pot Menu");

            ItemStack swiftness = new ItemStack(Material.POTION);
            ItemStack Turtle = new ItemStack(Material.POTION);
            ItemStack waterBreaking = new ItemStack(Material.POTION);
            ItemStack FireRes = new ItemStack(Material.POTION);
            ItemStack NightVision = new ItemStack(Material.POTION);
            ItemStack Luck = new ItemStack(Material.POTION);
            ItemStack slowFalling = new ItemStack(Material.POTION);
            ItemStack healing = new ItemStack(Material.POTION);
            ItemStack leaping = new ItemStack(Material.POTION);
            ItemStack strength = new ItemStack(Material.POTION);
            ItemStack regen = new ItemStack(Material.POTION);

            PotionMeta swiftMeta = (PotionMeta) swiftness.getItemMeta();
            swiftMeta.addCustomEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 2), true);
            swiftMeta.setDisplayName(ChatColor.GREEN + "Swiftness");
            swiftMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES); // hides vanilla potion tooltip

            String description = ChatColor.GRAY + "Grants Speed II";
            String activeStatus = isPotionActive(player, PotionEffectType.SPEED)
                    ? ChatColor.GREEN + "Active"
                    : ChatColor.RED + "Not Active";

            swiftMeta.setLore(Arrays.asList(description, activeStatus));
            swiftness.setItemMeta(swiftMeta);

            // For Turtle Master
            PotionMeta turtleMeta = (PotionMeta) Turtle.getItemMeta();
            turtleMeta.addCustomEffect(new PotionEffect(PotionEffectType.RESISTANCE, Integer.MAX_VALUE, 3), true);
            turtleMeta.addCustomEffect(new PotionEffect(PotionEffectType.SLOWNESS, Integer.MAX_VALUE, 2), true);
            turtleMeta.setDisplayName(ChatColor.GREEN + "Turtle Master");
            turtleMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            turtleMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Resistance III & Slowness II",
                    isPotionActive(player, PotionEffectType.RESISTANCE) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            Turtle.setItemMeta(turtleMeta);

// For Water Breathing
            PotionMeta waterBreathingMeta = (PotionMeta) waterBreaking.getItemMeta();
            waterBreathingMeta.addCustomEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, Integer.MAX_VALUE, 0), true);
            waterBreathingMeta.setDisplayName(ChatColor.GREEN + "Water Breathing");
            waterBreathingMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            waterBreathingMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Water Breathing",
                    isPotionActive(player, PotionEffectType.WATER_BREATHING) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            waterBreaking.setItemMeta(waterBreathingMeta);

// For Fire Resistance
            PotionMeta fireResMeta = (PotionMeta) FireRes.getItemMeta();
            fireResMeta.addCustomEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, Integer.MAX_VALUE, 0), true);
            fireResMeta.setDisplayName(ChatColor.GREEN + "Fire Resistance");
            fireResMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            fireResMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Fire Resistance",
                    isPotionActive(player, PotionEffectType.FIRE_RESISTANCE) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            FireRes.setItemMeta(fireResMeta);

// For Night Vision
            PotionMeta nightVisionMeta = (PotionMeta) NightVision.getItemMeta();
            nightVisionMeta.addCustomEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 0), true);
            nightVisionMeta.setDisplayName(ChatColor.GREEN + "Night Vision");
            nightVisionMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            nightVisionMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Night Vision",
                    isPotionActive(player, PotionEffectType.NIGHT_VISION) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            NightVision.setItemMeta(nightVisionMeta);

// For Luck
            PotionMeta luckMeta = (PotionMeta) Luck.getItemMeta();
            luckMeta.addCustomEffect(new PotionEffect(PotionEffectType.LUCK, Integer.MAX_VALUE, 0), true);
            luckMeta.setDisplayName(ChatColor.GREEN + "Luck");
            luckMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            luckMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Luck",
                    isPotionActive(player, PotionEffectType.LUCK) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            Luck.setItemMeta(luckMeta);

// For Slow Falling
            PotionMeta slowFallingMeta = (PotionMeta) slowFalling.getItemMeta();
            slowFallingMeta.addCustomEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, Integer.MAX_VALUE, 0), true);
            slowFallingMeta.setDisplayName(ChatColor.GREEN + "Slow Falling");
            slowFallingMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            slowFallingMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Slow Falling",
                    isPotionActive(player, PotionEffectType.SLOW_FALLING) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            slowFalling.setItemMeta(slowFallingMeta);

// For Healing
            PotionMeta healingMeta = (PotionMeta) healing.getItemMeta();
            healingMeta.addCustomEffect(new PotionEffect(PotionEffectType.HEALTH_BOOST, 1, 1), true);
            healingMeta.setDisplayName(ChatColor.GREEN + "Healing");
            healingMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            healingMeta.setLore(Arrays.asList(ChatColor.GRAY + "Instantly restores health",
                    isPotionActive(player, PotionEffectType.HEALTH_BOOST) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            healing.setItemMeta(healingMeta);

// For Leaping
            PotionMeta leapingMeta = (PotionMeta) leaping.getItemMeta();
            leapingMeta.addCustomEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, Integer.MAX_VALUE, 1), true);
            leapingMeta.setDisplayName(ChatColor.GREEN + "Leaping");
            leapingMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            leapingMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Jump Boost II",
                    isPotionActive(player, PotionEffectType.JUMP_BOOST) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            leaping.setItemMeta(leapingMeta);

// For Strength
            PotionMeta strengthMeta = (PotionMeta) strength.getItemMeta();
            strengthMeta.addCustomEffect(new PotionEffect(PotionEffectType.STRENGTH, Integer.MAX_VALUE, 1), true);
            strengthMeta.setDisplayName(ChatColor.GREEN + "Strength");
            strengthMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            strengthMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Strength II",
                    isPotionActive(player, PotionEffectType.STRENGTH) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            strength.setItemMeta(strengthMeta);

// For Regeneration
            PotionMeta regenMeta = (PotionMeta) regen.getItemMeta();
            regenMeta.addCustomEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 1), true);
            regenMeta.setDisplayName(ChatColor.GREEN + "Regeneration");
            regenMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            regenMeta.setLore(Arrays.asList(ChatColor.GRAY + "Grants Regeneration II",
                    isPotionActive(player, PotionEffectType.REGENERATION) ? ChatColor.GREEN + "Active" : ChatColor.RED + "Not Active"));
            regen.setItemMeta(regenMeta);




            inv.setItem(3, swiftness);

            inv.setItem(4, Turtle);
            inv.setItem(5, waterBreaking);
            inv.setItem(11, FireRes);
            inv.setItem(12, NightVision);
            inv.setItem(13, Luck);
            inv.setItem(14, slowFalling);
            inv.setItem(15, healing);
            inv.setItem(21, leaping);
            inv.setItem(22, strength);
            inv.setItem(23, regen);

            plugin.debug("Opening main menu for " + player.getName());
            player.openInventory(inv);
            potionMenu.put(player.getUniqueId(), inv);
            plugin.debug("Opened main menu for " + player.getName());


        } catch (Exception e) {
            plugin.getLogger().severe("Failed to open main menu for " + player.getName());
            throw new RuntimeException(e);
        }
    }


    public void handlePotionToggleGUIClick(Player player, ItemStack clicked) {
        if (clicked == null || !clicked.hasItemMeta()) return;

        ItemMeta meta = clicked.getItemMeta();
        if (!meta.hasDisplayName()) return;

        String name = ChatColor.stripColor(meta.getDisplayName());

        switch (name.toLowerCase()) {
            case "swiftness":
                plugin.debug("Clicked on Swiftness");
                togglePotion(player, PotionEffectType.SPEED, 1);
                break;

            case "turtle":
                plugin.debug("Clicked on Turtle Master");
                togglePotion(player, PotionEffectType.RESISTANCE, 3);
                togglePotion(player, PotionEffectType.SLOWNESS, 2);
                break;

            case "water breathing":
                plugin.debug("Clicked on Water Breathing");
                togglePotion(player, PotionEffectType.WATER_BREATHING, 0);
                break;

            case "fire resistance":
                plugin.debug("Clicked on Fire Resistance");
                togglePotion(player, PotionEffectType.FIRE_RESISTANCE, 0);
                break;

            case "night vision":
                plugin.debug("Clicked on Night Vision");
                togglePotion(player, PotionEffectType.NIGHT_VISION, 0);
                break;

            case "luck":
                plugin.debug("Clicked on Luck");
                togglePotion(player, PotionEffectType.LUCK, 0);
                break;

            case "slow falling":
                plugin.debug("Clicked on Slow Falling");
                togglePotion(player, PotionEffectType.SLOW_FALLING, 0);
                break;

            case "healing":
                plugin.debug("Clicked on Healing");
                togglePotion(player, PotionEffectType.HEALTH_BOOST, 1);
                break;

            case "leaping":
                plugin.debug("Clicked on Leaping");
                togglePotion(player, PotionEffectType.JUMP_BOOST, 1);
                break;

            case "strength":
                plugin.debug("Clicked on Strength");
                togglePotion(player, PotionEffectType.STRENGTH, 1);
                break;

            case "regeneration":
                plugin.debug("Clicked on Regeneration");
                togglePotion(player, PotionEffectType.REGENERATION, 1);
                break;

            default:
                plugin.debug("Clicked on an unknown potion: " + name);
                break;
        }

    }

    private void togglePotion(Player player, PotionEffectType type, int amplifier) {
        if (isPotionActive(player, type)) {
            player.removePotionEffect(type);
        } else {
            player.addPotionEffect(new PotionEffect(type, Integer.MAX_VALUE, amplifier));
        }
    }



    private boolean isPotionActive(Player player, PotionEffectType effect){
        return player.hasPotionEffect(effect);
    }

    public void cleanup(Player player){
        try {
            plugin.debug("Cleaning up for " + player.getName());
            potionMenu.remove(player.getUniqueId());
        }  catch (Exception e) {
            plugin.getLogger().severe("Failed to cleanup for " + player.getName());
            throw new RuntimeException(e);
        }
    }
}
