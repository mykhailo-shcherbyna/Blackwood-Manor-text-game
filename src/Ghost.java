/**
 *
 * Represents a ghost entity in the game, including real ghosts and illusions.
 */
public class Ghost {

    /**
     *
     * Defines the type of ghost.
     */
    public enum Type {
        GHOST,     // the real entity haunting the house
        ILLUSION   // mirror, painting, fridge, hallucinations
    }

    private final String name;

    private final String description;

    private final Type type;

    /**
     *
     * The amount of damage the ghost deals
     */
    private final int damage;

    private boolean stunned;

    /**
     *
     * Creates a new ghost.
     *
     * @param name the name of the ghost
     * @param description the description of the ghost
     * @param type the type of ghost
     * @param damage the damage dealt by the ghost
     */
    public Ghost(String name,
                 String description,
                 Type type,
                 int damage)
    {
        this.name        = name;
        this.description = description;
        this.type        = type;
        this.damage      = damage;
        this.stunned     = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Type getType() {
        return type;
    }

    public int getDamage() {
        return damage;
    }

    /**
     *
     * Checks whether the ghost is stunned.
     *
     * @return true if the ghost is stunned, false otherwise
     */
    public boolean isStunned() {
        return stunned;
    }

    public void setStunned(boolean stunned) {
        this.stunned = stunned;
    }
}