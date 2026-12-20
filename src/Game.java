import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Main class for running the text-based adventure game.
 * Handles the game loop, player input, and delegates actions to various systems.
 */
public class Game {

    /** Scanner for reading player input from the console. */
    private final Scanner scanner = new Scanner(System.in);

    /** The game world containing locations, items, and the player. */
    private final World world = new World();

    /** Flag indicating whether the game loop is currently running. */
    private boolean running = false;

    /** System responsible for handling player movement between locations. */
    private final MovementSystem movementSystem = new MovementSystem();

    /** System responsible for describing locations and executing location-specific scripts. */
    private final LocationSystem locationSystem = new LocationSystem();

    /** System responsible for inspecting furniture and interacting with objects. */
    private final FurnitureSystem furnitureSystem = new FurnitureSystem();

    /** System responsible for handling encounters with ghosts. */
    private final EncounterSystem encounterSystem = new EncounterSystem();

    /** System responsible for managing player health and healing items. */
    private final HealingSystem healingSystem = new HealingSystem();

    /** System responsible for managing player inventory. */
    private final InventorySystem inventorySystem = new InventorySystem();

    /** System responsible for using consumable items. */
    private final ConsumableSystem consumableSystem = new ConsumableSystem();

    public Game() {}

    /**
     * Starts the main game loop, initializes the player, and processes commands.
     * Each turn describes the current location, runs its one-time script (if any),
     * then reads one command. The loop ends on death, on victory, or when input is closed.
     */
    public void run() {
        running = true;
        Player player = world.getPlayer();

        try {
            player.setName(getPlayerName());
            System.out.println("Welcome to Blackwood Manor, " + player.getName() + "!");

            while (running && !player.isDead()) {
                locationSystem.describe(this);
                locationSystem.executeScript(this);

                // A location script (e.g. the balcony ending or a ghost attack) may have ended the game.
                if (!running || player.isDead()) break;

                System.out.print("> ");
                String command = scanner.nextLine().trim();
                handleCommand(command);
            }
        } catch (NoSuchElementException e) {
            // Input stream was closed (Ctrl+D / end of piped input).
            System.out.println();
        }

        System.out.println("Exiting game...");
    }

    /**
     * Handles the player's death, ends the game if the player is dead.
     */
    public void handlePlayerDeath() {
        Player player = world.getPlayer();
        if (player.isDead()) {
            System.out.println("You died. Game over.");
            running = false;
        }
    }

    /**
     * Handles the player's victory and ends the game.
     */
    public void handlePlayerWin() {
        System.out.println("You escaped Blackwood Manor.");
        System.out.println("You won!");
        running = false;
    }

    /**
     * Processes a player command and delegates to the appropriate system.
     *
     * @param command the player's input command
     */
    private void handleCommand(String command) {
        String normalizedCommand = command.trim().toLowerCase();

        switch (normalizedCommand) {
            case "move":
            case "go":
                movementSystem.movePlayer(this);
                break;

            case "look around":
                locationSystem.lookAround(this);
                break;

            case "take item":
                locationSystem.takeItem(this);
                break;

            case "drop item":
                locationSystem.dropItem(this);
                break;

            case "inspect item":
                inventorySystem.inspectItem(this);
                break;

            case "inspect":
                furnitureSystem.inspect(this);
                break;

            case "health":
            case "hp":
                healingSystem.checkHealth(this);
                break;

            case "heal":
                healingSystem.useHealingItem(this);
                break;

            case "check inventory":
                inventorySystem.checkInventory(this);
                break;

            case "consume":
                consumableSystem.useConsumableItem(this);
                break;
            // Developer cheat, disabled for release (see teleport() below).
            // The report's user manual still lists it as available.
            /*
            case "teleport":
                teleport();
                break;
            */
            case "help":
                System.out.println("Available commands:");
                System.out.println("--------------------------------");
                System.out.println("move / go           - Move the player to another location.");
                System.out.println("look around         - Observe your current surroundings.");
                System.out.println("take item           - Pick up an item from the location.");
                System.out.println("drop item           - Drop an item from your inventory.");
                System.out.println("inspect             - Inspect furniture (open drawers, etc).");
                System.out.println("inspect item        - Read details about an item in your inventory.");
                System.out.println("health / hp         - Check your current health status.");
                System.out.println("heal                - Use a healing item to restore health.");
                System.out.println("check inventory     - Display all items in your inventory.");
                System.out.println("consume             - Use a consumable item.");
                System.out.println("help                - Show this help menu.");
                break;

            default:
                System.out.println("Unknown command. Type 'help' to see available commands.");
                break;
        }
    }

    public Scanner getScanner() {
        return scanner;
    }

    public Player getPlayer() {
        return world.getPlayer();
    }

    /**
     * Prompts the player to enter a name and returns it.
     *
     * @return the entered player name
     */
    private String getPlayerName() {
        System.out.println("Enter your character's name:");
        String name = "";
        do {
            name = scanner.nextLine().trim();
        } while (name.isEmpty());
        return name;
    }

    /**
     * Teleports the player to a specified location if it exists in the world.
     * this is a developer cheat method for testing
     */
    /*public void teleport() {
        System.out.println("Enter location to teleport: ");
        String locationName = scanner.nextLine().trim();
        Location location = world.findLocationByName(locationName);
        if (location == null) return;

        Player player = getPlayer();
        player.setLocation(location);
    }*/
}
