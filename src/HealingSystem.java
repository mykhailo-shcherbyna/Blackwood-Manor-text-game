import java.util.ArrayList;
import java.util.Scanner;

/**
 * System responsible for managing the player's health and healing items.
 * Allows checking health, using healing items, and applying their effects.
 */
public class HealingSystem {

    /**
     * Displays the player's current health and any active effects.
     *
     * @param game the current game instance
     */
    public void checkHealth(Game game) {
        Player player = game.getPlayer();
        System.out.println("== Status ==");
        System.out.println("Health: " + player.getHealth() + " HP");

        // Show if player has mental protection active
        if (player.hasIllusionProtection()) {
            System.out.println("Effect: Mind Protected (Illusion damage reduced)");
        }
    }

    /**
     * Allows the player to use a healing item from their inventory.
     * Lists available healing items and applies the chosen one.
     *
     * @param game the current game instance
     */
    public void useHealingItem(Game game) {
        Player player = game.getPlayer();
        Scanner scanner = game.getScanner();

        // Collect all usable healing items
        ArrayList<Item> healingItems = new ArrayList<>();
        for (Item item : player.getInventory()) {
            if (item == null || item.isDepleted()) continue;
            if (item.isHealing()) {
                healingItems.add(item);
            }
        }

        if (healingItems.isEmpty()) {
            System.out.println("You have no usable healing items.");
            return;
        }

        System.out.println("You can use these healing items:");
        for (Item item : healingItems) {
            System.out.println(" * " + item.getName() + " (heals " + item.getHealingAmount() + " HP)");
        }

        while (true) {
            System.out.print("Enter item name (or empty to cancel): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) return;

            Item chosen = findItemByName(healingItems, input);

            if (chosen != null) {
                applyHealingItem(player, chosen);
                return;
            }

            System.out.println("You don't have that healing item. Try again.");
        }
    }

    /**
     * Applies the effects of a healing item to the player.
     * Heals HP, adds illusion protection if applicable, and decrements item uses.
     *
     * @param player the player using the item
     * @param item   the healing item to apply
     */
    private void applyHealingItem(Player player, Item item) {
        if (!item.isHealing() || item.isDepleted()) {
            System.out.println("This item doesn't heal you.");
            return;
        }

        int heal = item.getHealingAmount();

        int before = player.getHealth();
        player.heal(heal);
        int after = player.getHealth();

        int restored = after - before;
        if (restored <= 0) {
            System.out.println("You are already at full health.");
        } else {
            System.out.println("You use " + item.getName() + " and restore " + restored + " HP.");
            System.out.println("You are at " + player.getHealth() + " HP");
        }

        // If this item gives illusion protection (e.g. pill)
        if (item.getIllusionProtectionDuration() > 0) {
            player.addIllusionProtection(item.getIllusionProtectionDuration());
            System.out.println("Your mind feels sharper. Illusions will be weaker for a while.");
        }

        // Consume a use
        item.incrementUses();

        // If it's depleted and not permanent, remove it
        if (item.isDepleted() && !item.isPermanent()) {
            player.removeItem(item);
            System.out.println(item.getName() + " is used up.");
            item = null;
        }
    }

    private Item findItemByName(ArrayList<Item> items, String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }
}