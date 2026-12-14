import java.util.ArrayList;  
/**
 * Represents an action and manages its statistics,
 * as well as executing its effects.
 */
class Action {

    private String name;
    private int commitmentScore;
    private int windowOfOpportunity;
    private int damage;
    private int armorPierce;
    private int armorSlip;
    private int healing;
    private ArrayList<Integer> tags;

    /**
     * Initializes the actions's statistics and tag.
     * @param name name of the action
     * @param commitmentScore the minimum window of opportunity required to use the action
     * @param windowOfOpportunity the window of opportunity granted by this action
     * @param damage the damage dealt by this action
     * @param armorPierce the ability of the attack to pierce through armor
     * @param armorSlip the ability of the attack to slip by defenses
     * @param healing the health recovered upon using this action
     * @param tags active integer tags
     */
    public Action(String name, int commitmentScore, int windowOfOpportunity, int damage, int armorPierce, int armorSlip, int healing, ArrayList<Integer> tags) {
      this.name = name;
      this.commitmentScore = commitmentScore;
      this.windowOfOpportunity = windowOfOpportunity;
      this.damage = damage;
      this.armorPierce = armorPierce;
      this.armorSlip = armorSlip;
      this.healing = healing;
      this.tags = tags;
    }

    /**
     * Returns the action's name.
     * @return action name
     */
    public String getName() {
      return name;
    }

    /**
     * Returns the action's commitment score.
     * @return action commitment score
     */
    public int getCommitmentScore() {
      return commitmentScore;
    }

    /**
     * Returns the action's window of opportunity.
     * @return action window of opportunity
     */
    public int getWindowOfOpportunity() {
      return windowOfOpportunity;
    }

    /**
     * adds an active integer tag to the action
     * @param tag the tag being added
     */
    public void addTag(Integer tag) {
      tags.add(tag);
    }

    /**
     * removes an active integer tag from the action
     * @param tag the tag being removed
     */
    public void removeTag(Integer tag) {
      tags.remove(tag);
    }

    /**
     * Checks whether the item has a specific tag
     * @param tag the tag being checked for
     * @return true if the tag is present
     */
    public boolean hasTag(Integer tag) {
      for (int i = 0; i < tags.size(); i++) {
        if(tags.get(i) == tag) {
          return true;
        }
      }
      return false;
    }

    /**
     * resolves the action
     * @param player the player in the combat pairing
     * @param hostile the hostile in the combat pairing
     * @param playerActing whether the action is coming from the player or not
     */
    public void execute(Player player, Hostile hostile, boolean playerActing){
      if(playerActing) {
        hostile.takeDamage((int) ((damage - (hostile.getDT() - armorSlip)) * ((double) (100 - (hostile.getDR() - armorPierce)) / 100)));
        player.heal(healing);
      } else {
        player.takeDamage((int) ((damage - (player.getDT() - armorSlip)) * ((double) (100 - (player.getDR() - armorPierce)) / 100)));
      }
    }
}
