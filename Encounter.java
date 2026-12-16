import java.util.ArrayList;
import java.util.Stack;
import java.util.Scanner;


/**
 * Represents an encounter containing combat, narrative,
 * decisions, rewards, and nested encounters.
 */

public class Encounter{


    private Player player;
    private Hostile hostile;
    private ArrayList<Item> rewards;
    private Stack<StackedAction> actionStack;

    private String encounterText;
    private ArrayList<Encounter> components;
    private boolean decisionAtStart;

    private boolean completed;
    private boolean rewardsGiven;
    private boolean playerTurn = true;

    private static final Scanner input = new Scanner(System.in);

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

       public StackedAction(Action action, boolean playerActing){
           this.action = action;
           this.playerActing = playerActing;
       }
       public Action getAction() {
           return action;
       }
        public boolean isPlayerActing() {
            return playerActing;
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
        actionStack = new Stack<>();


        completed = false;
        rewardsGiven = false;
    }
    
    public int getUserInput() {
        while(true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch(NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
    /**
     * Starts the encounter
     */
    public void startEncounter(){
        System.out.println(encounterText);

        if (decisionAtStart && !components.isEmpty()){
            int choice = getUserInput();

            while (choice < 1 || choice > components.size()) {
                System.out.println("Invalid choice. Try again.");
                choice = getUserInput();
            }

            components.get(choice - 1).startEncounter();
        }

        while (hostile != null &&
               hostile.isAlive() && 
               player.isAlive()) {
               processTurn();
        }
    }
