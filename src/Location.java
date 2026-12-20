import java.util.ArrayList;

/**
 *
 * Represents a location in the game world, containing doors, items, furniture, and ghosts.
 */
public class Location {

    /**
     *
     * a custom script for the location, which can be executed during gameplay.
     */
    public interface Script {
        /**
         *
         * Executes the custom logic for this location.
         *
         * @param game the current game instance
         */
        void execute(Game game);
    }

    /**
     *
     * The custom script associated with this location (can be null)
     */
    private Script script = null;

    private final String title;

    private final String description;

    private final ArrayList<Door> doors = new ArrayList<>();

    private final ArrayList<Item> items = new ArrayList<>();

    private final ArrayList<Furniture> furniture = new ArrayList<>();

    /**
     *
     * The ghost present at this location (can be null)
     */
    private Ghost ghost = null;

    /**
     *
     * Creates a new location.
     *
     * @param title the title of the location
     * @param description the description of the location
     */
    public Location(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public boolean hasItems() {
        return !items.isEmpty();
    }

    public boolean hasGhost() {
        return ghost != null;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Door> getDoors() {
        return doors;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        if (item != null && !items.contains(item)) items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public ArrayList<Furniture> getFurniture() {
        return furniture;
    }

    public void addFurniture(Furniture f) {
        if (f != null && !furniture.contains(f)) {
            furniture.add(f);
        }
    }

    public void addDoor(Door door) {
        if (door != null && !doors.contains(door)) doors.add(door);
    }

    public void removeDoor(Door door) {
        doors.remove(door);
    }

    public Ghost getGhost() {
        return ghost;
    }

    public void setGhost(Ghost ghost) {
        this.ghost = ghost;
    }

    /**
     *
     * Sets the custom script for this location.
     *
     * @param script the script to assign
     */
    public void setScript(Script script) {
        this.script = script;
    }

    public Script getScript() {
        return script;
    }

    @Override
    public String toString() {
        return title + "\n" + description;
    }
}