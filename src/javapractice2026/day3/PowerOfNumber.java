package javapractice2026.day3;

import java.util.Scanner;

/*
8. Write a Java program that reads a number and displays the square, cube, and fourth power.

Expected Output:
Square: .2f
Cube: .2f
Fourth power: 50625.00
 */
public class PowerOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input the number: ");
        double number = scanner.nextDouble();

        double square = number * number;
        double cube = number * number * number;
        double fourthPower = Math.pow(number, 4);

        System.out.printf("Square: %.2f%n", square);
        System.out.printf("Cube: %.2f%n", cube);
        System.out.printf("Fourth power: %.2f%n", fourthPower);

        scanner.close();
    }
}
