package javapractice2026.day5;

import java.util.Scanner;

/*
1. Write a Java program to get a number from the user and print whether it is positive or negative.

Test Data
Input number: 35
Expected Output :
Number is positive
 */
public class PositveOrNegative {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input Number: ");
        int a = scanner.nextInt();

        if(a>0){
            System.out.println("Number is positive");
        }
        else if(a<0){
            System.out.println("Number is negative");

        }
        else{
            System.out.println("Number is zero");
        }

    }
}
