import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * Handles interactions with furniture in a location, including inspecting,
 * unlocking, triggering illusions, and collecting items.
 */
public class FurnitureSystem {

    /**
     *
     * Allows the player to inspect furniture in the current location.
     *
     * @param game the current game instance
     */
    public void inspect(Game game) {
        Player player                  = game.getPlayer();
        Location location              = player.getLocation();
        ArrayList<Furniture> furniture = location.getFurniture();

        if (furniture.isEmpty()) {
            System.out.println("There is nothing here to inspect.");
            return;
        }

        Scanner scanner = game.getScanner();

        System.out.print("Enter furniture name (or empty to cancel): ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("You decide not to inspect anything.");
            return;
        }

        Furniture chosenFurniture = findFurnitureByName(furniture, input);
        if (chosenFurniture == null) {
            System.out.println("There is no furniture with that name here.");
            return;
        }

        if (chosenFurniture.isLocked()) {
            ArrayList<Item> requiredKeys = chosenFurniture.getKeys();

            if (requiredKeys.isEmpty()) {
                System.out.println("The " + chosenFurniture.getName() + " is locked and cannot be unlocked.");
                return;
            }

            if (playerHasKey(player, requiredKeys)) {
                chosenFurniture.unlock();
                System.out.println("You unlock the " + chosenFurniture.getName() + ".");
            } else {
                System.out.println("The " + chosenFurniture.getName() + " is locked. You don't have the right key.");
                return;
            }
        }

        System.out.println("You inspect the " + chosenFurniture.getName() + ".");

        triggerIllusion(chosenFurniture, player);
        if (player.isDead()) {
            game.handlePlayerDeath();
            return;
        }

        ArrayList<Item> items = chosenFurniture.getItems();

        if (items.isEmpty()) {
            System.out.println(chosenFurniture.getName() + " is empty.");
            return;
        }

        System.out.println("Inside " + chosenFurniture.getName() + " you see:");
        for (Item item : items) {
            System.out.println(" - " + item.getName());
        }

        while (true) {
            items = chosenFurniture.getItems();

            if (items.isEmpty()) {
                System.out.println("There is nothing left inside " + chosenFurniture.getName() + ".");
                return;
            }

            System.out.print("Enter item name to take (or empty to stop): ");

            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("You stop searching " + chosenFurniture.getName() + ".");
                return;
            }

            Item chosenItem = findItemByName(items, input);
            if (chosenItem == null) {
                System.out.println("No item with that name inside.");
                continue;
            }

            chosenFurniture.removeItem(chosenItem);
            player.addItem(chosenItem);

            System.out.println("You took the " + chosenItem.getName() + ".");
        }
    }

    /**
     *
     * Triggers an illusion associated with a piece of furniture.
     * If the player has illusion protection, one charge is spent and no damage is dealt.
     * Either way the illusion is removed, so it only fires once.
     *
     * @param furniture the furniture containing the illusion
     * @param player the player affected by the illusion
     */
    private void triggerIllusion(Furniture furniture, Player player) {
        Ghost illusion = furniture.getIllusion();
        if (illusion == null) return;

        if (player.hasIllusionProtection()) {
            System.out.println(
                    "A crushing vision rises from " + furniture.getName() + ", but your mind feels distant and protected."
            );
            player.reduceIllusionProtection();
            furniture.setIllusion(null);
            return;
        }

        System.out.println(
                "A horrific vision bursts from " + furniture.getName() + ", tearing into your mind!"
        );

        player.takeDamage(illusion.getDamage());
        furniture.setIllusion(null);  // Illusion triggers once

        System.out.println("The illusion deals " + illusion.getDamage() + " damage.");
        System.out.println("Your remaining health: " + player.getHealth());
    }

    /**
     *
     * Checks whether the player has at least one required key.
     *
     * @param player the player to check
     * @param requiredKeys the list of keys required to unlock furniture
     * @return true if the player has a required key, false otherwise
     */
    // Keys are matched by object identity. The crowbar counts as a key only where it is
    // listed in setKeys (currently just the attic box, see World).
    private boolean playerHasKey(Player player, ArrayList<Item> requiredKeys) {
        if (requiredKeys == null) return false;

        ArrayList<Item> items = player.getInventory();
        for (Item item : items) {
            if (requiredKeys.contains(item)) return true;
        }
        return false;
    }

    private Item findItemByName(ArrayList<Item> items, String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    private Furniture findFurnitureByName(ArrayList<Furniture> furniture, String name) {
        for (Furniture f : furniture) {
            if (f.getName().equalsIgnoreCase(name)) {
                return f;
            }
        }
        return null;
    }
}