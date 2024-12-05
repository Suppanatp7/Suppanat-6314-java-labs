public class RockPaperScissors {

    public enum Choice {
        ROCK, PAPER, SCISSORS;
    }   
     public static void main(String[] args) {
        // Validate the number of arguments
        if (args.length != 2) {
            System.out.println("Error: This program requires exactly two arguments.");
            return;
        }

        try {
            Choice player1Choice = Choice.valueOf(args[0].toUpperCase());
            Choice player2Choice = Choice.valueOf(args[1].toUpperCase());
            System.out.println("Player 1 chose: " + player1Choice);
            System.out.println("Player 2 chose: " + player2Choice);
            String result = determineWinner(player1Choice, player2Choice);
            System.out.println(result);

        } catch (IllegalArgumentException e) {
            // error if invalid choices
            System.out.println("Error: Invalid choice. Valid choices are 'rock', 'paper', or 'scissors'.");
        }
    }

    private static String determineWinner(Choice player1Choice, Choice player2Choice) {
        if (player1Choice == player2Choice) {
            return "It's a tie!";
        }

        switch (player1Choice) {
            case ROCK:
                return (player2Choice == Choice.SCISSORS) ? "Player 1 wins!" : "Player 2 wins!";
            case PAPER:
                return (player2Choice == Choice.ROCK) ? "Player 1 wins!" : "Player 2 wins!";
            case SCISSORS:
                return (player2Choice == Choice.PAPER) ? "Player 1 wins!" : "Player 2 wins!";
            default:
                return "Error: Unexpected game state.";
        }
    }
}
