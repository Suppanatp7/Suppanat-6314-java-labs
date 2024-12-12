import java.util.Scanner;
public class NumberGuessingGames {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //min value answer
        int min;
        while (true) {
            System.out.print("Enter the min value: ");
            min = scanner.nextInt();
            break;
        }

        //max value answer
        int max;
        while (true) {
            System.out.print("Enter the max value: ");
            max = scanner.nextInt();
            if (max >= min) {
                break;
            } else {
                System.out.println("The max value must be at least equal to the min value.");
            }
        }

        //maximum number of tries
        int maxTries;
        while (true) {
            System.out.print("Enter the maximum number of tries: ");
            maxTries = scanner.nextInt();
            if (maxTries > 0) {
                break;
            } else {
                System.out.println("The maximum number of tries must be greater than 0.");
            }
        }

        boolean playAgain;
        do {
            //random answer in the range
            int answer = min + (int) (Math.random() * ((max - min) + 1));
            System.out.println("Welcome to a number guessing game!");

            int attempts = 0;
            boolean guessedCorrectly = false;

            while (attempts < maxTries) {
                attempts++;
                System.out.print("Enter an integer between " + min + " and " + max + ": ");
                int playerGuess = scanner.nextInt();

                if (playerGuess == answer) {
                    System.out.println("Congratulations!");
                    System.out.println("You have tried " + attempts + (attempts == 1 ? " time." : " times."));
                    guessedCorrectly = true;
                    break;
                } else if (playerGuess > answer) {
                    System.out.println("Try a lower number!");
                } else {
                    System.out.println("Try a higher number!");
                }
            }

            //player fail
            if (!guessedCorrectly) {
                System.out.println("You have tried " + attempts + " times. You ran out of guesses.");
                System.out.println("The answer is " + answer);
            }

            // Ask if the user wants to play again
            System.out.print("Want to play again (Y or y): ");
            char response = scanner.next().charAt(0);
            playAgain = (response == 'Y' || response == 'y');

        } while (playAgain);

        System.out.println("Thank you for playing our games. Bye!");
        scanner.close();
    }
}
