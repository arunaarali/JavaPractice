package javapractice2026.day6;

import java.util.Scanner;

/*
27. Write a Java program that reads an integer and check whether it is negative, zero, or positive.

Test Data
Input a number: 7
Expected Output :

Number is positive
 */
public class PositiveOrNegative {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a number: ");
        int number = scanner.nextInt();

        if(number > 0){
            System.out.println("Number is positive");
        }else if(number < 0){
            System.out.println("Number is negative");
        }else {
            System.out.println("Number is zero");
        }
        scanner.close();
    }
}
