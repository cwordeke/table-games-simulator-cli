public class UserProfile {

    // Chips
    public int chips;

    public UserProfile(int startingStack){ // TODO: It works but why are we calling UserProfile every time even if we aren't putting starting chips
        chips = startingStack;
    }
    public void showChips() {
        System.out.println("\n===================");
        System.out.println("     CHIP STACK    ");
        System.out.println("===================");
        System.out.printf("       $%,d%n", chips); // Get thousands comma etc
        System.out.println("===================");
    }
    public void addChips(int amount) {
        chips += amount;
    }
    public void subtractChips(int amount) {
        chips -= amount;
    }
    public void setChips(int amount) {
        chips = amount;
    }


    // Stats
    private int gamesWon, gamesLost, gamesPushed;

    public void showStats() {
        int gamesPlayed = gamesWon + gamesLost + gamesPushed;

        System.out.println("\n===================");
        System.out.println("     YOUR STATS    ");
        System.out.println("===================");
        System.out.println("Games Played: " + gamesPlayed);
        System.out.println("Wins:         " + gamesWon);
        System.out.println("Losses:       " + gamesLost);

        if (gamesPlayed == 0) {
            System.out.println("Win Rate:     N/A");
        } else {
            double winRate = (double) gamesWon / gamesPlayed * 100;
            System.out.printf("Win Rate:     %.2f%%\n", winRate);
        }

        System.out.println("===================\n");
    }

    public void gameWin() {
        gamesWon++;
    }
    public void gameLose() {
        gamesLost++;
    }
    public void gamePush() {
        gamesPushed++;
    }
}
