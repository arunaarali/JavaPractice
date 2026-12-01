package javapractice2026.day2;
import java.util.Scanner;

/*
6. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers.
Test Data:
Input first number: 125
Input second number: 24
Expected Output :
125 + 24 = 149
125 - 24 = 101
125 x 24 = 3000
125 / 24 = 5
125 mod 24 = 5
 */

public class MathOperationsOfInputNums {

    public static void main(String[] args){

        //Scanner object to provide input from keyboard
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input first number: ");
        int a = scanner.nextInt();

        System.out.println("Input second number: ");
        int b = scanner.nextInt();

        System.out.println(a+" + "+b+ " = "+(a+b));
        System.out.println(a+ " - " +b+ " = "+ (a-b));
        System.out.println(a+ " x "+b+ " = "+ (a*b));
        System.out.println(a+ " / "+b+ " = "+(a/b));
        System.out.println(a+ " mod "+b+ " = "+(a % b));

        scanner.close();


    }
}
