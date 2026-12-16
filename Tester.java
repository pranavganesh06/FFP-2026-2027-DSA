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
}
