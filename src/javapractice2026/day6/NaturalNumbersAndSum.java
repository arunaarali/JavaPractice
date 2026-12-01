package javapractice2026.day6;

import java.util.Scanner;

/*
11. Write a Java program to display n terms of natural numbers and their sum.

Test Data
Input the number: 2
Expected Output :

Input number:
2
The first n natural numbers are :
2
1
2
The Sum of Natural Number upto n terms :
3
 */
public class NaturalNumbersAndSum {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the number: ");
        int n = scanner.nextInt();
        int sum = 0;

        System.out.println("The first n natural numbers are: ");
        for(int i=1; i<=n; i++){
             sum = sum + i;
            System.out.println(i);

        }
        System.out.println("The sum of natural numbers upto "+n+" terms: "+sum);
    }

}
