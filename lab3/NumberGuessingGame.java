
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        int min = 1;
        int max = 10;
        int attemp = 0;
        int answer = min + (int) (Math.random() * ((max - min) + 1));
        System.out.println("Welcome to  a number guessing game!");
        Scanner scanner = new Scanner(System.in);

        while (attemp < 5) {
            attemp++;
            System.out.print("Enter integer between " + min + " and " + max + ":");
            int playerguess = scanner.nextInt();
            if (playerguess == answer) {
                System.out.println("congratulations");
                if (attemp == 1) {
                    System.out.println("you have tried " + attemp + " time");
                } else {
                    System.out.println("you have tried " + attemp + " times");
                }
                break;
            } else if (playerguess > answer) {
                System.out.println("Try a lower number!");
            } else if (playerguess < answer) {
                System.out.println("Try a higher number!");
            }
        }
        if (attemp == 5) {
            System.out.println("You have tried " + attemp + " times." + " You ran out of guess");
            System.out.println("The answer is " + answer);
        }
        scanner.close();
    }
}
