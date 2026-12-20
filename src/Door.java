/**
 *
 * Represents a door that connects two locations and may be locked.
 */
public class Door extends Furniture {

    /**
     *
     * The two locations connected by this door
     */
    private final Location[] locations = new Location[2];

    /**
     *
     * Creates a door connecting two locations.
     *
     * @param name the name of the door
     * @param description the description of the door
     * @param a the first location connected by the door
     * @param b the second location connected by the door
     * @param key the key required to unlock the door (can be null)
     * @param locked determines whether the door starts locked
     */
    public Door(String name,
                String description,
                Location a,
                Location b,
                Item key,
                boolean locked) {
        super(name, description);

        this.locations[0] = a;
        this.locations[1] = b;

        setLocked(locked);

        if (key != null) {
            setKeys(key);
        }

        // Register in locations
        a.addDoor(this);
        b.addDoor(this);
    }


    public Location[] getLocations() {
        return locations;
    }

    /**
     *
     * Returns the location on the opposite side of the door.
     *
     * @param current the current location
     * @return the other connected location, or null if not connected
     */
    public Location getOtherSide(Location current) {
        if (locations[0] == current) return locations[1];
        if (locations[1] == current) return locations[0];
        return null;
    }


    public boolean isLocked() {
        return super.isLocked();
    }


    public void unlock() {
        setLocked(false);
    }
}