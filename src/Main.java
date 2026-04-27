import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        String playAgain = "Y";

        do {
            // Initial roll
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int roll = die1 + die2;

            System.out.println("\n--- New Game ---");
            System.out.println("First roll: Die 1 = " + die1 + " | Die 2 = " + die2 + " | Sum = " + roll);

            // Case i: Craps out
            if (roll == 2 || roll == 3 || roll == 12) {
                System.out.println("CRAPS! You crapped out with " + roll + "! You lose!");

                // Case ii: Natural win
            } else if (roll == 7 || roll == 11) {
                System.out.println("NATURAL! You rolled " + roll + "! You win!");

                // Case iii: Point established
            } else {
                int point = roll;
                System.out.println("The point is: " + point + "! Keep rolling!");

                boolean gameOver = false;
                while (!gameOver) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    roll = die1 + die2;

                    System.out.println("Roll: Die 1 = " + die1 + " | Die 2 = " + die2 + " | Sum = " + roll);

                    if (roll == point) {
                        System.out.println("You made the point of " + point + "! You win!");
                        gameOver = true;
                    } else if (roll == 7) {
                        System.out.println("Rolled a 7! You lose!");
                        gameOver = true;
                    } else {
                        System.out.println("Trying for point " + point + "...");
                    }
                }
            }

            // Ask to play again
            System.out.print("\nPlay again? (Y/N): ");
            playAgain = in.nextLine().toUpperCase();

        } while (playAgain.equals("Y"));

        System.out.println("Thanks for playing! Goodbye!");
    }
}