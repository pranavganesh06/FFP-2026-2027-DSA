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
     * Initializes the player's statistics and ArrayLists.
     */
    public Player() {
        health = STARTING_HEALTH;
        dr = STARTING_DR;
        dt = STARTING_DT;

        inventory = new ArrayList<>();
        actions = new ArrayList<>();
        tags = new ArrayList<>();
    }
