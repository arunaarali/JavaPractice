package javapractice2026.day3;

import java.util.Scanner;

/*
2. Write a Java program that reads a number in inches and converts it to meters.
Note: One inch is 0.0254 meter.
Test Data
Input a value for inch: 1000
Expected Output :
1000.0 inch is 25.4 meters
 */
public class InchesToMeters {

    public static void main(String [] args)

    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a value for inch: ");
        double inch = scanner.nextDouble();

        double meters = 0.0254 * inch;

        System.out.println(inch + " inch is " + meters + " meters");
        scanner.close();
    }

}
