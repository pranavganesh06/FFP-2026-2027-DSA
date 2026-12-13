import java.util.ArrayList;
import java.util.Random;

/**
* Represents a hostile entity within an encounter.
* Manages enemy statistics, actions, tags, and combat decisions
*/

public class Hostile{

  private String name;
  private int health;
  private int dr;
  private int dt;

  private ArrayList<Action> actions;
  private ArrayList<Integer> tags;

  private static final Random RNG = new Random();

  /**
  * Constructs an hostile entity with specified statistics, 
  * avaliable actions, and tags. 
  * 
  * @param name name of the hostile
  * @param health starting health
  * @param dr damage reduction
  * @param dt damage threshold
  * @param actions avaliable combat actions
  * @param tags active integer tags
  */

  public Hostile(String name, int health, int dr, int dt, ArrayList<Action> actions, ArrayList<Integer> tags) {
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
  Returns the hostile's name
  @return hostile name
  */
  public String getName(){
    return name;
  }

  public int getDR() {
    return dr;
  }

  public int getDT() {
    return dt;
  }

  public void takeDamage(int damage) {
      if (damage > 0) {
          health = Math.max(0, health - damage);
      }
  }
}
