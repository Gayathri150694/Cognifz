import java.util.InputMismatchException;
import java.util.Scanner;

public class TemperatureConverter {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double temperature = 0.0;
        char unit = ' ';

        System.out.println("===== Temperature Converter =====");
        
        // --- Input Handling for Temperature ---
        try {
            System.out.print("Enter temperature value: ");
            temperature = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a number for the temperature.");
            sc.close();
            return; // Exit the program on invalid temperature
        }
        
        // --- Input Handling for Unit ---
        System.out.print("Enter the unit (C for Celsius, F for Fahrenheit): ");
        // Ensure there is more input to read after the double
        if (sc.hasNext()) { 
            unit = sc.next().toUpperCase().charAt(0);
        } else {
             // Fallback if somehow there's no more input, though rare
            System.out.println("No unit entered. Exiting.");
            sc.close();
            return;
        }

        double convertedTemp;
        
        if (unit == 'C') {
            // Formula: F = (C * 9/5) + 32
            // **FIXED**: Using 9.0/5.0 to enforce floating-point division (1.8)
            convertedTemp = (temperature * 9.0 / 5.0) + 32;
            System.out.printf("%.2f°C is equal to %.2f°F%n", temperature, convertedTemp);
            
        } else if (unit == 'F') {
            // Formula: C = (F - 32) * 5/9
            // **FIXED**: Using 5.0/9.0 to enforce floating-point division (approx 0.555)
            convertedTemp = (temperature - 32) * 5.0 / 9.0;
            System.out.printf("%.2f°F is equal to %.2f°C%n", temperature, convertedTemp);
            
        } else {
            System.out.println("Invalid unit! Please enter C or F.");
        }
        
        sc.close();
    }
}