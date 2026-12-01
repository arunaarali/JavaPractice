package javapractice2026.day6;

import java.util.Scanner;

/*
15. Write a Java program that displays the sum of n odd natural numbers.

Test Data
Input number of terms is: 5
Expected Output :

The odd numbers are :
1
3
5
7
9
The Sum of odd Natural Number upto 5 terms is: 25
 */
public class SumOfOddNumbers {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input number of terms : ");
        int terms = scanner.nextInt();
        int sum = 0;

        System.out.println("The odd numbers are : ");
        for(int i = 1; i<=terms; i++){
            int oddNumber = 2 * i - 1;
            System.out.println(oddNumber);
                sum += oddNumber;

            }

        System.out.println("The sum of odd natural numbers upto "+terms+" is "+sum);
        scanner.close();
    }
}
