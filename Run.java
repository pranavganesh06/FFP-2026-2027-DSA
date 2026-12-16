import java.util.ArrayList;
import java.util.Random;

/**
 * Manages encounter progression, player state, and score.
 */
public class Run {

    private Player player;
    private Encounter currentEncounter;
    private ArrayList<Encounter> encounters;
    private int score;

    private int previousEncounterIndex = -1;
    private boolean encounterScored;

    private static final Random RNG = new Random();

    /**
     * Constructs a new run and initializes the player.
     */
    public Run() {
        player = new Player();
        currentEncounter = null;
        score = 0;
        encounters = new ArrayList<>();
        encounterScored = false;

        player.addAction(createAction(
                "Breather", 0, 0, 0, 0, 0, 0
        ));

        player.addAction(createAction(
                "Strike", 3, 3, 12, 0, 0, 0
        ));

        player.addAction(createAction(
                "Recover", 2, 2, 0, 0, 0, 8
        ));
    }

    /**
     * Initializes the available encounters.
     */
    public void startRun() {
        initializeEncounters();
    }

    /**
     * Creates an action with an empty tag list.
     * @param name action name
     * @param commitment commitment score
     * @param window window of opportunity
     * @param damage action damage
     * @param pierce armor pierce
     * @param slip armor slip
     * @param healing health restored
     * @return constructed action
     */
    private Action createAction(String name, int commitment,
                                int window, int damage,
                                int pierce, int slip, int healing) {

        return new Action(
                name, commitment, window, damage,
                pierce, slip, healing, new ArrayList<>()
        );
    }

    /**
     * Creates a combat encounter with an optional reward.
     * @param text encounter description
     * @param name hostile name
     * @param health hostile health
     * @param dr hostile damage resistance
     * @param dt hostile damage threshold
     * @param attack hostile attack
     * @param reward optional item reward
     * @return constructed encounter
     */
    private Encounter createEnemyEncounter(
            String text, String name, int health,
            int dr, int dt, Action attack, Item reward) {

        ArrayList<Action> enemyActions = new ArrayList<>();

        enemyActions.add(createAction(
                "Breather", 0, 0, 0, 0, 0, 0
        ));

        enemyActions.add(attack);

        Hostile enemy = new Hostile(
                name, health, dr, dt,
                enemyActions, new ArrayList<>()
        );

        Encounter encounter = new Encounter(
                player, enemy, text, null, false
        );

        if (reward != null && !ownsItem(reward.getName())) {
            encounter.addReward(reward);
        }

        return encounter;
    }

    /**
     * Checks whether the player already owns a named item.
     * @param name item name
     * @return true if the item is already owned
     */
    private boolean ownsItem(String name) {
        for (Item item : player.getInventory()) {
            if (item.getName().equals(name)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Initializes encounters, enemies, and item rewards.
     */
    public void initializeEncounters() {
        encounters.clear();

        // Encounter 1: Little Goblin

        encounters.add(createEnemyEncounter(
                "A particularly punkish goblin jumps you in the woods.",
                "Little Goblin",
                18, 0, 0,
                createAction(
                        "Stab the shit out of them",
                        1, 1, 5, 0, 100, 0
                ),
                null
        ));

        // Encounter 2: Roadside Bandit

        Item sword = new Item(
                "Iron Sword", 0, 0, 0,
                createAction(
                        "Sword Slash", 3, 3, 16, 5, 0, 0
                ),
                new ArrayList<>()
        );

        encounters.add(createEnemyEncounter(
                "A bandit steps onto the road and demands your belongings.",
                "Roadside Bandit",
                28, 5, 1,
                createAction(
                        "Quick Slash", 1, 2, 8, 0, 3, 0
                ),
                sword
        ));

        // Encounter 3: Armored Sentinel

        Item polearm = new Item(
                "Iron Polearm", 5, 1, 0,
                createAction(
                        "Piercing Thrust", 2, 2, 13, 20, 2, 0
                ),
                new ArrayList<>()
        );

        encounters.add(createEnemyEncounter(
                "An armored sentinel awakens inside an ancient ruin.",
                "Armored Sentinel",
                35, 20, 3,
                createAction(
                        "Heavy Thrust", 3, 3, 12, 10, 0, 0
                ),
                polearm
        ));

        // Encounter 4: Berserker

        Item axe = new Item(
                "Battle Axe", 0, 0, 0,
                createAction(
                        "Heavy Cleave", 4, 4, 22, 15, 0, 0
                ),
                new ArrayList<>()
        );

        encounters.add(createEnemyEncounter(
                "A furious berserker charges toward you.",
                "Berserker",
                40, 5, 0,
                createAction(
                        "Reckless Smash", 3, 4, 16, 5, 0, 0
                ),
                axe
        ));

        // Encounter 5: Shadow Assassin

        Item dagger = new Item(
                "Steel Dagger", 0, 0, 0,
                createAction(
                        "Rapid Stab", 1, 1, 9, 0, 10, 0
                ),
                new ArrayList<>()
        );

        encounters.add(createEnemyEncounter(
                "A shadowy figure emerges silently from behind a tree.",
                "Shadow Assassin",
                24, 5, 0,
                createAction(
                        "Silent Strike", 1, 2, 10, 0, 8, 0
                ),
                dagger
        ));

        // Encounter 6: Abandoned Fortress

        Item staff = new Item(
                "Healing Staff", 0, 0, 0,
                createAction(
                        "Restoration", 2, 2, 0, 0, 0, 15
                ),
                new ArrayList<>()
        );

        Encounter supplyRoom = new Encounter(
                player,
                null,
                "Search the abandoned supply room.",
                null,
                false
        );

        if (!ownsItem(staff.getName())) {
            supplyRoom.addReward(staff);
        }

        Item bow = new Item(
                "Longbow", 0, 0, 0,
                createAction(
                        "Arrow Shot", 3, 2, 17, 5, 2, 0
                ),
                new ArrayList<>()
        );

        Encounter watchtower = createEnemyEncounter(
                "Investigate the occupied watchtower.",
                "Fortress Watchman",
                32, 10, 2,
                createAction(
                        "Guard Strike", 2, 2, 11, 5, 0, 0
                ),
                bow
        );

        ArrayList<Encounter> fortressComponents =
                new ArrayList<>();

        fortressComponents.add(supplyRoom);
        fortressComponents.add(watchtower);

        Encounter fortress = new Encounter(
                player,
                null,
                "You discover an abandoned fortress.",
                fortressComponents,
                true
        );

        encounters.add(fortress);
    }

    /**
     * Randomly selects and starts an encounter.
     */
    public void loadNextEncounter() {
        initializeEncounters();

        int roll;

        if (encounters.size() > 1 &&
                previousEncounterIndex >= 0 &&
                previousEncounterIndex < encounters.size()) {

            roll = RNG.nextInt(encounters.size() - 1);

            if (roll >= previousEncounterIndex) {
                roll++;
            }

        } else {
            roll = RNG.nextInt(encounters.size());
        }

        playEncounter(roll);
    }

    /**
     * Selects an encounter using a predetermined index.
     * @param forcedRoll index of the selected encounter
     */
    public void loadNextEncounter(int forcedRoll) {
        initializeEncounters();

        playEncounter(forcedRoll);
    }

    /**
     * Starts the selected encounter and processes completion.
     * @param index selected encounter index
     */
    private void playEncounter(int index) {
        if (isRunOver()) {
            return;
        }

        if (index < 0 || index >= encounters.size()) {
            throw new IllegalArgumentException(
                    "Invalid encounter index."
            );
        }

        previousEncounterIndex = index;
        currentEncounter = encounters.get(index);
        encounterScored = false;

        currentEncounter.startEncounter();

        completeEncounter();
    }

    /**
     * Increments the score after successful completion.
     */
    public void completeEncounter() {
        if (currentEncounter != null &&
                currentEncounter.isComplete() &&
                player.isAlive() &&
                !encounterScored) {

            score++;
            encounterScored = true;

            System.out.println("Score: " + score);
        }
    }

    /**
     * Returns the player's current score.
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Checks whether the run has ended.
     * @return true if the player is defeated
     */
    public boolean isRunOver() {
        return !player.isAlive();
    }

    /**
     * Returns the player participating in the run.
     * @return current player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns the current encounter.
     * @return current encounter
     */
    public Encounter getCurrentEncounter() {
        return currentEncounter;
    }
}
