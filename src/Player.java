import java.util.ArrayList;

/**
 * Represents the player in the game, storing health, inventory, location, and illusion protection.
 */
public class Player {

    private String name = "player";
    private final ArrayList<Item> inventory = new ArrayList<>();
    private final int maxHealth = 20;
    private int health = maxHealth;
    private Location location = null;
    private int illusionProtection = 0;

    /**
     * Creates a new player with default values.
     */
    public Player() {}

    public void setName(String name) {
        this.name = name;
    }

    public void reduceIllusionProtection() {
        illusionProtection = Math.max(0, illusionProtection - 1);
    }

    public boolean hasIllusionProtection() {
        return illusionProtection > 0;
    }

    /**
     * Adds illusion protection charges. One charge is spent each time an illusion
     * is blocked (see FurnitureSystem); charges do not expire over time.
     *
     * @param turns number of charges to add (ignored if not positive)
     */
    public void addIllusionProtection(int turns) {
        if (turns <= 0) return;
        illusionProtection += turns;
    }

    public boolean hasItems() {
        return !inventory.isEmpty();
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public int getIllusionProtection() {
        return illusionProtection;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public int getHealth() {
        return health;
    }

    /**
     * Checks if the player is dead.
     *
     * @return true if health is 0 or less
     */
    public boolean isDead() {
        return health <= 0;
    }

    public void heal(int value) {
        health = Math.min(maxHealth, health + value);
    }

    public void takeDamage(int value) {
        health = Math.max(0, health - value);
    }

    public void addItem(Item item) {
        if (item == null) return;
        if (inventory.contains(item)) return;
        inventory.add(item);
    }

    public void removeItem(Item item) {
        if (item == null) return;
        inventory.remove(item);
    }
}