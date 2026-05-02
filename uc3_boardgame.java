import java.util.*;

public class uc3_boardgame {

    private static final int START_POINTS = 500;
    private static final int DICE_MIN = 1;
    private static final int DICE_MAX = 6;

    // Roll 2 dice
    public static int rollDice() {
        Random rand = new Random();
        int d1 = rand.nextInt(DICE_MAX) + DICE_MIN;
        int d2 = rand.nextInt(DICE_MAX) + DICE_MIN;
        return d1 + d2;
    }

    // Validate wager
    public static boolean isValidWager(int wager, int points) {
        if (wager > points) {
            System.out.println("Wager cannot exceed your points!");
            return false;
        }
        if (wager <= 0) {
            System.out.println("Wager must be greater than 0!");
            return false;
        }
        return true;
    }

    // Play one round (handles tie logic)
    public static int playRound(Scanner sc, int wager) {
        int userRoll, compRoll;

        while (true) {
            userRoll = rollDice();
            compRoll = rollDice();

            System.out.println("\nUser rolled: " + userRoll);
            System.out.println("Computer rolled: " + compRoll);

            if (userRoll > compRoll) {
                System.out.println("You WIN this round!");
                return wager;
            } 
            else if (userRoll < compRoll) {
                System.out.println("You LOSE this round!");
                return -wager;
            } 
            else {
                // Tie condition
                System.out.println("It's a TIE! Press 'R' to roll again...");
                sc.nextLine(); // clear buffer
                String input = sc.nextLine();

                if (!input.equalsIgnoreCase("R")) {
                    System.out.println("Invalid input! Auto re-roll...");
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int points = START_POINTS;

        System.out.println("===== UC3 BOARD GAME START =====");

        while (points > 0) {

            System.out.println("\nCurrent Points: " + points);
            System.out.print("Enter wager (-1 to quit): ");

            int wager = sc.nextInt();

            // Exit condition
            if (wager == -1) {
                System.out.println("You chose to quit!");
                break;
            }

            // Validate wager
            if (!isValidWager(wager, points)) {
                continue;
            }

            // Play round
            int result = playRound(sc, wager);
            points += result;

            System.out.println("Updated Points: " + points);
        }

        if (points <= 0) {
            System.out.println("Game Over! You ran out of points.");
        }

        System.out.println("Final Points: " + points);
        System.out.println("===== GAME END =====");

        sc.close();
    }
}