import java.util.ArrayList;

/**
* Automatically tests the core functionality 
* and data structures of the game. 
*/

public class Tester{


  private static int passed = 0;
  private static int failed = 0;

  /**
  * Executes all automated tests. 
  * @param args command-line arguments
  */

  public static void main (String[] args) {
    testInventory();
    testItemEffects();
    testCombat();
    testReactionEligibility();
    testStackResolution();
    testEncounterProgression();
    testForcedRNG();
    testEdgeCases();

    System.out.println("Tests passed: " + passed);
    System.out.println("Tests failed:" + failed);
  }
  /**
  Tests adding and removing inventory items
  * and their associated actions.
  */

  public static void testInventory(){
    Player player = new Player();

    Action action = new Action(
      "Slash", 2, 2, 10, 0, 0,
      new ArrayList<>()
    );

    Item sword = new Item(
      "Sword", 0, 0, 0,
      action, new ArrayList<>()
    );

    player.addItem(sword);

    check(player.hasItem(sword), "Adding an item");

    check(player.getAction().contains(action),
          "Item grants action");

    player.removeItem(sword);

    check(!player.hasItem(sword), "Removing an item");
    check(!player.getActions().contains(action),
          "Removing an item's action");
  }
  /**
  Tests applying and removing item effects
  */

  public static void testItemEffects(){
    Player player = new Player();

    int originalDR = player.getDR();
    int originalDT = player.getDT();
    int originalHealth = player.getHealth();
  }
}
