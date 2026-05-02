import java.util.*;

public class uc2_boardgame {

    private static final int START_POINTS = 500;
    private static final int MIN_DICE = 1;
    private static final int MAX_DICE = 6;

    // Roll 2 dice
    public static int rollDice() {
        Random rand = new Random();
        int d1 = rand.nextInt(MAX_DICE) + MIN_DICE;
        int d2 = rand.nextInt(MAX_DICE) + MIN_DICE;
        return d1 + d2;
    }

    // Validate wager
    public static boolean isValidWager(int wager, int points) {
        return wager > 0 && wager <= points;
    }

    // Display result
    public static void displayRolls(int user, int computer) {
        System.out.println("User rolled: " + user);
        System.out.println("Computer rolled: " + computer);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int points = START_POINTS;

        System.out.println("===== UC2 BOARD GAME START =====");

        while (true) {

            System.out.println("\nCurrent Points: " + points);
            System.out.print("Enter wager (-1 to quit): ");

            int wager = sc.nextInt();

            // Exit condition
            if (wager == -1) {
                System.out.println("Game exited. Final points: " + points);
                break;
            }

            // Validation
            if (!isValidWager(wager, points)) {
                System.out.println("Invalid wager! Try again.");
                continue;
            }

            // Roll dice
            int userRoll = rollDice();
            int compRoll = rollDice();

            displayRolls(userRoll, compRoll);

            // Game logic
            if (userRoll > compRoll) {
                points += wager;
                System.out.println("You WIN! +" + wager);
            } else if (userRoll < compRoll) {
                points -= wager;
                System.out.println("You LOSE! -" + wager);
            } else {
                System.out.println("It's a TIE! Rolling again...");
                continue;
            }

            // Check game over
            if (points <= 0) {
                System.out.println("Game Over! You ran out of points.");
                break;
            }
        }

        sc.close();
        System.out.println("===== GAME END =====");
    }
}