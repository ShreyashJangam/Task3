package org.studyeasy;

import java.util.Scanner;

/**
 * StudentResultSystem
 * Console-based system to process student results
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Result Processing System ===");

            // Read marks with validation
            int marks = readMarks(scanner);

            // Calculate percentage
            double percentage = calculatePercentage(marks);

            // Get grade using control flow
            char grade = calculateGrade(percentage);

            // Display result
            displayResult(marks, percentage, grade);

            // Ask user whether to continue
            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = scanner.next();

            if (choice.equalsIgnoreCase("no")) {
                System.out.println("Exiting system. Thank you!");
                break; // exits loop
            }
        }

        scanner.close();
    }

    /**
     * Reads and validates marks
     */
    public static int readMarks(Scanner scanner) {
        int marks;

        while (true) {
            System.out.print("Enter student marks (0–100): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next(); // discard invalid input
                continue; // skip current iteration
            }

            marks = scanner.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                continue;
            }

            break; // valid input
        }

        return marks;
    }

    /**
     * Calculates percentage
     */
    public static double calculatePercentage(int marks) {
        return marks; // assuming marks out of 100
    }

    /**
     * Calculates grade using if-else and switch
     */
    public static char calculateGrade(double percentage) {
        char grade;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 60) {
            grade = 'C';
        } else if (percentage >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Switch used for additional message logic
        switch (grade) {
            case 'A':
                System.out.println("Excellent performance!");
                break;
            case 'B':
                System.out.println("Very good performance!");
                break;
            case 'C':
                System.out.println("Good performance!");
                break;
            case 'D':
                System.out.println("Needs improvement!");
                break;
            case 'F':
                System.out.println("Failed. Better luck next time!");
                break;
            default:
                break;
        }

        return grade;
    }

    /**
     * Displays final result
     */
    public static void displayResult(int marks, double percentage, char grade) {
        System.out.println("\n--- Final Result ---");
        System.out.printf("Marks: %d/100\n", marks);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);
    }
}
