import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    // I'm using a Scanner to read what the user types
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        int totalScore = 0;
        int roundsWon = 0;
        char playAgain;

        System.out.println("====================================");
        System.out.println("   Welcome to the Number Game!     ");
        System.out.println("====================================");

        // Keep playing rounds until the user says no
        do {
            boolean won = playOneRound();
            if (won) {
                roundsWon++;
                totalScore += 10; // give points for winning
            }

            System.out.print("\nDo you want to play another round? (y/n): ");
            playAgain = input.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

        // Show final score at the end
        System.out.println("\n========== GAME OVER ==========");
        System.out.println("Rounds Won  : " + roundsWon);
        System.out.println("Total Score : " + totalScore);
        System.out.println("Thanks for playing! See you next time :)");
    }

    // This method handles one full round of the game
    static boolean playOneRound() {

        int secretNumber = random.nextInt(100) + 1; // picks a number from 1 to 100
        int maxAttempts = 7;
        int attemptsUsed = 0;
        boolean guessedCorrectly = false;

        System.out.println("\nI'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess it. Good luck!\n");

        while (attemptsUsed < maxAttempts) {

            System.out.print("Enter your guess: ");
            int userGuess = input.nextInt();
            attemptsUsed++;

            if (userGuess == secretNumber) {
                System.out.println("Correct! You got it in " + attemptsUsed + " attempt(s)!");
                guessedCorrectly = true;
                break;

            } else if (userGuess < secretNumber) {
                System.out.println("Too low! Try a bigger number.");

            } else {
                System.out.println("Too high! Try a smaller number.");
            }

            int remaining = maxAttempts - attemptsUsed;
            if (remaining > 0) {
                System.out.println("Attempts left: " + remaining);
            }
        }

        // If user ran out of attempts without guessing
        if (!guessedCorrectly) {
            System.out.println("Oops! You've used all your attempts.");
            System.out.println("The number was: " + secretNumber);
        }

        return guessedCorrectly;
    }
}
