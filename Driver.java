public class Driver {
    public static void main(String[] args) {
      Player player;
      Run run;
      ArrayList<Encounter> encounters;
      while true {
          run = new Run()
          player = run.getPlayer();
          while (!run.isRunOver()) {
              run.loadNextEncounter();
          }
      }
    }
  

    public void displayStats(Player player) {
      System.out.println("Health:" + player.getHealth());
      System.out.println("DR:" + player.getDR());
      System.out.println("DT:" + player.getDT());
      
    }
    public void displayActions(Player player) {
      for (int i = 0; i < player.getActions().size(); i++) {
          System.out.println((i + 1) + ": " + player.getActions().get(i).getName());
          System.out.println("Commitment/Window: " + player.getActions().get(i).getCommitmentScore() + "/" + player.getActions().get(i).getWindowOfOpportunity());
      }
    }
}
