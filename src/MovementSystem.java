import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * Handles player movement between locations through doors.
 */
public class MovementSystem {

    /**
     *
     * Moves the player through a chosen door from the current location.
     * Checks if the door exists, if it is locked, and whether the player has the required key.
     *
     * @param game the current game instance
     */
    public void movePlayer(Game game) {
        Player player            = game.getPlayer();
        Location currentLocation = player.getLocation();
        ArrayList<Door> doors    = currentLocation.getDoors();

        if (doors.isEmpty()) {
            System.out.println("There are no exits from here.");
            return;
        }

        Scanner scanner = game.getScanner();

        System.out.print("Enter door name to go through (or empty to stay): ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) return;

        Door chosenDoor = findDoorByName(doors, input);
        if (chosenDoor == null) {
            System.out.println("There is no door with that name here.");
            return;
        }

        if (chosenDoor.isLocked()) {
            ArrayList<Item> requiredKeys = chosenDoor.getKeys();

            if (requiredKeys.isEmpty()) {
                System.out.println("The " + chosenDoor.getName() + " is locked and cannot be unlocked.");
                return;
            }

            if (playerHasKey(player, requiredKeys)) {
                chosenDoor.unlock();
                System.out.println("You unlock the " + chosenDoor.getName() + ".");
            } else {
                System.out.println("The " + chosenDoor.getName() + " is locked. You don't have the right key.");
                return;
            }
        }

        Location nextLocation = chosenDoor.getOtherSide(currentLocation);
        if (nextLocation == null) {
            System.out.println("Something is wrong with this door. You cannot go through.");
            return;
        }

        player.setLocation(nextLocation);
        System.out.println("You go through the " + chosenDoor.getName() + " and enter " + nextLocation.getTitle() + ".");
    }

    private Door findDoorByName(ArrayList<Door> doors, String name) {
        for (Door door : doors) {
            if (door.getName().equalsIgnoreCase(name)) {
                return door;
            }
        }
        return null;
    }

    /**
     *
     * Checks if the player has any of the required keys for a door.
     *
     * @param player the player
     * @param requiredKeys the list of keys that can unlock the door
     * @return true if the player has at least one of the required keys
     */
    private boolean playerHasKey(Player player, ArrayList<Item> requiredKeys) {
        if (requiredKeys == null) return false;

        ArrayList<Item> items = player.getInventory();
        for (Item item : items) {
            if (requiredKeys.contains(item)) return true;
        }
        return false;
    }
}