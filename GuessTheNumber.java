import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int wins = 0, rounds = 0;
        String playAgain;

        System.out.println("=====================================");
        System.out.println("      WELCOME TO GUESS THE NUMBER    ");
        System.out.println("=====================================");

        do {
            rounds++;
            int secret = random.nextInt(MAX - MIN + 1) + MIN;
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + rounds + ": I'm thinking of a number between "
                    + MIN + " and " + MAX + ".");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts. Good luck!");

            while (attempts < MAX_ATTEMPTS) {
                System.out.print("\nAttempt " + (attempts + 1) + "/" + MAX_ATTEMPTS + " - Enter your guess: ");
                int guess;
                try {
                    guess = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a whole number.");
                    scanner.next(); // discard bad input
                    continue;
                }

                if (guess < MIN || guess > MAX) {
                    System.out.println("Please guess between " + MIN + " and " + MAX + ".");
                    continue;
                }

                attempts++;

                if (guess == secret) {
                    System.out.println("Correct! You guessed it in " + attempts + " attempt(s)!");
                    guessedCorrectly = true;
                    wins++;
                    break;
                } else if (guess < secret) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nOut of attempts! The number was " + secret + ".");
            }

            System.out.println("Score: " + wins + " win(s) out of " + rounds + " round(s).");
            System.out.print("\nPlay again? (yes/no): ");
            playAgain = scanner.next();

        } while (playAgain.equalsIgnoreCase("yes") || playAgain.equalsIgnoreCase("y"));

        System.out.println("\nThanks for playing! Final score: " + wins + "/" + rounds);
        scanner.close();
    }
}
