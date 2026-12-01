package javapractice2026.day6;

import java.util.Scanner;

/*
22. Write a Java program to display Pascal's triangle.

Test Data
Input number of rows: 5
Expected Output :

Input number of rows: 5
      1
     1 1
    1 2 1
   1 3 3 1
  1 4 6 4 1
 */
public class PascalPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();

        for (int i = 0; i < rows; i++) {
            // Print leading spaces to center the triangle
            for (int space = 0; space < rows - i - 1; space++) {
                System.out.print(" ");
            }

            int number = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");
                // Calculate the next value in the row using binomial coefficient formula
                number = number * (i - j) / (j + 1);
            }
            System.out.println();
        }

        scanner.close();
    }
}
