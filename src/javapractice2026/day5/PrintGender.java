package javapractice2026.day5;

import java.util.Scanner;

/*
Write a program to read gender(M/F) and print the corresponding gender using a switch statement

 */
public class PrintGender {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter gender M/F: ");
        char gender = scanner.next().charAt(0);

        switch(gender){
            case 'M':
            case 'm':
                System.out.println("Male");
                break;

            case 'F':
            case 'f':
                System.out.println("Female");
                break;

            default:
                System.out.println("Invalid input.Please enter M or F.");
                break;


        }
        scanner.close();
    }
}
