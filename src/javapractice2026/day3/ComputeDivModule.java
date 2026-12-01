package javapractice2026.day3;

import java.util.Scanner;

/*
13. Write a Java program to compute the floor division and floor modulus of the given dividend and divisor.
 */
public class ComputeDivModule {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the dividend: ");
        int dividend = scanner.nextInt();

        System.out.print("Enter the divisor: ");
        int divisor = scanner.nextInt();

        // Compute floor division and floor modulus
        int floorDiv = Math.floorDiv(dividend, divisor);
        int floorMod = Math.floorMod(dividend, divisor);

        System.out.println("Floor division (" + dividend + " / " + divisor + "): " + floorDiv);
        System.out.println("Floor modulus (" + dividend + " % " + divisor + "): " + floorMod);

        scanner.close();
    }
}
