package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to check whether a person is eligible to vote or Not using switch statement
 */
public class EligibleToVoteOrNot {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age: ");

        int age = scanner.nextInt();
        int isEligible = (age >=18)? 1:0;

        switch (isEligible){
            case 1:
                System.out.println("Eligible to vote");
                break;
            case 0:
                System.out.println("Not eligible");
                break;
            default:
                System.out.println("Invalid Input");


        }
        scanner.close();

    }
}
