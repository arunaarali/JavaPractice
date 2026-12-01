package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to print remark according to the grade obtained using switch statement
 */
public class Grade {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your grade A, B, C, D, or F: ");
        char grade = Character.toUpperCase(scanner.next().charAt(0));

        switch (grade) {
            case 'A':
                System.out.println("Remark: Excellent!");
                break;
            case 'B':
                System.out.println("Remark: Well Done!");
                break;
            case 'C':
                System.out.println("Remark: Good");
                break;
            case 'D':
                System.out.println("Remark: You Passed");
                break;
            case 'F':
                System.out.println("Remark: Better Try Again");
                break;
            default:
                System.out.println("Invalid grade entered.");
                break;
        }

        scanner.close();
    }
}
