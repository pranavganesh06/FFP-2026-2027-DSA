import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


/**
 * Represents an encounter containing combat, narrative,
 * decisions, rewards, and nested encounters.
 */

public class Encounter{


    private Player player;
    private Hostile hostile;
    private ArrayList<Item> rewards;
    private Deque<StackedAction> reactionStack;

    private String encounterText;
    private ArrayList<Encounter> components;
    private boolean decisionAtStart;

    private boolean completed;
    private boolean rewardsGiven;
    private boolean playerTurn = true;

    private Scanner input;

    /**
     * Represents an action stored on the reaction stack
     * and identifies who performed the action
     */

    private static class StackedAction{


        private Action action;
        private boolean playerActing;

        /**
         * Constructs a stacked action
         * @param action action is stored on the stack
         * @param playerActing whether player performed it
         */

       public stackedAction(Action action, boolean playerActing){
           this.action = action;
           this.playerActing = playerActing;
       }
    }
    /**
     * Constructs an encounter with optional combat,
     * narrative, decisions, and additional components.
     *
     * @param player current player
     * @param hostile enemy, or null for noncombat encounters
     * @param encounterText description of the encounter
     * @param components nested encounters
     * @param decisionAtStart whether the player chooses a component
     */

    public Encounter(Player player, Hostile hostile,
                     String encounterText,
                     ArrayList<Encounter> components,
                     boolean decisionAtStart){
        this.player = player;
        this.hostile = hostile;
        this.encounterText = encounterText;
        this.decisionAtStart = decisionAtStart;

        if (components == null){
            this.components = new ArrayList<>();
        } else {
            this.components = new ArrayList<>(components);
        }

        rewards = new ArrayList<>();
        reactionStack = new ArrayDeque<>();


        completed = false;
        rewardsGiven = false;
    }
    /**
     * Starts the encounter using console input
     */
}
