import java.util.ArrayList;

/**
 *
 * Represents a piece of furniture that can store items, be locked,
 * and optionally contain an illusion.
 */
public class Furniture {

    private final String name;

    private final String description;

    /**
     *
     * The items contained within the furniture
     */
    private final ArrayList<Item> items = new ArrayList<>();

    /**
     *
     * The keys that can unlock this furniture
     */
    private final ArrayList<Item> keys  = new ArrayList<>();

    private boolean locked = false;


    private Ghost illusion = null;

    /**
     *
     * Creates a new piece of furniture.
     *
     * @param name the name of the furniture
     * @param description the description of the furniture
     */
    public Furniture(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public boolean hasItems() {
        return !items.isEmpty();
    }

    public boolean hasIllusion() {
        return illusion != null;
    }

    public void setIllusion(Ghost illusion) {
        this.illusion = illusion;
    }

    public Ghost getIllusion() {
        return illusion;
    }

    public boolean isLocked() {
        return locked;
    }

    /**
     *
     * Sets the locked state of the furniture.
     *
     * @param locked true to lock the furniture, false to unlock it
     */
    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public void unlock() {
        locked = false;
    }

    /**
     *
     * Sets the keys required to unlock this furniture.
     *
     * @param newKeys the keys that can unlock the furniture
     */
    public void setKeys(Item... newKeys) {
        this.keys.clear();
        for (Item key : newKeys) {
            if (key != null) {
                this.keys.add(key);
            }
        }
    }

    /**
     *
     * Returns the keys associated with this furniture.
     *
     * @return a list of keys
     */
    public ArrayList<Item> getKeys() {
        return keys;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        if (item != null && !items.contains(item)) {
            items.add(item);
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}