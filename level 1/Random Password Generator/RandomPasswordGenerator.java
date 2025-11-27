import java.security.SecureRandom;
import java.util.Scanner;

public class RandomPasswordGenerator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();
        StringBuilder allChars = new StringBuilder();
        StringBuilder password = new StringBuilder();
        int length = 0;
        
        System.out.println("===== Random Password Generator (Concise) =====");
        
        // --- 1. Get Password Length (Simplified Input) ---
        System.out.print("Enter password length (min 6, default 12): ");
        try {
            length = sc.nextInt();
            if (length < 6) length = 12;
        } catch (Exception e) {
            length = 12; // Use default if invalid input
        }
        sc.nextLine(); // Consume newline

        // --- 2. Get Preferences and Build Master Set ---
        System.out.print("Include lowercase (Y/N)? ");
        if (sc.nextLine().trim().toUpperCase().startsWith("Y")) {
            allChars.append("abcdefghijklmnopqrstuvwxyz");
        }
        
        System.out.print("Include uppercase (Y/N)? ");
        if (sc.nextLine().trim().toUpperCase().startsWith("Y")) {
            allChars.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        }
        
        System.out.print("Include numbers (Y/N)? ");
        if (sc.nextLine().trim().toUpperCase().startsWith("Y")) {
            allChars.append("0123456789");
        }
        
        System.out.print("Include special characters (Y/N)? ");
        if (sc.nextLine().trim().toUpperCase().startsWith("Y")) {
            allChars.append("!@#$%^&*()-_+=<>?");
        }

        String masterChars = allChars.toString();
        
        // --- 3. Generate Password ---
        if (masterChars.isEmpty()) {
            System.out.println("Error: No character types selected.");
        } else {
            for (int i = 0; i < length; i++) {
                int randomIndex = random.nextInt(masterChars.length());
                password.append(masterChars.charAt(randomIndex));
            }

            System.out.println("\n--- Result ---");
            System.out.println("Generated Password: " + password.toString());
            System.out.println("Password Length: " + length);
        }

        sc.close();
    }
}