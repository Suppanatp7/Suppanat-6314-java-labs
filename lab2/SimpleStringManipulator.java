/**
Suppanat Piyayotai
673040631-4
 */

 public class SimpleStringManipulator {
        public static void main(String[] args) {
        // Validate the number of arguments
        if (args.length != 2) {
            System.err.println("Error: This program need 2 arguments.");
            return;
        }

        // Validate that both strings have at least one character
        String firstString = args[0];
        String secondString = args[1];
        if (firstString.isEmpty() || secondString.isEmpty()) {
            System.err.println("Error: Both arguments must be non-empty strings.");
            return;
        }

        // Process the first string
        char firstChar = firstString.charAt(0);
        if (isVowel(firstChar)) {
            firstString = Character.toUpperCase(firstChar) + firstString.substring(1);
        } else {
            firstString = Character.toLowerCase(firstChar) + firstString.substring(1);
        }

        // Process the second string
        char lastChar = secondString.charAt(secondString.length() - 1);
        if (isConsonant(lastChar)) {
            secondString = secondString.substring(0, secondString.length() - 1) + Character.toUpperCase(lastChar);
        } else {
            secondString = secondString.substring(0, secondString.length() - 1) + Character.toLowerCase(lastChar);
        }

        // Concatenate the modified strings
        String resultString = firstString + secondString;

        // Display the results
        System.out.println("first Strings: \"" + args[0]);
        System.out.println("Second Strings: \"" + args[1]);
        System.out.println("Resulting String: \"" + resultString + "\"");
    }
    private static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    private static boolean isConsonant(char ch) {
        ch = Character.toLowerCase(ch);
        return Character.isLetter(ch) && !isVowel(ch);
    }
}
