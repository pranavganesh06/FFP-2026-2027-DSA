import java.util.ArrayList;
import java.util.Stack;
import java.util.Scanner;
import java.util.List;

/**
 * Represents an encounter containing combat, narrative,
 * decisions, rewards, and nested encounters.
 */
public class Encounter {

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
     * and identifies who performed the action.
     */
    private static class StackedAction {

        private Action action;
        private boolean playerActing;

        /**
         * Constructs a stacked action.
         * @param action action stored on the stack
         * @param playerActing whether the player performed it
         */
        public StackedAction(Action action, boolean playerActing) {
            this.action = action;
            this.playerActing = playerActing;
        }

        /**
         * Returns the stored action.
         * @return stored action
         */
        public Action getAction() {
            return action;
        }

        /**
         * Checks whether the player performed the action.
         * @return true if the player performed it
         */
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
     * @param decisionAtStart whether the player chooses
     * a component before combat
     */
    public Encounter(Player player, Hostile hostile,
                     String encounterText,
                     ArrayList<Encounter> components,
                     boolean decisionAtStart) {

        this.player = player;
        this.hostile = hostile;
        this.encounterText = encounterText;
        this.decisionAtStart = decisionAtStart;

        if (components == null) {
            this.components = new ArrayList<>();
        } else {
            this.components = new ArrayList<>(components);
        }

        rewards = new ArrayList<>();
        actionStack = new Stack<>();

        completed = false;
        rewardsGiven = false;
    }

    /**
     * Receives an integer input from the player.
     * @return the player's input
     */
    public int getUserInput() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    /**
     * Starts the encounter and processes its decisions,
     * combat, components, and rewards.
     */
    public void startEncounter() {
        if (completed || !player.isAlive()) {
            return;
        }

        System.out.println(encounterText);

        if (decisionAtStart && !components.isEmpty()) {
            selectComponent().startEncounter();
        }

        while (hostile != null &&
                hostile.isAlive() &&
                player.isAlive()) {
            processTurn();
        }

        if (!player.isAlive()) {
            return;
        }

        if (!decisionAtStart && !components.isEmpty()) {
            selectComponent().startEncounter();
        }

        if (player.isAlive()) {
            completed = true;
            giveRewards();
        }
    }

    /**
     * Allows the player to select an encounter component.
     * @return selected encounter component
     */
    private Encounter selectComponent() {
        if (components.size() == 1) {
            return components.get(0);
        }

        System.out.println("Choose a path:");

        for (int i = 0; i < components.size(); i++) {
            System.out.println(
                    (i + 1) + ". " +
                            components.get(i).getEncounterText()
            );
        }

        int choice = getUserInput();

        while (choice < 1 || choice > components.size()) {
            System.out.println("Invalid choice. Try again.");
            choice = getUserInput();
        }

        return components.get(choice - 1);
    }

    /**
     * Checks whether a reaction satisfies the commitment limit.
     * @param reaction action being checked
     * @param limit maximum allowed commitment score
     * @return true if the reaction is valid
     */
    public boolean isValidReaction(Action reaction, int limit) {
        return reaction != null &&
                reaction.getCommitmentScore() <= limit;
    }

    /**
     * Pushes an action onto the action stack.
     * Resolves the stack when the window of opportunity is zero.
     * @param action action being performed
     * @param playerActing whether the player performed it
     */
    public void pushAction(Action action, boolean playerActing) {
        if (action == null) {
            throw new IllegalArgumentException(
                    "Cannot stack a null action."
            );
        }

        System.out.println(
                (playerActing ? "Player" : hostile.getName()) +
                        " selects " + action.getName()
        );

        actionStack.push(new StackedAction(action, playerActing));

        if (actionStack.peek().getAction()
                .getWindowOfOpportunity() == 0) {

            System.out.println("Resolving action stack...");
            resolveStack();
        }
    }

    /**
     * Resolves the action stack in last-in, first-out order.
     */
    public void resolveStack() {
        while (!actionStack.isEmpty()) {

            StackedAction stacked = actionStack.pop();

            stacked.getAction().execute(
                    player,
                    hostile,
                    stacked.isPlayerActing()
            );
        }
    }

    /**
     * Processes the initial action and subsequent reactions.
     */
    public void processTurn() {
        if (hostile == null ||
                !hostile.isAlive() ||
                !player.isAlive()) {
            return;
        }

        System.out.println();
        System.out.println("Player HP: " + player.getHealth());

        System.out.println(
                hostile.getName() + " HP: " + hostile.getHealth()
        );

        boolean playerActing = playerTurn;

        Action lastPlayer = null;
        Action lastHostile = null;
        Action initialAction;

        if (playerActing) {
            initialAction = selectPlayerAction(Integer.MAX_VALUE);
            lastPlayer = initialAction;
        } else {
            initialAction = hostile.selectAction();
            lastHostile = initialAction;
        }

        pushAction(initialAction, playerActing);

        int limit = initialAction.getWindowOfOpportunity();

        while (!actionStack.isEmpty()) {
            playerActing = !playerActing;

            Action reaction;

            if (playerActing) {
                reaction = selectPlayerAction(limit);
                lastPlayer = reaction;
            } else {
                reaction = hostile.selectReaction(limit);
                lastHostile = reaction;
            }

            pushAction(reaction, playerActing);

            if (actionStack.isEmpty()) {
                break;
            }

            limit = Math.min(
                    lastPlayer.getCommitmentScore(),
                    lastHostile.getCommitmentScore()
            );
        }

        playerTurn = !playerTurn;
    }

    /**
     * Allows the player to select an eligible action.
     * @param limit maximum allowed commitment score
     * @return selected action
     */
    private Action selectPlayerAction(int limit) {
        List<Action> availableActions = new ArrayList<>();

        for (Action action : player.getActions()) {
            if (isValidReaction(action, limit)) {
                availableActions.add(action);
            }
        }

        if (availableActions.isEmpty()) {
            throw new IllegalStateException(
                    "No eligible actions."
            );
        }

        if (availableActions.size() == 1) {
            return availableActions.get(0);
        }

        System.out.println("Choose an action:");

        for (int i = 0; i < availableActions.size(); i++) {
            Action action = availableActions.get(i);

            System.out.println(
                    (i + 1) + ". " + action.getName() +
                            " | Commitment: " + action.getCommitmentScore() +
                            " | Window: " + action.getWindowOfOpportunity()
            );
        }

        int choice = getUserInput();

        while (choice < 1 || choice > availableActions.size()) {
            System.out.println("Invalid choice. Try again.");
            choice = getUserInput();
        }

        return availableActions.get(choice - 1);
    }

    /**
     * Checks whether the encounter is complete.
     * @return true if the encounter is completed
     */
    public boolean isComplete() {
        return completed;
    }

    /**
     * Returns the encounter's narrative text.
     * @return encounter text
     */
    public String getEncounterText() {
        return encounterText;
    }

    /**
     * Adds an item to the encounter's rewards.
     * @param item reward being added
     */
    public void addReward(Item item) {
        if (item != null && !completed) {
            rewards.add(item);
        }
    }

    /**
     * Grants rewards after successful completion.
     */
    public void giveRewards() {
        if (!completed || rewardsGiven) {
            return;
        }

        for (Item item : rewards) {
            player.addItem(item);

            System.out.println("Received: " + item.getName());
        }

        rewardsGiven = true;
    }
}
