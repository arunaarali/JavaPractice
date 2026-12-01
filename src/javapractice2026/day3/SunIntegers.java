package javapractice2026.day3;
/*
3. Write a Java program that reads an integer between 0 and 1000 and adds all the digits sum in the integer.


Test Data
Input an integer between 0 and 1000: 565
Expected Output :
The sum of all digits in 565 is 16

 */

import java.util.Scanner;

public class SunIntegers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a integer between 0 and 1000: ");
        int inputNum = scanner.nextInt();


        // Validate the input range
        if (inputNum < 0 || inputNum > 1000) {
            System.out.println("Invalid input. Please enter a number between 0 and 1000.");
        } else {
            int sum = 0;
            int temp = inputNum;

            // Extract and add each digit
            while (temp > 0) {
                sum += temp % 10; // Get the last digit and add to sum
                temp /= 10;       // Remove the last digit
            }

            System.out.println("The sum of the digits in " + inputNum + " is " + sum);
        }
    }
}
