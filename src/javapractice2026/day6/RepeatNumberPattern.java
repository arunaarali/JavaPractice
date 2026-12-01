package javapractice2026.day6;

import java.util.Scanner;

/*
17. Write a program in Java to make such a pattern like a right angle triangle with a number which repeats a number in a row.

The pattern is as follows :

1
22
333
4444
 */
public class RepeatNumberPattern {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input number of rows : ");
        int rows = scanner.nextInt();

        for(int i=1; i<=rows; i++){
            for(int j=1 ; j<=i; j++){
                System.out.print(i);
            }
            System.out.println(" ");
        }
        scanner.close();
    }
}
