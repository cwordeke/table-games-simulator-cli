import java.util.Scanner;
import java.util.ArrayList;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Blackjack {
    private static final Logger LOGGER = Logger.getLogger(Blackjack.class.getName());
    private static final String[] DECK = {"A", "K", "Q", "J", "10", "9", "8", "7", "6", "5", "4", "3", "2"};
    //private static final String[] DECK = {"A", "K"}; // Bj testing
    private static final String[] SUIT = {"♠", "♦", "♥", "♣"};

    private static String dealerInitSuit;
    private static final ArrayList<String> playerCards = new ArrayList<>();
    private static final ArrayList<String> dealerCards = new ArrayList<>();

    public static void start(UserProfile profile) {
        Scanner in = new Scanner(System.in);

        // Reset values before next game
        playerCards.clear();
        dealerCards.clear();
        dealerInitSuit = null;

        System.out.println("\n1. Deal Cards\n2. View Stack\n3. Return Home");
        int choice = in.nextInt();
        switch (choice) {
            case 1:
                break;
            case 2:
                profile.showChips();
                start(profile);
                break;
            case 3:
                Main.start(profile);
                break;
        }

        // Place bet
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

        // Deal to player array
        for (int i = 0; i < 2; i++) {
            int randomCard = (int) (Math.random() * DECK.length);
            playerCards.add(DECK[randomCard]);
        }
        // Deal to dealer array
        for (int i = 0; i < 2; i++) {
            int randomCard = (int) (Math.random() * DECK.length);
            dealerCards.add(DECK[randomCard]);
        }

        // Print out player hand
        dealHand(playerCards, "Player");
        int playerSum = handSum(playerCards);
        System.out.println("(Total: " + playerSum + ")");
        if (checkForWin(true, false, profile, bet)) return; // Check for player bj

        // Print out dealer hand
        dealHand(dealerCards, "Dealer");
        if (checkForWin(true, false, profile, bet)) return; // Check for dealer bj

        boolean canDouble = playerCards.size() == 2;
        playerAction(canDouble, profile, bet);
    }

    public static void dealHand(ArrayList<String> cards, String playerName) {
        // Prints animation dots loading
        System.out.print("\n" + playerName + " is being dealt cards");
        for (int i = 0; i < 3; i++) {
            pause(300);
            System.out.print(".");
        }
        System.out.println();

        // Deal each card slowly
        int cardNum = 1;
        for (String card : cards) {
            pause(400);

            if (playerName.equals("Dealer") && cardNum == 1) {
                System.out.println("→ ?");
            } else if (playerName.equals("Dealer") && cardNum == 2){ // Tracks dealers second suit
                dealerInitSuit = SUIT[(int)(Math.random() * SUIT.length)];
                System.out.println("→ " + dealerInitSuit + " " + card);
            } else if (cardNum == 1) {  // Tracks player first suit
                String suit0 = SUIT[(int)(Math.random() * SUIT.length)];
                System.out.println("→ " + suit0 + " " + card);
            } else { // Tracks player second suit
                String suit1 = SUIT[(int)(Math.random() * SUIT.length)];
                System.out.println("→ " + suit1 + " " + card);
            }
            cardNum++;
        }
    }

    public static int handSum(ArrayList<String> cards) {
        int sum = 0;
        int aceCount = 0;

        for (String card : cards) {
            if (card.equals("A")) {
                sum += 11;
                aceCount++;
            } else if ("KQJ".contains(card)) {
                sum += 10;
            } else {
                sum += Integer.parseInt(card);
            }
        }

        while (sum > 21 && aceCount > 0) {
            sum -= 10;
            aceCount--;
        }

        return sum;
    }

    public static void playerAction(boolean canDouble, UserProfile profile, int bet) {
        Scanner in = new Scanner(System.in);

        System.out.print("\n[1] Hit    [2] Stand");
        if (canDouble) System.out.print("    [3] Double");
        System.out.println();

        System.out.print("➤ ");
        int choice = in.nextInt();

        switch(choice) {
            case 1:
                // Hit
                playerCards.add(DECK[(int)(Math.random() * DECK.length)]);
                System.out.println("\n→ " + SUIT[(int)(Math.random() * SUIT.length)]+ " " + playerCards.getLast());

                int hitSum = handSum(playerCards);
                System.out.println("(Total: " + hitSum + ")");
                if (checkForWin(false, false, profile, bet)) return;

                if (hitSum == 21) {
                    dealerAction(profile, bet);
                }
                playerAction(false, profile, bet);
                break;

            case 2:
                // Stand
                dealerAction(profile, bet);
                break;

            case 3:
                // Double
                bet *= 2;

                playerCards.add(DECK[(int)(Math.random() * DECK.length)]);
                System.out.println("→ " + SUIT[(int)(Math.random() * SUIT.length)] + playerCards.getLast());

                int doubleSum = handSum(playerCards);
                System.out.println("(Total: " + doubleSum + ")");

                if (checkForWin(false, false, profile, bet)) return;
                dealerAction(profile, bet);
                break;

            default:
                System.out.println("Not a valid option.");
                playerAction(canDouble, profile, bet);
        }
    }

    public static void dealerAction(UserProfile profile, int bet) {
        System.out.println("\nDealer:");

        // Show the dealers first and second card
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                // Random suit for the first hidden card
                String suit = SUIT[(int)(Math.random() * SUIT.length)];
                System.out.println("→ " + suit + " " + dealerCards.get(i));
            } else {
                // Use the saved suit from earlier
                System.out.println("→ " + dealerInitSuit + " " + dealerCards.get(i));
            }
        }

        int dealerSum = handSum(dealerCards);
        System.out.println("(Total: " + dealerSum + ")\n");

        // TODO: Deal cards slowly
        while (handSum(dealerCards) < 17) {
            // Hit
            pause(1000);
            System.out.println("Dealer hits:");

            dealerCards.add(DECK[(int) (Math.random() * DECK.length)]);
            String suit = SUIT[(int)(Math.random() * SUIT.length)];

            System.out.println("→ " + suit + " " + dealerCards.getLast());

            int sum = handSum(dealerCards);
            System.out.println("(Total: " + sum + ")");
            pause(1000);

            if (checkForWin(false, false, profile, bet)) return;
        }

        checkForWin(false, true, profile, bet);
    }

    public static boolean checkForWin(boolean bjPossible, boolean actionFinished, UserProfile profile, int bet) {
        int playerTotal = handSum(playerCards);
        int dealerTotal = handSum(dealerCards);

        // Player bust
        if (playerTotal > 21) {
            pause(1000);
            System.out.println("\nYou busted. 💥\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);

            start(profile);
            return true;
        }
        // Dealer bust
        else if (dealerTotal > 21) {
            pause(1000);
            System.out.println("\nDealer busted. You win! 🎉\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
            return true;
        }
        // Player blackjack
        else if (playerTotal == 21 && bjPossible) {
            pause(1000);
            System.out.println("Blackjack! You win! 🎉\n+$" + (bet * 1.5));

            profile.gameWin();
            profile.addChips((int)(bet * 1.5));
            start(profile);
            return true;
        }
        // Dealer blackjack
        else if (dealerTotal == 21 && bjPossible) {
            System.out.println("\nDealer:");
            for (String card : dealerCards) { // Still print dealers hand even tho they have won
                System.out.println("→ " + SUIT[(int)(Math.random() * SUIT.length)] + " " + card);
            }
            System.out.println("(Total: " + dealerTotal + ")");

            pause(1000);
            System.out.println("Dealer blackjack. You lose.\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
            return true;
        }
        // Player straight win
        else if (playerTotal > dealerTotal && actionFinished) {
            pause(1000);
            System.out.println("You win! 🎉\n+$" + bet);

            profile.gameWin();
            profile.addChips(bet);
            start(profile);
            return true;
        }
        // Dealer straight win
        else if (dealerTotal > playerTotal && actionFinished) {
            pause(1000);
            System.out.println("Dealer wins.\n-$" + bet);

            profile.gameLose();
            profile.subtractChips(bet);
            start(profile);
            return true;
        }
        // Push
        else if (dealerTotal == playerTotal && actionFinished) {
            pause(1000);
            System.out.println("Push.");

            profile.gamePush();
            start(profile);
            return true;
        } else {
            return false;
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