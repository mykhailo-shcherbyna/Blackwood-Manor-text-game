import java.util.ArrayList;

/**
 * System responsible for managing the player's inventory.
 * Provides methods to check inventory contents and inspect items.
 */
public class InventorySystem {

	/**
	 * Displays all items currently in the player's inventory.
	 *
	 * @param game the current game instance
	 */
	public void checkInventory(Game game) {
		Player player = game.getPlayer();
		ArrayList<Item> items = player.getInventory();

		if (items.isEmpty()) {
			System.out.println("You don't have any items in your inventory.");
			return;
		}

		System.out.println("You have:");
		for (Item item : items) {
			if (item == null) continue;
			System.out.println(" - " + item.getName());
		}
	}

	/**
	 * Allows the player to inspect a specific item in their inventory.
	 * Prints the item's name, description, and remaining uses.
	 *
	 * @param game the current game instance
	 */
	public void inspectItem(Game game) {
		Player player = game.getPlayer();
		ArrayList<Item> items = player.getInventory();

		if (items.isEmpty()) {
			System.out.println("You don't have any items in your inventory.");
			return;
		}

		while (true) {
			System.out.print("Enter item name (or empty to cancel): ");
			String input = game.getScanner().nextLine().trim();

			// Exit if input is empty
			if (input.isEmpty()) {
				break;
			}

			// Find the item by name
			Item item = findItemByName(items, input);

			if (item == null) {
				System.out.println("You don't have an item with that name.");
				continue;
			}

			// Build and print the item description
			StringBuilder sb = new StringBuilder();
			sb.append("== ").append(item.getName()).append(" ==\n");
			sb.append(item.getDescription()).append("\n");

			sb.append("Uses: ");
			if (item.isPermanent()) {
				sb.append("Permanent");
			} else if (item.isDepleted()) {
				sb.append("Depleted");
			} else {
				sb.append(item.getMaxUses() - item.getUsesMade());
			}

			System.out.println(sb.toString());
			System.out.println();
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
