package javapractice2026.day5;

import java.util.Scanner;

/*
4. Write a Java program that reads a floating-point number and prints "zero" if the number is zero. Otherwise, print "positive" or "negative". Add "small" if the absolute value of the number is less than 1, or "large" if it exceeds 1,000,000.

Test Data
Input a number: 25
Expected Output :
Input value: 25
Positive number
 */
public class FloatingPointNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input a number: ");
        double a = scanner.nextDouble();

        if (a > 0) {
            if (a < 1) {
                System.out.println("positive small number");
            } else if (a > 1000000) {
                System.out.println("positive large number");
            } else {
                System.out.println("Positive number");
            }
        } else if (a < 0) {
            if (Math.abs(a) < 1) {
                System.out.println("negative small number");
            } else if (Math.abs(a) > 1000000) {
                System.out.println("negative large number");
            } else {
                System.out.println("negative number");
            }
        } else {
            System.out.println("Zero");
        }
        scanner.close();
    }
}
