package javapractice2026.day6;

import java.util.Scanner;

/*
12. Write a program in Java to input 5 numbers from the keyboard and find their sum and average.

Test Data
Input the 5 numbers : 1 2 3 4 5
Expected Output :

Input the 5 numbers :
1
2
3
4
5
The sum of 5 no is : 15
The Average is : 3.0
 */
public class SumAndAverageNumbers {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the 5 numbers: ");
        int sum = 0;
        for(int i=1;i<=5;i++){
            int number = scanner.nextInt();
            sum = sum+number;
        }
        System.out.println("The sum of 5 no is : "+sum);
        double average = sum/5;
        System.out.println("The Average is : "+average);
    }
}
