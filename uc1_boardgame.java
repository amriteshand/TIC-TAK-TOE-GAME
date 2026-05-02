import java.util.*;

public class uc1_boardgame {

    // Board size
    private static final int BOARD_SIZE = 20;

    // Players
    static class Player {
        String name;
        int position;

        Player(String name) {
            this.name = name;
            this.position = 0;
        }
    }

    // Dice roll
    public static int rollDice() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }

    // Move player
    public static void movePlayer(Player player, int diceValue) {
        if (player.position + diceValue <= BOARD_SIZE) {
            player.position += diceValue;
        }
    }

    // Check winner
    public static boolean checkWinner(Player player) {
        return player.position == BOARD_SIZE;
    }

    // Display board
    public static void displayBoard(Player p1, Player p2) {
        for (int i = 0; i <= BOARD_SIZE; i++) {
            if (i == p1.position && i == p2.position) {
                System.out.print("[B] "); // Both
            } else if (i == p1.position) {
                System.out.print("[1] ");
            } else if (i == p2.position) {
                System.out.print("[2] ");
            } else {
                System.out.print("[ ] ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        boolean gameOver = false;

        System.out.println("=== BOARD GAME START ===");

        while (!gameOver) {

            // Player 1 turn
            System.out.println("\n" + player1.name + " turn. Press Enter to roll dice...");
            sc.nextLine();
            int dice1 = rollDice();
            System.out.println("Dice: " + dice1);

            movePlayer(player1, dice1);
            displayBoard(player1, player2);

            if (checkWinner(player1)) {
                System.out.println(player1.name + " WINS!");
                break;
            }

            // Player 2 turn
            System.out.println("\n" + player2.name + " turn. Press Enter to roll dice...");
            sc.nextLine();
            int dice2 = rollDice();
            System.out.println("Dice: " + dice2);

            movePlayer(player2, dice2);
            displayBoard(player1, player2);

            if (checkWinner(player2)) {
                System.out.println(player2.name + " WINS!");
                break;
            }
        }

        sc.close();
    }
}
