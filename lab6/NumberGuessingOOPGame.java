package piyayotai.suppanat.lab6;
import java.util.Scanner;


public class NumberGuessingOOPGame {
    private GuessGame game;
    private Scanner scanner;

    public NumberGuessingOOPGame() {
        this.game = new GuessGame();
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
    }

    public void playGames() {
        boolean continuePlaying = true;

        while (continuePlaying) {
            boolean result = this.game.playSingleGame();

            System.out.print("Do you want to play again? (Y/n): ");
            String response = scanner.next();

            if (!response.equalsIgnoreCase("y")) {
                System.out.println("Thank you for playing the Number Guessing Game! ");
                continuePlaying = false;
            }
            if (continuePlaying){
                configure();
            }
        }
        scanner.close();
    }
    public static void main(String[] args) {
        NumberGuessingOOPGame program = new NumberGuessingOOPGame();
        program.configure();
        program.playGames();
    }
}
