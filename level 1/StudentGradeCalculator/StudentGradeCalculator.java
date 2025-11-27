import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numGrades = 0;
        double sumGrades = 0.0;
        
        System.out.println("===== Student Grade Calculator =====");
        
        // 1. Get the number of grades/subjects
        try {
            System.out.print("Enter the number of grades to calculate: ");
            numGrades = sc.nextInt();
            
            if (numGrades <= 0) {
                System.out.println("The number of grades must be a positive whole number.");
                sc.close();
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a whole number for the count.");
            sc.close();
            return;
        }
        
        // 2. & 3. Input each grade and calculate the sum
        for (int i = 1; i <= numGrades; i++) {
            try {
                System.out.printf("Enter grade for Subject %d: ", i);
                double grade = sc.nextDouble();
                
                // Add the grade to the running total
                sumGrades += grade; 
                
            } catch (InputMismatchException e) {
                // If a non-numeric grade is entered
                System.out.println("Invalid input. Please enter a number for the grade.");
                // Consume the invalid token to avoid an infinite loop
                sc.next(); 
                // Decrement i to re-enter the grade for the current subject
                i--;
            }
        }
        
        // 4. & 5. Calculate and display the average
        if (numGrades > 0) {
            double averageGrade = sumGrades / numGrades;
            
            System.out.println("\n--- Results ---");
            System.out.printf("Total Grades Sum: %.2f%n", sumGrades);
            System.out.printf("Average Grade: %.2f%n", averageGrade);
        } else {
            // This case should be handled by the initial check, but included for completeness.
            System.out.println("No grades were entered, cannot calculate the average.");
        }
        
        sc.close();
    }
}