import java.util.ArrayList;
import java.util.Random;
class run{
  private Player player;
  private Encounter currentEncounter;
  private ArrayList<Encounter> encounters;
  private int score;

  private static final Random RNG = new Random();

  public Run() {
    this.player = new Player();
    this.Encounter = null;
    this.score = 0;
    this.encounters = null;
  }

  public void startRun() {
    initializeEncounters();
  }

  public void initializeEncounters() {
    encounters = new ArrayList<>(List.of(new Encounter(player, new Hostile("Little Goblin", 10, 0, 0, new ArrayList<Action>(new Action("Stab the shit out of them", 1, 1, 1, 0, 100, 0, new ArrayList<Integer>())), new ArrayList<Integer>()), "A particularly punkish goblin jumps you in the woods", null, false);
  }

  public void loadNextEncounter() {
    encounters.get(RNG.nextInt(actions.size())).startEncounter();
  }

  public void loadNextEncounter(int forcedRoll) {
    encounters.get(forcedRoll).startEncounter();
  }

  public void completeEncounter() {
    score++;
    initializeEncounters();
    loadNextEncounter();
  }

  public int getScore() {
    return score;
  }

  public boolean isRunOver() {
    return !(player.isAlive());
  }
  /**
  * Returns the player participating in the run. 
  * @return current encounter.
  */

  public Player getPlayer{
    return player;
  }

  /**
  * Returns the current encounter.
  * @return current encounter
  */
  public Encounter getCurrentEncounter(){
    return currentEncounter;
  }
}
