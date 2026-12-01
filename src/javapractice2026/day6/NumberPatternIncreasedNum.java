package javapractice2026.day6;

import java.util.Scanner;

/*
18. Write a Java program to make such a pattern like a right angle triangle with the number increased by 1.

The pattern like :

1
2 3
4 5 6
7 8 9 10
 */
public class NumberPatternIncreasedNum {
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

