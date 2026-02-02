// PLAN: Baccarat, Casino Hold'em, Keno

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        UserProfile startingStack = new UserProfile(1000);
        start(startingStack);
    }

    public static void start(UserProfile profile) {
        while (true) {
            System.out.println("\nSelect an Action:");
            System.out.println("1. Blackjack\n2. Dice\n3. View Stack\n4. Player Stats\n5. Quit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("""
                    \n==============================
                              BLACKJACK        \s
                    ==============================""");
                    Blackjack.start(profile);
                    break;
                case 2:
                    System.out.println("""
                    \n==============================
                              DICE        \s
                    ==============================""");
                    Dice.start(profile);
                    break;
                case 3:
                    profile.showChips();
                    start(profile);
                    break;
                case 4:
                    profile.showStats();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
