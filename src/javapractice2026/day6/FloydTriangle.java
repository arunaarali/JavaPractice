package javapractice2026.day6;

import java.util.Scanner;

/*
20. Write a Java program to print Floyd's Triangle.

Test Data
Input number of rows : 5
Expected Output :

Input number of rows :  5
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
 */
public class FloydTriangle {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input number of rows : ");
        int rows = scanner.nextInt();
        int counter = 1;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println(" ");
        }
        scanner.close();
    }
}
