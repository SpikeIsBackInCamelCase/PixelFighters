/**
 * Manages a collection of items for a champion, allowing addition, equipping, and unequipping.
 * Inventories have a fixed size and support basic item management operations.
 */
public class Inventory {
    /** The name of the inventory (e.g., associated champion's name). */
    String name;
    /** Unique identifier for the inventory. */
    int id;
    /** Maximum number of items the inventory can hold. */
    int quantity;
    /** Array of items stored in the inventory. */
    Item[] items;

    /**
     * Constructor to create an inventory with a specified capacity.
     * @param name The inventory's name.
     * @param id Unique inventory ID.
     * @param quantity Maximum number of items.
     */
    public Inventory(String name, int id, int quantity) {
        this.name = name;
        this.id = id;
        this.quantity = quantity;
        this.items = new Item[quantity];  // Initialize array
    }

    /**
     * Retrieves an item from the inventory for equipping (does not remove it).
     * @param index The index of the item in the inventory.
     * @return The item at the specified index, or null if invalid/out of bounds.
     */
    public Item equipItem(int index) {
        if (index >= 0 && index < items.length && items[index] != null) {
            return items[index];
        }
        return null;
    }

    /**
     * Removes an item from the inventory (unequips it).
     * @param index The index of the item to remove.
     */
    public void unequipItem(int index) {
        if (index >= 0 && index < items.length) {
            items[index] = null;
        }
    }

    /**
     * Adds an item to the first available slot in the inventory.
     * @param item The item to add.
     * @return true if added successfully, false if inventory is full.
     */
    public boolean addItem(Item item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                return true;
            }
        }
        return false;  // Inventory full
    }
}
