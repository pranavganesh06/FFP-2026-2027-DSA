/**
 * Serves as the main entry point and console display handler for the game.
 * Manages the continuous game loop and renders player statistics and available actions.
 */
public class Driver {

    /**
     * Starts the application and runs the primary game loop.
     * Continuously initializes new game runs and processes encounters until a run ends.
     *
     * @param args Command-line arguments passed to the application (not used).
     */
    public static void main(String[] args) {
        Player player;
        Run run;

        while (true) {
            run = new Run();
            player = run.getPlayer();

            while (!run.isRunOver()) {
                run.loadNextEncounter();
            }
        }
    }

    /**
     * Prints the player's current defensive and health statistics to the console.
     *
     * @param player The player whose stats (Health, DR, and DT) will be displayed.
     */
    public void displayStats(Player player) {
        System.out.println("Health:" + player.getHealth());
        System.out.println("DR:" + player.getDR());
        System.out.println("DT:" + player.getDT());
    }

    /**
     * Prints a numbered list of all actions currently available to the player,
     * including each action's name, commitment score, and window of opportunity.
     *
     * @param player The player whose available actions will be listed.
     */
    public void displayActions(Player player) {
        for (int i = 0; i < player.getActions().size(); i++) {
            System.out.println((i + 1) + ": " + player.getActions().get(i).getName());
            System.out.println("Commitment/Window: " + player.getActions().get(i).getCommitmentScore() + "/" + player.getActions().get(i).getWindowOfOpportunity());
        }
    }
}
