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

    private static final Random RNG = new Random();

    /**
     * Constructs a new run and initializes the player.
     */
    public Run() {
        this.player = new Player();
        this.currentEncounter = null;
        this.score = 0;
        this.encounters = new ArrayList<>();

        player.addAction(new Action(
            "Breather", 0, 0, 0, 0, 0, 0,
            new ArrayList<>()
        ));

        player.addAction(new Action(
            "Strike", 3, 3, 12, 0, 0, 0,
            new ArrayList<>()
        ));
    }

    /**
     * Initializes the run's encounters.
     */
    public void startRun() {
        initializeEncounters();
    }

    /**
     * Initializes the available encounters
     * and their associated hostile entities.
     */
    public void initializeEncounters() {
        encounters.clear();

        ArrayList<Action> goblinActions = new ArrayList<>();

        goblinActions.add(new Action(
            "Stab the shit out of them", 1, 1, 1, 0, 100, 0,
            new ArrayList<>()
        ));

        goblinActions.add(new Action(
            "Breather", 0, 0, 0, 0, 0, 0,
            new ArrayList<>()
        ));

        Hostile goblin = new Hostile(
            "Little Goblin", 10, 0, 0,
            goblinActions, new ArrayList<>()
        );

        encounters.add(new Encounter(
            player,
            goblin,
            "A particularly punkish goblin jumps you in the woods",
            null,
            false
        ));
    }

    /**
     * Randomly selects and starts an encounter.
     */
    public void loadNextEncounter() {
        initializeEncounters();

        currentEncounter = encounters.get(
            RNG.nextInt(encounters.size())
        );

        currentEncounter.startEncounter();

        if (player.isAlive()) {
            completeEncounter();
        }
    }

    /**
     * Selects and starts an encounter using a forced index.
     * @param forcedRoll index of the selected encounter
     */
    public void loadNextEncounter(int forcedRoll) {
        initializeEncounters();

        currentEncounter = encounters.get(forcedRoll);

        currentEncounter.startEncounter();

        if (player.isAlive()) {
            completeEncounter();
        }
    }

    /**
     * Increments the player's score after an encounter.
     */
    public void completeEncounter() {
        score++;
        System.out.println("Score: " + score);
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
