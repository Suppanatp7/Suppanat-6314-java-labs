package piyayotai.suppanat.lab6;
import java.util.Scanner;

public class GuessGame {
    protected int min;
    protected int max;
    protected int maxTries;
    protected int answer;
    protected int attempts;

    public GuessGame() {
        this.min = 1;
        this.max = 100;
        this.maxTries = 5;
    }

    public GuessGame(int min, int max, int maxTries) {
        this.min = min;
        this.max = max;
        this.maxTries = maxTries;
    }

    public int getMin() {
        return min;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getMaxTries() {
        return maxTries;
    }

    public void setMaxTries(int maxTries) {
        this.maxTries = maxTries;
    }

    public void configureGame(int min, int max, int maxTries) {
        setMin(min);
        setMax(max);
        setMaxTries(maxTries);
    }

    public void generateAnswer() {
        answer = min + (int) (Math.random() * ((max - min) + 1));
        attempts = 0;
    }

    public boolean playSingleGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the number guessing game!");
        generateAnswer();

        while (attempts < maxTries) {
            attempts++;
            System.out.print("Enter an integer between " + min + " and " + max + ": ");
            int playerGuess = scanner.nextInt();

            if (playerGuess == answer) {
                System.out.println("Congratulations! You guessed the correct number in " + attempts + " tries.");
                return true;
            } else if (playerGuess > answer) {
                System.out.println("Try a lower number!");
            } else {
                System.out.println("Try a higher number!");
            }
        }

        System.out.println("Sorry, you've used all your attemps. The correct answer was " + answer + ".");
        System.out.println("Better luck next time");
        return false;
    }
}

