package piyayotai.suppanat.lab6;

import java.util.Scanner;

public class GuessGameV2 extends GuessGame {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void configureGame(int min, int max, int maxTries) {
        // Validate min and max
        while (max < min) {
            System.out.println("Invalid input: max must be greater than or equal to min.");
            System.out.print("Enter the min value: ");
            min = scanner.nextInt();
            System.out.print("Enter the max value: ");
            max = scanner.nextInt();
        }

        // Validate maxTries
        while (maxTries <= 0) {
            System.out.println("Invalid input: maxTries must be greater than 0.");
            System.out.print("Enter the maximum number of tries: ");
            maxTries = scanner.nextInt();
        }

        super.configureGame(min, max, maxTries); // Call the original method
    }

    @Override
    public boolean playSingleGame() {
        System.out.println("Welcome to the Number Guessing Game V2!");
        generateAnswer();

        while (attempts < maxTries) {
            attempts++;
            System.out.print("Enter an integer between " + min + " and " + max + ": ");
            int playerGuess = scanner.nextInt();

            // Validate the guess
            if (playerGuess < min || playerGuess > max) {
                System.out.println("Invalid input: guess must be between " + min + " and " + max + ".");
                attempts--; // Do not count invalid attempts
                continue;
            }

            if (playerGuess == answer) {
                System.out.println("Congratulations! You guessed the correct number in " + attempts + " tries.");
                return true;
            } else if (playerGuess > answer) {
                System.out.println("Try a lower number!");
            } else {
                System.out.println("Try a higher number!");
            }
        }

        System.out.println("Sorry, you've used all your attempts. The correct answer was " + answer + ".");
        System.out.println("Better luck next time.");
        return false;
    }

    @Override
    public String toString() {
        return "Game Configuration: [Min: " + min + ", Max: " + max + ", Max Tries: " + maxTries + ", Attempts: " + attempts + "]";
    }
}
