import java.util.ArrayList;
import java.util.Scanner;

/**
 * Handles player interactions with locations, including observing surroundings,
 * picking up or dropping items, and executing location scripts.
 */
public class LocationSystem {

    /**
     * Executes the custom script for the player's current location, if any.
     * Scripts are one-shot: the script is cleared after this call, so a location's
     * event (e.g. a ghost attack) only happens on the first visit.
     *
     * @param game the current game instance
     */
    public void executeScript(Game game) {
        Player player          = game.getPlayer();
        Location location      = player.getLocation();
        Location.Script script = location.getScript();

        if (script != null) {
            script.execute(game);
        }
        location.setScript(null);
    }

    /**
     * Prints the title and description of the player's current location.
     *
     * @param game the current game instance
     */
    public void describe(Game game) {
        Player player = game.getPlayer();
        Location current = player.getLocation();

        System.out.println("== " + current.getTitle() + " ==");
        System.out.println(current.getDescription());
    }

    /**
     * Shows all visible items, furniture, and doors at the player's current location.
     *
     * @param game the current game instance
     */
    public void lookAround(Game game) {
        Player player    = game.getPlayer();
        Location current = player.getLocation();

        showItems(current);
        showFurniture(current);
        showDoors(current);
    }

    public void takeItem(Game game) {
        Player player         = game.getPlayer();
        Location current      = player.getLocation();
        ArrayList<Item> items = current.getItems();
        Scanner scanner       = game.getScanner();

        if (items.isEmpty()) {
            System.out.println("There is nothing here to take.");
            return;
        }

        System.out.println("What do you want to take?");
        for (Item item : items) {
            System.out.println(" * " + item.getName());
        }

        System.out.print("Enter item name (or empty to cancel): ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("You decide not to take anything.");
            return;
        }

        Item chosen = findItemByName(items, input);
        if (chosen == null) {
            System.out.println("There is no item with that name here.");
            return;
        }

        current.removeItem(chosen); // when you take an item it should be removed from the location
        player.addItem(chosen);

        System.out.println("You took the " + chosen.getName() + ".");
    }

    /**
     * Allows the player to drop an item from their inventory at the current location.
     *
     * @param game the current game instance
     */
    public void dropItem(Game game) {
        Player player            = game.getPlayer();
        Location currentLocation = player.getLocation();
        Scanner scanner          = game.getScanner();

        ArrayList<Item> carriedItems = player.getInventory();

        if (carriedItems.isEmpty()) {
            System.out.println("You are not carrying anything.");
            return;
        }

        System.out.println("What do you want to drop?");
        for (Item item : carriedItems) {
            System.out.println(" * " + item.getName());
        }

        System.out.print("Enter item name (or empty to cancel): ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("You decide not to drop anything.");
            return;
        }

        Item chosen = findItemByName(carriedItems, input);
        if (chosen == null) {
            System.out.println("You don't have an item with that name.");
            return;
        }

        player.removeItem(chosen);
        currentLocation.addItem(chosen); // when you drop an item it should be added to the location

        System.out.println("You dropped the " + chosen.getName() + " on the floor.");
    }

    private Item findItemByName(ArrayList<Item> items, String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Displays the items present at a location.
     *
     * @param location the location to inspect
     */
    private void showItems(Location location) {
        ArrayList<Item> items = location.getItems();
        if (items.isEmpty()) {
            System.out.println("There are no items here.");
            return;
        }

        System.out.println("Items here:");
        for (Item item : items) {
            System.out.println(" + " + item.getName());
        }
    }

    /**
     * Displays the furniture present at a location.
     *
     * @param location the location to inspect
     */
    private void showFurniture(Location location) {
        ArrayList<Furniture> furniture = location.getFurniture();
        if (furniture.isEmpty()) {
            System.out.println("There is no furniture here.");
            return;
        }
        System.out.println("Furniture here:");
        for (Furniture f : furniture) {
            System.out.println(" + " + f.getName());
        }
    }

    /**
     * Displays the doors (exits) available from a location.
     *
     * @param location the location to inspect
     */
    private void showDoors(Location location) {
        ArrayList<Door> doors = location.getDoors();
        if (doors.isEmpty()) {
            System.out.println("There are no exits from here.");
            return;
        }

        System.out.println("Available doors:");
        for (Door door : doors) {
            String status = door.isLocked() ? " (locked)" : "";
            System.out.println(" * " + door.getName() + status);
        }
    }
}