class Action {
    import java.util.ArrayList;  
    private String name;
    private int commitmentScore;
    private int windowOfOpportunity;
    private int damage;
    private int armorPierce;
    private int armorSlip;
    private int healing;
    private ArrayList<Integer> tags;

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

    public String getName() {
      return name;
    }

    public int getCommitmentScore() {
      return commitmentScore;
    }

    public int getWindowOfOpportunity() {
      return windowOfOppurtunity;
    }

    public void addTag(Integer tag) {
      tags.add(tag);
    }

    public void removeTag(Integer tag) {
      tags.remove(tag);
    }

    public boolean hasTag(Integer tag) {
      for (int i = 0; i < tags.size(); i++) {
        if(list.get(i) == tag) {
          return true;
        }
      }
      return false;
    }

    public void execute(Player player, Hostile hostile, boolean playerActing){
      if(playerActing) {
        hostile.takeDamage((int) (damage - (hostile.getDT() - armorSlip)) * ((double) (100 - (hostile.getDR() - armorPierce)) / 100));
        player.heal(healing);
      } else {
        player.takeDamage((int) (damage - (player.getDT() - armorSlip)) * ((double) (100 - (player.getDR() - armorPierce)) / 100));
      }
    }
}
