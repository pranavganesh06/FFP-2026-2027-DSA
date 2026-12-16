import java.util.ArrayList;

/**
 * Represents the player and manages their statistics,
 * inventory, available actions, and tags.
 */
public class Player {

    private int health;
    private int dr;
    private int dt;

    private ArrayList<Item> inventory;
    private ArrayList<Action> actions;
    private ArrayList<Integer> tags;

    private static final int STARTING_HEALTH = 100;
    private static final int STARTING_DR = 0;
    private static final int STARTING_DT = 0;

    // Hard-coded player tag identifiers will be defined here.

    /**
     * Initializes the player's statistics, ArrayLists,
     * and starting equipment.
     */
    public Player() {
        health = STARTING_HEALTH;
        dr = STARTING_DR;
        dt = STARTING_DT;

        inventory = new ArrayList<>();
        actions = new ArrayList<>();
        tags = new ArrayList<>();

        addItem(new Item(
            "Goblin-beating baseball bat", 0, 0, 0,
            new Action(
                "Swing", 2, 1, 3, 10, 1, 0,
                new ArrayList<>()
            ),
            new ArrayList<>()
        ));
    }

    /**
     * Returns the player's DR.
     * @return DR value
     */
    public int getDR() {
        return dr;
    }

    /**
     * Returns the player's DT.
     * @return DT value
     */
    public int getDT() {
        return dt;
    }

    /**
     * Returns the player's current health.
     * @return current health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Checks whether the player is alive.
     * @return true if health is greater than zero
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Reduces health by the damage calculated by an action.
     * @param damage incoming calculated damage
     */
    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    /**
     * Restores health through an action.
     * @param amount amount of health restored
     */
    public void heal(int amount) {
        if (amount > 0) {
            health += amount;
        }
    }

    /**
     * Adds an item to the inventory and applies its modifiers.
     * @param item item being added
     */
    public void addItem(Item item) {
        if (item != null && !hasItem(item)) {
            inventory.add(item);
            applyMod(item);
        }
    }

    /**
     * Removes an item and reverses its modifiers.
     * @param item item being removed
     */
    public void removeItem(Item item) {
        if (inventory.remove(item)) {
            item.removeEffect(this);
        }
    }

    /**
     * Checks whether an item is in the inventory.
     * @param item item being checked
     * @return true if the item is present
     */
    public boolean hasItem(Item item) {
        return inventory.contains(item);
    }

    /**
     * Adds an integer tag if it is not already present.
     * @param tag tag identifier
     */
    public void addTag(int tag) {
        if (!hasTag(tag)) {
            tags.add(tag);
        }
    }

    /**
     * Removes a tag by its integer value.
     * @param tag tag identifier
     */
    public void removeTag(int tag) {
        tags.remove(Integer.valueOf(tag));
    }

    /**
     * Checks whether a specific tag is active.
     * @param tag tag identifier
     * @return true if the tag is present
     */
    public boolean hasTag(int tag) {
        return tags.contains(tag);
    }

    /**
     * Applies the modifiers associated with an item.
     * @param item item containing modifiers
     */
    public void applyMod(Item item) {
        if (item != null) {
            item.applyEffect(this);
        }
    }

    /**
     * Returns base actions and additional actions
     * granted by items currently in the inventory.
     * @return available player actions
     */
    public ArrayList<Action> getActions() {
        ArrayList<Action> availableActions =
                new ArrayList<>(actions);

        for (Item item : inventory) {
            Action grantedAction = item.getGrantedAction();

            if (grantedAction != null &&
                    !availableActions.contains(grantedAction)) {
                availableActions.add(grantedAction);
            }
        }

        return availableActions;
    }

    /**
     * Returns a copy of the player's inventory.
     * @return player inventory
     */
    public ArrayList<Item> getInventory() {
        return new ArrayList<>(inventory);
    }

    /**
     * Adds an action to the player's base actions.
     * @param action action being added
     */
    public void addAction(Action action) {
        if (action != null && !actions.contains(action)) {
            actions.add(action);
        }
    }

    /**
     * Removes an action from the player's base actions.
     * @param action action being removed
     */
    public void removeAction(Action action) {
        actions.remove(action);
    }

    /**
     * Applies or reverses numerical item modifiers.
     * @param drBoost change in DR
     * @param dtBoost change in DT
     * @param healthBoost change in health
     */
    public void modifyStats(int drBoost, int dtBoost, int healthBoost) {
        dr += drBoost;
        dt += dtBoost;
        health = Math.max(0, health + healthBoost);
    }
}
