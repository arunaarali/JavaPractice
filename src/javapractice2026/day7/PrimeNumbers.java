package javapractice2026.day7;

import java.util.Scanner;

/*
) write java programe for Prime Number
   ex: Prime number in Java: Prime number is a number that is greater than 1 and divided by 1 or itself only. In other words, prime numbers can't be divided by other numbers than itself or 1. For example 2, 3, 5, 7, 11, 13, 17.... are the prime numbers.

 */
public class PrimeNumbers {
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int number = scanner.nextInt();
        for(int i = 1; i <= number; i++){
            if(i%2 != 0 && i%i == 0){
                System.out.print(i+" , ");
            }
        }
    }
}
