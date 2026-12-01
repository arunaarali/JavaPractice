package javapractice2026.day2;
/*
Write a Java program that takes three numbers as input to calculate and print the average of the numbers.
 */

import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 1st number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter 2nd number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Enter 3rd number: ");
        double num3 = scanner.nextDouble();

        double avg = (num1+num2+num3)/3;

        System.out.println("Average of: "+num1+","+num2+","+num3+ " is: "+avg);

         scanner.close();


    }

}
