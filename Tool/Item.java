package Tool;
/**
 * Represents an item that can be equipped by champions to provide stat boosts, multiplier modifiers, or special effects.
 * Items enhance champion abilities in battles, such as increasing attack power or altering advantage calculations.
 */
public class Item {
    /** The name of the item. */
    String name;
    /** Unique identifier for the item. */
    int id;
    /** Quantity of this item (for stacking or multiple uses). */
    int quantity;
    /** Boost to attack damage when equipped. */
    int attackBoost;
    /** Boost to defense when equipped. */
    int defenseBoost;
    /** Additive modifier to the advantage multiplier (e.g., +0.2 for a 20% boost). */
    double multiplierModifier;
    /** Special effect string for unique abilities (e.g., "toolkit_shift:techno" to temporarily change toolkit). */
    public String specialEffect;

    /**
     * Default constructor for basic items without effects.
     * @param name The item's name.
     * @param id Unique item ID.
     * @param quantity Quantity of the item.
     */
    public Item(String name, int id, int quantity) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.attackBoost = 0;
        this.defenseBoost = 0;
        this.multiplierModifier = 0.0;
        this.specialEffect = null;
    }

    /**
     * Constructor for items with stat boosts, modifiers, and special effects.
     * @param name The item's name.
     * @param id Unique item ID.
     * @param quantity Quantity of the item.
     * @param attackBoost Boost to attack damage.
     * @param defenseBoost Boost to defense.
     * @param multiplierModifier Additive modifier to advantage multiplier.
     * @param specialEffect String describing special effects (e.g., "toolkit_shift:techno").
     */
    public Item(String name, int id, int quantity, int attackBoost, int defenseBoost, double multiplierModifier, String specialEffect) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.attackBoost = attackBoost;
        this.defenseBoost = defenseBoost;
        this.multiplierModifier = multiplierModifier;
        this.specialEffect = specialEffect;
    }
}
