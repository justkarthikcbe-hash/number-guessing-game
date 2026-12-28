import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("--- Welcome to the Number Guessing Game! ---");

        int maxNum = 100;
        int maxAttempts = 7;

        // Step 5: Difficulty Levels with custom ranges and attempt limits
        while (true) {
            System.out.println("\nChoose a difficulty level:");
            System.out.println("1. Easy (1 to 50, 10 attempts)");
            System.out.println("2. Medium (1 to 100, 7 attempts)");
            System.out.println("3. Hard (1 to 500, 9 attempts)");
            System.out.print("Enter 1, 2, or 3: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                maxNum = 50;
                maxAttempts = 10;
                break;
            } else if (choice.equals("2")) {
                maxNum = 100;
                maxAttempts = 7;
                break;
            } else if (choice.equals("3")) {
                maxNum = 500;
                maxAttempts = 9;
                break;
            } else {
                System.out.println("Invalid choice. Please type 1, 2, or 3.");
            }
        }

        // Step 1: Pick a random number from 1 to maxNum
        int secretNumber = random.nextInt(maxNum) + 1;
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("\nI have picked a number between 1 and " + maxNum + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it!\n");

        // Step 2: Loop until the player guesses it or runs out of attempts
        while (attempts < maxAttempts) {
            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Enter your guess: ");
            int guess;

            // Step 4: Handle non-number input without crashing
            try {
                guess = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("That is not a valid number! Please enter digits only.\n");
                scanner.next(); // Clear the invalid input from scanner buffer
                continue;
            }

            // Step 3: Count valid attempts
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too Low!\n");
            } else if (guess > secretNumber) {
                System.out.println("Too High!\n");
            } else {
                System.out.println("Congratulations! You guessed " + secretNumber + " in " + attempts + " attempts!");
                hasWon = true;
                break;
            }
        }

        // If the player ran out of attempts without winning
        if (!hasWon) {
            System.out.println("Game Over! You ran out of attempts. The number was " + secretNumber + ".");
        }

        scanner.close();
    }
}
