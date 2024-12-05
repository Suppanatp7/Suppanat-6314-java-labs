package suppanat.lab2;

public class Dealer {
        public static void main(String[] args) {
            if (args.length != 3) {
                System.err.println("Error: Invalid number of arguments. Please provide exactly three arguments.");
            }
            String name = args[0];
            String client = args[1];
            String gender = args[2];
            

    System.out.println("The Dealer's name: " + name );
    System.out.println("Number of clients: "+ client);
    System.out.println("Gender: "+ gender);
    }
}