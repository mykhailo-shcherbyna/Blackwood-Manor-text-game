import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * Handles encounters between the player and ghosts.
 */
public class EncounterSystem {

    /**
     *
     * Checks the player's current location for a ghost and triggers an encounter if one exists.
     *
     * @param game the current game instance
     */
    public void checkLocationForGhost(Game game) {
        Player player = game.getPlayer();
        Ghost ghost   = player.getLocation().getGhost();

        if (ghost != null) {
            handleEncounter(game);
        }
    }

    /**
     *
     * Resolves a single ghost attack. The player may block with a weapon, which uses
     * one of its uses: stunning items negate all damage, others reduce it.
     *
     * @param game the current game instance
     */
    public void handleEncounter(Game game) {
        Player player = game.getPlayer();
        Ghost ghost   = player.getLocation().getGhost();

        System.out.println(ghost.getName() + " attacks you. Defend yourself!");

        // 1. Select Equipment
        Item item = chooseBlockingItem(player, game.getScanner());
        int damage = ghost.getDamage();

        // 2. Process Equipment Logic
        if (item != null && !item.isDepleted() && item.isWeapon()) {
            item.incrementUses();

            if (item.isStunning()) {
                damage = 0;
                System.out.println("You used " + item.getName() + ". The ghost is stunned!");
            } else {
                damage = Math.max(0, damage - item.getGhostDamageReduction());
                System.out.println("You blocked with " + item.getName() + ".");
            }

            if (item.isDepleted()) {
                player.removeItem(item);
                System.out.println("Your " + item.getName() + " broke!");
                item = null;
            }
        }

        // 3. Apply Damage
        player.takeDamage(damage);
        System.out.println("You took " + damage + " damage. HP: " + player.getHealth());

        if (player.isDead()) {
            game.handlePlayerDeath();
        }
    }

    /**
     *
     * Allows the player to choose an item to block a ghost attack.
     *
     * @param player the player selecting the blocking item
     * @param scanner the scanner used for player input
     * @return the selected blocking item, or null if none is chosen
     */
    private Item chooseBlockingItem(Player player, Scanner scanner) {
        ArrayList<Item> weapons = new ArrayList<>();
        for (Item i : player.getInventory()) {
            if (i.isWeapon() && !i.isDepleted()) {
                weapons.add(i);
            }
        }

        if (weapons.isEmpty()) {
            System.out.println("No weapons available to block.");
            return null;
        }

        System.out.println("Available to block:");
        for (Item w : weapons) {
            System.out.println(" * " + w.getName());
        }

        while (true) {
            System.out.print("Type item name to block (or Enter to take hit): ");
            String input = scanner.nextLine().trim();

            // Allow skipping
            if (input.isEmpty()) return null;

            // Check if item exists
            Item found = findItemByName(weapons, input);

            if (found != null) {
                return found; // Successfully found
            }

            // If we get here, the user made a typo. Loop triggers again.
            System.out.println("Item not found in available weapons. Try again.");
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