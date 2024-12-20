package piyayotai.suppanat;
import java.util.Scanner;

public class NumberGuessingMethodGames {
    static int min;
    static int max;
    static int maxTries;
    static int answer;
    static Scanner scanner = new Scanner(System.in);

    public static void configure() {
        System.out.print("Enter the min value: ");
        min = scanner.nextInt();

        System.out.print("Enter the max value: ");
        max = scanner.nextInt();

        // Ensure max is greater than or equal to min
        while (max < min) {
            System.out.println("The max value must be at least equal to the min value.");
            System.out.print("Enter the max value again: ");
            max = scanner.nextInt();
        }

        System.out.print("Enter the maximum number of tries: ");
        maxTries = scanner.nextInt();

        // Ensure maxTries is greater than 0
        while (maxTries < 0) {
            System.out.println("The maximum number of tries must be greater than 0");
            System.out.print("Enter the maximum number of tries again: ");
            maxTries = scanner.nextInt();
        }
    }

    public static void genAnswer() {
        answer = min + (int) (Math.random() * ((max - min) + 1));
    }

    public static void playGame() {
        genAnswer();
        int attempt = 0;
        boolean guessedCorrectly = false;
        System.out.println("Welcome to the number guessing game!");

        while (attempt < maxTries) {
            attempt++;
            System.out.print("Enter an integer between " + min + " and " + max + ": ");
            int playerguess = scanner.nextInt();

            if (playerguess == answer) {
                System.out.println("Congratulations!");
                System.out.println("You have tried " + attempt + " times.");
                guessedCorrectly = true;
                break;
            } else if (playerguess > answer) {
                System.out.println("Try a lower number!");
            } else {
                System.out.println("Try a higher number!");
            }
        }

        if (!guessedCorrectly) {
            System.out.println("You have tried " + maxTries + " times. You ran out of guesses.");
            System.out.println("The answer is " + answer);
        }
    }

    public static void playGames() {
        boolean continuePlaying = true;
        do {
            playGame();
            String response;

            // Loop until a valid response is given
            System.out.print("Want to play again (Y or y): ");
            response = scanner.next();

            // Check if response is 'Y' or 'y'
            if (response.equalsIgnoreCase("y")) {
                continuePlaying = true;
            } else {
                System.out.println("Thank you for playing our games. Bye!");
                continuePlaying = false;
            }
        } while (continuePlaying);

    }
    public static void main(String[] args) {
        configure();
        playGames();
        scanner.close();
    }
}
