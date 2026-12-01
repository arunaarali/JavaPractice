package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to Check whether the number is even or odd using switch statement

 */
public class EvenOrOdd {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a number: ");
        int a = scanner.nextInt();

        int isEven = (a%2 == 0)? 1:0;

        switch(isEven){
            case 1:
                System.out.println(a+" is an even number");
                break;

            case 0:
                System.out.println(a+" is odd number");
                break;

            default:
                System.out.println("Input valid number");
                break;
        }
        scanner.close();
    }
}
