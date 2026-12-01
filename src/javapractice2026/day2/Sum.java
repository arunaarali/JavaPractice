package javapractice2026.day2;

import java.util.Scanner;

/**
 * 2. Write a Java program to print the sum of two numbers.
 * Test Data:
 * 74 + 36
 * Expected Output :
 * 110
 */
public class Sum {

    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int a = scanner.nextInt();

        System.out.print("Enter 2nd number: ");
        int b = scanner.nextInt();

        int sum = 0;
        sum = a + b;

        System.out.println("Sum of " + a + " and " +b+ " = " + (a+b));
    }
}
