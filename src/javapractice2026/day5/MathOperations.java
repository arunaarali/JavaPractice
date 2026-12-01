package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to Menu driven program using switch statement ( Find addition, subtraction, multiplication and division of to integer numbers )
 */
public class MathOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input 1st number: ");
        int a = scanner.nextInt();

        System.out.println("Input 2nd number");
        int b = scanner.nextInt();

        // Display the menu
        System.out.println("\n--- Calculator Menu ---");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter your choice (1-4): ");
        int choice = scanner.nextInt();

        // Perform operation based on user choice
        switch (choice) {
            case 1:
                System.out.println("Result: " + (a + b));
                break;
            case 2:
                System.out.println("Result: " + (a - b));
                break;
            case 3:
                System.out.println("Result: " + (a * b));
                break;
            case 4:
                if (b != 0) {
                    // Cast to double for accurate decimal division
                    System.out.println("Result: " + ((double) a / b));
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid choice! Please select between 1 and 4.");
        }

        scanner.close();
    }

    }

