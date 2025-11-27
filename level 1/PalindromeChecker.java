import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Palindrome Checker =====");
        System.out.print("Enter a word or phrase: ");

        // Read the entire line of input from the user (including spaces)
        String input = sc.nextLine();
        
        // Step 1 & 2: Clean the string
        String cleanedString = cleanString(input);

        // Step 3: Check if it's a palindrome
        boolean isPalindrome = checkPalindrome(cleanedString);

        // Step 4: Display Result
        System.out.println("\nOriginal Input: \"" + input + "\"");
        
        if (isPalindrome) {
            System.out.println("Result: This is a PALINDROME.");
        } else {
            System.out.println("Result: This is NOT a palindrome.");
        }

        sc.close();
    }

    /**
     * Cleans the input string by converting it to lowercase and removing 
     * all non-alphanumeric characters.
     * @param input The original string from the user.
     * @return The processed string ready for palindrome check.
     */
    public static String cleanString(String input) {
        // Convert to lowercase (case-insensitive check)
        String lowercaseInput = input.toLowerCase();

        // Remove all non-alphanumeric characters (spaces, punctuation, etc.)
        // [^a-z0-9] is a regular expression that matches any character 
        // that is NOT a lowercase letter or a digit.
        String cleaned = lowercaseInput.replaceAll("[^a-z0-9]", "");

        return cleaned;
    }
    
    /**
     * Checks if the cleaned string is a palindrome by comparing it to its reverse.
     * @param cleanedString The string containing only lowercase alphanumeric characters.
     * @return true if it's a palindrome, false otherwise.
     */
    public static boolean checkPalindrome(String cleanedString) {
        // Use the StringBuilder class to easily reverse the string
        String reversedString = new StringBuilder(cleanedString)
                                .reverse()
                                .toString();

        // Compare the cleaned string to the reversed string
        return cleanedString.equals(reversedString);
    }
}