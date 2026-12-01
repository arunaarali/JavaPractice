package javapractice2026.day5;

import java.util.Scanner;

/*
9. Write a Java program that takes a year from the user and prints whether it is a leap year or not.

Test Data
Input the year: 2016
Expected Output :
2016 is a leap year
 */
public class LeapYear {
    public static void man(String[] args){
    Scanner scanner = new Scanner(System.in);

    // Prompt the user to enter a year
        System.out.print("Enter a year: ");
    int year = scanner.nextInt();

    // Check leap year conditions
    // A year is a leap year if it is divisible by 4,
    // except for end-of-century years, which must be divisible by 400.
    boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

    // Print the result
        if (isLeapYear) {
        System.out.println(year + " is a leap year.");
    } else {
        System.out.println(year + " is not a leap year.");
    }

        scanner.close();
}
}
