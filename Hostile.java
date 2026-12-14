import java.util.ArrayList;
import java.util.Random;

/**
 * Represents a hostile entity within an encounter.
 * Manages enemy statistics, actions, tags, and combat decisions.
 */
public class Hostile {

    private String name;
    private int health;
    private int dr;
    private int dt;

    private ArrayList<Action> actions;
    private ArrayList<Integer> tags;

    private static final Random RNG = new Random();

    /**
     * Constructs a hostile entity with specified statistics,
     * available actions, and tags.
     *
     * @param name name of the hostile
     * @param health starting health
     * @param dr damage reduction
     * @param dt damage threshold
     * @param actions available combat actions
     * @param tags active integer tags
     */
    public Hostile(String name, int health, int dr, int dt,
                   ArrayList<Action> actions,
                   ArrayList<Integer> tags) {

        this.name = name;
        this.health = health;
        this.dr = dr;
        this.dt = dt;

        this.actions = new ArrayList<>(actions);
        this.tags = new ArrayList<>();

        for (int tag : tags) {
            addTag(tag);
        }
    }

    /**
     * Returns the hostile's name.
     * @return hostile name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the hostile's current health.
     * @return current health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Returns the hostile's damage reduction.
     * @return DR value
     */
    public int getDR() {
        return dr;
    }

    /**
     * Returns the hostile's damage threshold.
     * @return DT value
     */
    public int getDT() {
        return dt;
    }

    /**
     * Determines whether the hostile is alive.
     * @return true if health is greater than zero
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Subtracts damage calculated by an action.
     * Health cannot fall below zero.
     * @param damage calculated incoming damage
     */
    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    /**
     * Adds an action to the hostile's available actions.
     * @param action action being added
     */
    public void addAction(Action action) {
        if (action != null && !actions.contains(action)) {
            actions.add(action);
        }
    }

    /**
     * Removes an action from the hostile's available actions.
     * @param action action being removed
     */
    public void removeAction(Action action) {
        actions.remove(action);
    }

    /**
     * Adds an integer tag to the hostile.
     * @param tag tag identifier
     */
    public void addTag(int tag) {
        if (!hasTag(tag)) {
            tags.add(tag);
        }
    }

    /**
     * Removes an integer tag by its value.
     * @param tag tag identifier
     */
    public void removeTag(int tag) {
        tags.remove(Integer.valueOf(tag));
    }

    /**
     * Checks whether the hostile possesses a specific tag.
     * @param tag tag identifier
     * @return true if the tag is present
     */
    public boolean hasTag(int tag) {
        return tags.contains(tag);
    }

    /**
     * Randomly selects an available action.
     * @return selected action, or null if none exist
     */
    public Action selectAction() {
        if (actions.isEmpty()) {
            return null;
        }

        return selectAction(RNG.nextInt(actions.size()));
    }

    /**
     * Selects an action using a predetermined index.
     * @param forcedRoll index of the selected action
     * @return selected action, or null if none exist
     */
    public Action selectAction(int forcedRoll) {
        if (actions.isEmpty()) {
            return null;
        }

        return actions.get(forcedRoll);
    }

    /**
     * Randomly selects a reaction that satisfies
     * the current commitment limit.
     *
     * @param limit maximum allowed commitment score
     * @return selected reaction, or null if none exist
     */
    public Action selectReaction(int limit) {
        ArrayList<Action> validReactions =
                getValidReactions(limit);

        if (validReactions.isEmpty()) {
            return null;
        }

        int roll = RNG.nextInt(validReactions.size());

        return validReactions.get(roll);
    }

    /**
     * Selects an eligible reaction using a predetermined index.
     *
     * @param limit maximum allowed commitment score
     * @param forcedRoll index within the eligible reactions
     * @return selected reaction, or null if none exist
     */
    public Action selectReaction(int limit, int forcedRoll) {
        ArrayList<Action> validReactions =
                getValidReactions(limit);

        if (validReactions.isEmpty()) {
            return null;
        }

        return validReactions.get(forcedRoll);
    }

    /**
     * Filters available actions according to the
     * current commitment score limit.
     *
     * @param limit maximum allowed commitment score
     * @return list of eligible reactions
     */
    private ArrayList<Action> getValidReactions(int limit) {
        ArrayList<Action> validReactions = new ArrayList<>();

        for (Action action : actions) {
            if (action.getCommitmentScore() <= limit) {
                validReactions.add(action);
            }
        }

        return validReactions;
    }
}
