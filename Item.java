import java.util.ArrayList;  
/**
  * Represents an in-game item
  * Manages stats and linked action of the item
  */
class Item {
  private String name;
  private int drBoost;
  private int dtBoost;
  private int healthBoost;
  private Action grantedAction;
  private ArrayList<Integer> tags;
  
  /**
   * Constructs an item with the specified name, stats, and tags
   * @param name name of the item
   * @param drBoost the damage resistance boost granted by the item
   * @param dtBoost the damage threshhold boost granted by the item
   * @param grantedAction the action provided by the item
   * @param tags the active integer tags present for the item
   */
  public Item(String name, int drBoost, int dtBoost, int healthBoost, Action grantedAction, ArrayList<Integer> tags) {
    this.name = name;
    this.drBoost = drBoost;
    this.dtBoost = dtBoost;
    this.healthBoost = healthBoost;
    this.grantedAction = grantedAction;
    this.tags = tags
  }

  public String getName() {
    return name;
  }

  public Action getGrantedAction(){
    return grantedAction;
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

  public void applyEffect(Player player) {
    player.addAction(grantedAction);
    player.modifyStats(drBoost, dtBoost, healthBoost);
  }

  public void removeEffect(Player player) {
    player.removeAction(grantedAction);
    player.modifyStats((0 - drBoost), (0 - dtBoost), (0 - healthBoost));
  }
}
