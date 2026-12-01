package javapractice2026.day2;

/*
15. Write a Java program to swap two variables.
 */

import java.util.Scanner;

public class SwapVariables {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in) ;
        System.out.println("Enter value of a 1st variable: ");
        int a = scanner.nextInt();

        System.out.println("Enter value of a 2nd variable: ");
        int b = scanner.nextInt();

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swap using a temporary variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:  a = " + a + ", b = " + b);
    }

}
