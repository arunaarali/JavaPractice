package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to find the Maximum of Two Numbers using switch statement
 */
public class MaximumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        // Integer.compare returns:
        //  1 if num1 > num2
        // -1 if num1 < num2
        //  0 if num1 == num2
        switch (Integer.compare(num1, num2)) {
            case 1:
                System.out.println("Maximum is: " + num1);
                break;
            case -1:
                System.out.println("Maximum is: " + num2);
                break;
            case 0:
                System.out.println("Both numbers are equal: " + num1);
                break;
        }

        scanner.close();
    }
}
