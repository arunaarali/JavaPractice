package javapractice2026.day3;

import java.util.Scanner;

/*
6. Write a Java program to compute the body mass index (BMI).

Test Data
Input weight in pounds: 452
Input height in inches: 72
Expected Output:
Body Mass Index is 61.30159143458721
 */
public class BodyMassIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input weight in pounds: ");
        double weightInPounds = scanner.nextDouble();

        System.out.print("Input height in inches: ");
        double heightInInches = scanner.nextDouble();

        double kilograms = weightInPounds * 0.45359237;
        double meters = heightInInches * 0.0254;
        double bmi = kilograms / (meters * meters);

        System.out.println("Body Mass Index is " + bmi);

        scanner.close();
    }
}
