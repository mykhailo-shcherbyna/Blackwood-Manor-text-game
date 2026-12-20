import java.util.EnumSet;
import java.util.Set;

/**
 * Represents an item in the game with various properties, uses, and effects.
 */
public final class Item {

    /**
     * Defines the type of properties an item can have.
     */
    public enum Property {
        WEAPON,      // can be used to block ghost attacks
        CONSUMABLE,  // listed by the "consume" command
        ACCESSORY,   // no game effect of its own (keys, keepsakes)
    }

    private final String name;

    private final String description;

    /**
     * The set of properties associated with the item
     */
    private final EnumSet<Property> properties;

    private final int healingAmount;

    private final int ghostDamageReduction;

    private final int illusionProtectionDuration;

    private final int maxUses;

    private int usesMade = 0;

    /**
     * Whether blocking with this item negates all of the attack's damage
     * (the "stun"; the ghost's own stunned flag is not set)
     */
    private final boolean stunning;

    /**
     * Creates a new item.
     *
     * @param name the item's name
     * @param description the item's description
     * @param properties the set of properties this item has
     * @param healingAmount the healing amount provided by the item
     * @param ghostDamageReduction the damage reduction against ghosts
     * @param illusionProtectionDuration the number of illusion protection charges granted when used
     * @param maxUses the maximum number of uses (0 if permanent); healing and blocking share this count
     * @param stunning whether the item stuns ghosts when used
     */
    public Item(String name,
                String description,
                Set<Property> properties,
                int healingAmount,
                int ghostDamageReduction,
                int illusionProtectionDuration,
                int maxUses,
                boolean stunning) {
        this.name = name;
        this.description = description;

        if (properties == null || properties.isEmpty()) {
            this.properties = EnumSet.noneOf(Property.class);
        } else {
            this.properties = EnumSet.copyOf(properties);
        }

        this.healingAmount = healingAmount;
        this.ghostDamageReduction = ghostDamageReduction;
        this.illusionProtectionDuration = illusionProtectionDuration;
        this.maxUses = maxUses;
        this.stunning = stunning;
    }

    /**
     * Checks if the item stuns ghosts.
     *
     * @return true if the item is stunning, false otherwise
     */
    public boolean isStunning() {
        return stunning;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Returns a copy of the item's properties.
     *
     * @return the properties of the item
     */
    public EnumSet<Property> getProperties() {
        return EnumSet.copyOf(properties);
    }

    public int getHealingAmount() {
        return healingAmount;
    }

    public int getGhostDamageReduction() {
        return ghostDamageReduction;
    }

    public int getIllusionProtectionDuration() {
        return illusionProtectionDuration;
    }

    public int getMaxUses() {
        return maxUses;
    }

    public int getUsesMade() {
        return usesMade;
    }

    /**
     * Increments the number of uses made by the item.
     */
    public void incrementUses() {
        usesMade++;
    }

    public boolean isDepleted() {
        return maxUses > 0 && usesMade >= maxUses;
    }

    /**
     * Checks whether the item is permanent (unlimited uses).
     *
     * @return true if the item is permanent, false otherwise
     */
    public boolean isPermanent() {
        return maxUses == 0;
    }

    /**
     * Checks whether the item is a healing item.
     *
     * @return true if the item heals, false otherwise
     */
    public boolean isHealing() {
        return healingAmount > 0;
    }

    /**
     * Checks whether the item is a weapon.
     *
     * @return true if the item has the WEAPON property
     */
    public boolean isWeapon() {
        return properties.contains(Property.WEAPON);
    }

    /**
     * Checks whether the item is consumable.
     *
     * @return true if the item has the CONSUMABLE property
     */
    public boolean isConsumable() {
        return properties.contains(Property.CONSUMABLE);
    }

    /**
     * Checks whether the item is an accessory.
     *
     * @return true if the item has the ACCESSORY property
     */
    public boolean isAccessory() {
        return properties.contains(Property.ACCESSORY);
    }
}