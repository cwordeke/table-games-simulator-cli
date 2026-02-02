import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Dice {

    private static final Scanner in = new Scanner(System.in);
    private static final Logger LOGGER = Logger.getLogger(Dice.class.getName());

    public static void start(UserProfile profile) {
        System.out.println("\n1. Roll\n2. View Stack\n3. Return Home");
        int choice = in.nextInt();
        in.nextLine();
        switch (choice) {
            case 1:
                profile.showChips();
                System.out.print("Place your bet: ");
                int bet = in.nextInt();
                in.nextLine();

                if (bet > profile.chips) {
                    System.out.println("You don't have enough chips.");
                    start(profile);
                } else if (bet <= 0) {
                    System.out.println("Invalid bet amount.");
                    start(profile);
                }

                determineShooter(profile, bet);
                break;
            case 2:
                profile.showChips();
                start(profile);
                break;
            case 3:
                Main.start(profile);
                break;
        }
    }

    public static void determineShooter(UserProfile profile, int bet) {
        // Roll player dice
        int[] dice = rollDice(true, false);
        int player = dice[0];
        int opponent = dice[1];

        // Who is the shooter
        if (player > opponent) {
            System.out.println("\nPlayer is the shooter");
            playerShooter(profile, bet);
        } else if (player == opponent){
            System.out.println("Tie. Roll again.");
            determineShooter(profile, bet);
        } else {
            System.out.println("Opponent is the shooter");
            opponentShooter(profile, bet);
        }
    }

    // Returns a number 1-6
    public static int[] rollDice(boolean player, boolean action) {
        int[] nums = new int[2];

        nums[0] = (int)(Math.random() * 6) + 1; // Random number 1-6
        nums[1] = (int)(Math.random() * 6) + 1; // Random number 1-6

        // Only display on first roll
        if (player) {
            System.out.println("\nPress enter to roll");
            in.nextLine();
        }

        // Roll animation
        System.out.print("Rolling");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(750);
                System.out.print(".");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();

        if (!action) {
            // Determining shooter only
            System.out.println("Player: 🎲 " + nums[0]);
            System.out.println("Dealer: 🎲 " + nums[1]);
        } else {
            // For regular action play
            System.out.println("🎲 " + nums[0]);
            System.out.println("🎲 " + nums[1]);
        }

        return nums;
    }

    public static void playerShooter(UserProfile profile, int bet) {
        // Roll the dice for first time
        int[] dice1 = rollDice(true, true);

        // Store the dice point
        int point = dice1[0] + dice1[1];
        System.out.println("(Point: " + point + ")");

        // Is game over on come out roll?
        if (point == 7 || point == 11) {
            // Win
            System.out.println("You rolled " + point + "! You win!\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
        } else if (point == 2 || point == 3 || point == 12) {
            // Lose
            System.out.println("You rolled " + point + ". You lose.\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
        }

        int sum = 0;
        while (sum != 7 && sum != point) {
            int[] dice2 = rollDice(true, true);

            sum = dice2[0] + dice2[1];
            System.out.println("(Total: " + sum + ")");
        }

        if (sum == 7) {
            System.out.println("Seven-out. You lose!\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
        } else { // You score your point
            System.out.println("You hit your point! You win!\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
        }
    }

    public static void opponentShooter(UserProfile profile, int bet) {
        int[] dice1 = rollDice(false, true);

        int point = dice1[0] + dice1[1];
        System.out.println("(Point: " + point + ")");

        // Is game over on come out roll?
        if (point == 7 || point == 11) {
            // Win
            System.out.println("Opponent rolled " + point + ". You lose.\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
        } else if (point == 2 || point == 3 || point == 12) {
            // Lose
            System.out.println("Opponent rolled " + point + ". You win!\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
        }

        // Continue rolling
        int sum = 0;
        while (sum != 7 && sum != point) {
            int[] dice2 = rollDice(false, true);

            sum = dice2[0] + dice2[1];
            System.out.println("(Total: " + sum + ")");
        }

        pause(1000);

        // Win cases
        if (sum == 7) {
            System.out.println("Opponent seven-out! You win!\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
        } else {
            System.out.println("Opponent hit their point. You lose.\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
        }

    }

    // ======= UTIL =======
    public static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            LOGGER.log(Level.WARNING, "Interrupted during pause", e);
            Thread.currentThread().interrupt();
        }
    }
}
