package javapractice2026.day6;

import java.util.Scanner;

/*
19. Write a Java program to make such a pattern like a pyramid with a number that repeats in the same row.

       1
      2 2
     3 3 3
    4 4 4 4
 */
public class NumberPyramid {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("The input number of rows : ");
        int rows = scanner.nextInt();

        for(int i=1; i<=rows; i++){

                // Print leading spaces to center the pyramid
                for (int space = 1; space <= rows - i; space++) {
                    System.out.print(" ");
                }
            for(int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println(" ") ;
        }

            }


        }

