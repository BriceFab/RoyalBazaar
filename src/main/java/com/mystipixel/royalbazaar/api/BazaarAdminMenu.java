package com.mystipixel.royalbazaar.api;

import org.bukkit.entity.Player;

/**
 * A menu another plugin draws for {@code /bazaar admin} without arguments. Register one implementation
 * with Bukkit's {@code ServicesManager}; RoyalBazaar asks it each time an admin runs the command and shows
 * the command's usage when the answer is {@code false}. Build the menu with {@link BazaarAdmin}. Called on
 * the main thread, after the permission check.
 */
public interface BazaarAdminMenu {

    boolean open(Player player);
}
