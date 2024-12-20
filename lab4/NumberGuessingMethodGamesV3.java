package piyayotai.suppanat;
import java.util.ArrayList;
import java.util.Scanner;

public class NumberGuessingMethodGamesV3 {
    static int min;
    static int max;
    static int maxTries;
    static int answer;
    static int[] guesses; // Array to store guesses
    static int totalGamesPlayed = 0;
    static int totalGamesWon = 0;
    static ArrayList<Integer> gameLog = new ArrayList<>(); // Stores the number of guesses for each game
    static Scanner scanner = new Scanner(System.in);

    public static void configure() {
        System.out.print("Enter the min value: ");
        min = scanner.nextInt();

        System.out.print("Enter the max value: ");
        max = scanner.nextInt();

        while (max < min) {
            System.out.println("The max value must be at least equal to the min value.");
            System.out.print("Enter the max value again: ");
            max = scanner.nextInt();
        }

        System.out.print("Enter the maximum number of tries: ");
        maxTries = scanner.nextInt();

        while (maxTries <= 0) {
            System.out.println("The maximum number of tries must be greater than 0");
            System.out.print("Enter the maximum number of tries again: ");
            maxTries = scanner.nextInt();
        }

        guesses = new int[maxTries]; // Initialize guesses array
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
            System.out.print("Enter an integer between " + min + " and " + max + ": ");
            int playerguess = scanner.nextInt();

            guesses[attempt] = playerguess; // Store guess
            attempt++;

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

        // Record game log
        gameLog.add(attempt);
        totalGamesPlayed++;
        if (guessedCorrectly) {
            totalGamesWon++;
        }
    }

    public static void displayGuessesLoop(int totalTries) {
        while (true) {
            System.out.print("Enter 'a' to list all guesses, 'g' for a specific guess, or any other key to quit: ");
            char choice = scanner.next().charAt(0);

            if (choice == 'a') {
                for (int i = 0; i < totalTries; i++) {
                    System.out.println("Guess " + (i + 1) + ": " + guesses[i]);
                }
            } else if (choice == 'g') {
                System.out.print("Enter the guess number: ");
                int guessNumber = scanner.nextInt();
                if (guessNumber > 0 && guessNumber <= totalTries) {
                    System.out.println("Guess " + guessNumber + ": " + guesses[guessNumber - 1]);
                } else {
                    System.out.println("Invalid guess number.");
                }
            } else {
                break; // Exit loop
            }
        }
    }

    public static void displayGameLog() {
        System.out.print("Game log:");
        for (int i = 0; i < gameLog.size(); i++) {
            int guessesInGame = gameLog.get(i);
            boolean won = guessesInGame <= maxTries;
            System.out.println("Answer: " + answer + ", Guesses: " + guessesInGame + ", Win: " + won);
        }
    }

    public static void displayAllGamesStats() {
        System.out.println("===== All Games Stats =====");
        System.out.println("Total games played: " + totalGamesPlayed);
        System.out.println("Total games win: " + totalGamesWon);
        System.out.println("Win ratio: " + (totalGamesPlayed == 0 ? 0 : (totalGamesWon * 100.0 / totalGamesPlayed)) + "%");
        System.out.println("Average number of guesses per game: " + (gameLog.isEmpty() ? 0 : gameLog.stream().mapToInt(Integer::intValue).average().orElse(0.0)));
        System.out.println("High score (the lowest number of guesses): " + (gameLog.isEmpty() ? 0 : gameLog.stream().mapToInt(Integer::intValue).min().orElse(0)));
    }

    public static void playGames() {
        boolean continuePlaying = true;
        do {
            playGame();
            int totalTries = 0;

            // Count total guesses made
            for (int guess : guesses) {
                if (guess == 0) break;
                totalTries++;
            }

            displayGuessesLoop(totalTries); // Ask user for 'a', 'g', or quit
            displayGameLog();

            // Ask if they want to play again
            System.out.print("Want to play again (Y or y): ");
            String response = scanner.next();

            if (!response.equalsIgnoreCase("y")) {
                System.out.println("Thank you for playing our games. Bye!");
                displayAllGamesStats();
                continuePlaying = false;
            }
        } while (continuePlaying);
    }

    public static void main(String[] args) {
        configure();
        playGames();
        displayGuessesLoop(0);
        scanner.close();
    }
}
