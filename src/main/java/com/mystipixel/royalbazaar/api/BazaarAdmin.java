package com.mystipixel.royalbazaar.api;

import org.bukkit.command.CommandSender;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code /bazaar admin} tools for another plugin's menus, registered with Bukkit's
 * {@code ServicesManager} once the Bazaar is ready. Only JDK and Bukkit types cross it. Each action checks
 * {@code royalbazaar.admin}, then answers the sender with the same messages as the command. Call it from
 * the main thread; futures complete on it.
 */
public interface BazaarAdmin {

    /** A category in its configured order. {@code name} keeps its {@code &} colour codes. */
    record Category(String id, String name, ItemStack icon) {
    }

    /**
     * One listed item as this server last read it. {@code name} is the configured display name with its
     * {@code &} codes, empty to use the item's own name; {@code icon} is null when the item can't be built.
     * {@code price} is the mid, {@code buy} and {@code sell} what players pay and get for one; {@code buys}
     * and {@code sells} say whether players may trade that side at all.
     */
    record Listing(String id, String category, String name, ItemStack icon, double base, double price,
                   double buy, double sell, double floor, double ceiling, boolean buys, boolean sells,
                   boolean frozen) {
    }

    List<Category> categories();

    /** Every listed item, category by category in configured order. */
    List<Listing> listings();

    /** The item with this exact id, or null when it is no longer listed. */
    Listing listing(String id);

    /** Whether the item's name, id or a translated name contains {@code query}, ignoring case and accents. */
    boolean matches(String id, String query);

    /** An amount as the Bazaar's own menus write it. */
    String format(double amount);

    /**
     * Sets the item's mid on every server, held between its floor and ceiling. False when refused (no
     * permission, unknown item, not a positive number) or when its price isn't stored yet.
     */
    CompletableFuture<Boolean> setPrice(CommandSender sender, String id, double price);

    /** Puts the item back to its starting price. */
    CompletableFuture<Boolean> resetPrice(CommandSender sender, String id);

    /** Frozen: trades refused and price held on every server until unfrozen. */
    CompletableFuture<Boolean> setFrozen(CommandSender sender, String id, boolean frozen);

    /** Reloads config, categories and menus, like {@code /bazaar reload}. False without permission. */
    boolean reload(CommandSender sender);
}
