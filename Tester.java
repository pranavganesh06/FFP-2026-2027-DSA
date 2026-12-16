import java.util.ArrayList;

/**
 * Automatically tests the core functionality
 * and data structures of the game.
 */
public class Tester {

  private static int passed = 0;
  private static int failed = 0;

  /**
   * Executes all automated tests.
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    testInventory();
    testItemEffects();
    testCombat();
    testReactionEligibility();
    testStackResolution();
    testEncounterProgression();
    testForcedRNG();
    testEdgeCases();

    System.out.println("Tests passed: " + passed);
    System.out.println("Tests failed: " + failed);
  }

  /**
   * Tests adding and removing inventory items
   * and their associated actions.
   */
  public static void testInventory() {
    Player player = new Player();

    Action action = new Action(
      "Slash", 2, 2, 10, 0, 0, 0,
      new ArrayList<>()
    );

    Item sword = new Item(
      "Sword", 0, 0, 0,
      action, new ArrayList<>()
    );

    player.addItem(sword);

    check(player.hasItem(sword),
          "Adding an item");

    check(player.getActions().contains(action),
          "Item grants action");

    player.removeItem(sword);

    check(!player.hasItem(sword),
          "Removing an item");

    check(!player.getActions().contains(action),
          "Removing an item's action");
  }

  /**
   * Tests applying and removing item effects.
   */
  public static void testItemEffects() {
    Player player = new Player();

    int originalDR = player.getDR();
    int originalDT = player.getDT();
    int originalHealth = player.getHealth();

    Item armor = new Item(
      "Armor", 5, 2, 10,
      null, new ArrayList<>()
    );

    player.addItem(armor);

    check(
      player.getDR() == originalDR + 5 &&
      player.getDT() == originalDT + 2 &&
      player.getHealth() == originalHealth + 10,
      "Applying item effects"
    );

    player.removeItem(armor);

    check(
      player.getDR() == originalDR &&
      player.getDT() == originalDT &&
      player.getHealth() == originalHealth,
      "Removing item effects"
    );
  }

  /**
   * Tests combat action execution.
   */
  public static void testCombat() {
    Player player = new Player();

    Hostile hostile = new Hostile(
      "Test Hostile", 30, 0, 0,
      new ArrayList<>(), new ArrayList<>()
    );

    Action attack = new Action(
      "Attack", 2, 2, 10, 0, 0, 0,
      new ArrayList<>()
    );

    attack.execute(player, hostile, true);

    check(hostile.getHealth() == 20,
          "Player action execution");

    int originalHealth = player.getHealth();

    attack.execute(player, hostile, false);

    check(player.getHealth() == originalHealth - 10,
          "Hostile action execution");

    Action heal = new Action(
      "Heal", 1, 1, 0, 0, 0, 5,
      new ArrayList<>()
    );

    heal.execute(player, hostile, true);

    check(player.getHealth() == originalHealth - 5,
          "Healing through an action");
  }

  /**
   * Tests whether reactions satisfy commitment limits.
   */
  public static void testReactionEligibility() {
    Player player = new Player();

    Encounter encounter = new Encounter(
      player, null, "Test Encounter", null, false
    );

    Action reaction = new Action(
      "Reaction", 3, 2, 5, 0, 0, 0,
      new ArrayList<>()
    );

    check(encounter.isValidReaction(reaction, 4),
          "Valid reaction");

    check(encounter.isValidReaction(reaction, 3),
          "Equal commitment reaction");

    check(!encounter.isValidReaction(reaction, 2),
          "Invalid reaction");
  }

  /**
   * Tests deferred execution and LIFO stack resolution.
   */
  public static void testStackResolution() {
    Player player = new Player();

    Hostile hostile = new Hostile(
      "Test Hostile", 30, 0, 0,
      new ArrayList<>(), new ArrayList<>()
    );

    Encounter encounter = new Encounter(
      player, hostile, "Stack Test", null, false
    );

    player.takeDamage(player.getHealth() - 5);

    Action heal = new Action(
      "Heal", 1, 1, 0, 0, 0, 6,
      new ArrayList<>()
    );

    Action attack = new Action(
      "Attack", 0, 0, 10, 0, 0, 0,
      new ArrayList<>()
    );

    encounter.pushAction(heal, true);

    check(player.getHealth() == 5,
          "Deferred action execution");

    encounter.pushAction(attack, false);

    check(player.getHealth() == 6,
          "Zero-window LIFO stack resolution");
  }

  /**
   * Tests encounter completion and nested progression.
   */
  public static void testEncounterProgression() {
    Player player = new Player();

    Encounter component = new Encounter(
      player, null, "Component", null, false
    );

    ArrayList<Encounter> components = new ArrayList<>();

    components.add(component);

    Encounter encounter = new Encounter(
      player, null, "Parent Encounter",
      components, false
    );

    encounter.startEncounter();

    check(component.isComplete(),
          "Nested encounter completion");

    check(encounter.isComplete(),
          "Parent encounter completion");

    Run run = new Run();

    check(run.getScore() == 0,
          "Initial run score");
  }

  /**
   * Tests predetermined action and reaction selection.
   */
  public static void testForcedRNG() {
    ArrayList<Action> actions = new ArrayList<>();

    Action first = new Action(
      "First", 3, 3, 10, 0, 0, 0,
      new ArrayList<>()
    );

    Action second = new Action(
      "Second", 1, 1, 5, 0, 0, 0,
      new ArrayList<>()
    );

    actions.add(first);
    actions.add(second);

    Hostile hostile = new Hostile(
      "Test Hostile", 30, 0, 0,
      actions, new ArrayList<>()
    );

    check(hostile.selectAction(0) == first,
          "Forced first action");

    check(hostile.selectAction(1) == second,
          "Forced second action");

    check(hostile.selectReaction(1, 0) == second,
          "Forced eligible reaction");
  }

  /**
   * Tests empty data structures and run termination.
   */
  public static void testEdgeCases() {
    Player player = new Player();

    check(player.getInventory().isEmpty(),
          "Empty inventory");

    check(player.getActions().isEmpty(),
          "Empty action list");

    Hostile hostile = new Hostile(
      "Test Hostile", 10, 0, 0,
      new ArrayList<>(), new ArrayList<>()
    );

    check(hostile.selectAction() == null,
          "Empty hostile action list");

    check(hostile.selectReaction(0) == null,
          "Empty reaction list");

    Encounter encounter = new Encounter(
      player, hostile, "Empty Stack Test",
      null, false
    );

    encounter.resolveStack();

    check(player.isAlive(),
          "Empty stack resolution");

    Run run = new Run();

    run.getPlayer().takeDamage(
      run.getPlayer().getHealth()
    );

    check(run.isRunOver(),
          "Run termination");
  }

  /**
   * Checks a test result and records its outcome.
   * @param condition expected condition
   * @param testName name of the test
   */
  private static void check(boolean condition, String testName) {
    if (condition) {
      passed++;
      System.out.println("PASS: " + testName);
    } else {
      failed++;
      System.out.println("FAIL: " + testName);
    }
  }
}
