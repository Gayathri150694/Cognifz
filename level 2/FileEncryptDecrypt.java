import java.io.*;
import java.util.Scanner;

public class FileEncryptDecrypt {   private static final int SHIFT_KEY = 3; // You can change this

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== FILE ENCRYPTION / DECRYPTION TOOL ====");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter input file path: ");
        String inputPath = scanner.nextLine();

        System.out.print("Enter output file path: ");
        String outputPath = scanner.nextLine();

        try {
            if (choice == 1) {
                encryptFile(inputPath, outputPath);
                System.out.println("File encrypted successfully!");
            } else if (choice == 2) {
                decryptFile(inputPath, outputPath);
                System.out.println("File decrypted successfully!");
            } else {
                System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }

    // Encrypts file using simple character shift
    private static void encryptFile(String inputFile, String outputFile) throws IOException {
        processFile(inputFile, outputFile, SHIFT_KEY);
    }

    // Decrypts file using reverse shift
    private static void decryptFile(String inputFile, String outputFile) throws IOException {
        processFile(inputFile, outputFile, -SHIFT_KEY);
    }

    // Shared logic to process encryption or decryption
    private static void processFile(String inputFile, String outputFile, int shift) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

        int character;
        while ((character = reader.read()) != -1) {
            char shiftedChar = (char) (character + shift);
            writer.write(shiftedChar);
        }

        reader.close();
        writer.close();
    }
}
