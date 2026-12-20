import java.util.ArrayList;
import java.util.Scanner;

/**
 * The system to handle consuming a consumable
 */
public class ConsumableSystem {

    /**
     * Lets the player choose a consumable item from their inventory and uses it.
     *
     * @param game the current game instance
     */
    public void useConsumableItem(Game game) {
        Player player   = game.getPlayer();
        Scanner scanner = game.getScanner();

        // Collect all usable consumable items
        ArrayList<Item> consumableItems = new ArrayList<>();

        for (Item item : player.getInventory()) {
            if (item == null) continue;
            if (item.isDepleted()) continue;

            if (item.isConsumable()) {
                consumableItems.add(item);
            }
        }

        if (consumableItems.isEmpty()) {
            System.out.println("You have no consumable items.");
            return;
        }

        System.out.println("You can use these consumable items:");
        for (Item item : consumableItems) {
            System.out.println(
                " * " + item.getName() + " (heals " + item.getHealingAmount() + " HP)" + " (shields " + item.getIllusionProtectionDuration()+")"
            );
        }

        while (true) {
            System.out.print("Enter item name (or empty to cancel): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return;
            }

            Item chosen = findItemByName(consumableItems, input);

            if (chosen != null) {
                applyConsumableItem(player, chosen);
                return;
            }

            System.out.println("You don't have that consumable item. Try again.");
        }
    }

    /**
     * Applies the effects of a consumable item: healing, illusion protection,
     * and one use; the item is removed once depleted.
     *
     * @param player the player using the item
     * @param item   the consumable item to apply
     */
    private void applyConsumableItem(Player player, Item item) {
        if (item.isDepleted() || !item.isConsumable()) {
            System.out.println("You can not consume this item.");
            return;
        }

        int heal = item.getHealingAmount();
        int before = player.getHealth();
        player.heal(heal);
        int after = player.getHealth();
        int restored = after - before;

        if (restored <= 0) {
            System.out.println("Your HP is " + player.getHealth());
        } else {
            System.out.println("You use " + item.getName() + " and restore " + restored + " HP.");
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



