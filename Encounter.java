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
}
