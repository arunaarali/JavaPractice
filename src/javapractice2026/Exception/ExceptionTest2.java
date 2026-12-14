package javapractice2026.Exception;
/*
2. Write a Java program to create a method that takes an integer as a parameter and throws an exception if the number is odd.

 */

import java.util.Scanner;


public class ExceptionTest2 {
    public static void throwError(int a){

        if (a%2 != 0){
            throw new IllegalArgumentException(a +" is an odd number.");
        }
            System.out.println(a +" is an even number.");
    }
     static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int input = sc.nextInt();

        try {
            throwError(input);
        }catch(IllegalArgumentException e){
            System.out.println("Caught Exception: "+e.getMessage());

        }

        sc.close();
    }
}
