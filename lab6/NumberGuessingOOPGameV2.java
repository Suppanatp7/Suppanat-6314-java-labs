package piyayotai.suppanat.lab6;

import java.util.Scanner;

public class NumberGuessingOOPGameV2 {
    private GuessGameV2 game;
    private Scanner scanner;

    public NumberGuessingOOPGameV2() {
        this.game = new GuessGameV2();
        this.scanner = new Scanner(System.in);
    }

    public void configure() {
        System.out.print("Enter the min value: ");
        int min = scanner.nextInt();

        System.out.print("Enter the max value: ");
        int max = scanner.nextInt();

        System.out.print("Enter the maximum number of tries: ");
        int maxTries = scanner.nextInt();

        game.configureGame(min, max, maxTries);
        System.out.println(game.toString()); // Display game configuration
    }

    public void playGames() {
        boolean continuePlaying = true;

        while (continuePlaying) {
            boolean result = game.playSingleGame();

            System.out.print("Do you want to play again? (y/n): ");
            String response = scanner.next();

            if (!response.equalsIgnoreCase("y")) {
                System.out.println("Thank you for playing the Number Guessing Game V2!");
                continuePlaying = false;
            } else {
                configure();
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        NumberGuessingOOPGameV2 program = new NumberGuessingOOPGameV2();
        program.configure();
        program.playGames();
    }
}
