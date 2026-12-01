package javapractice2026.day6;

import java.util.Scanner;

/*
23. Write a Java program to generate the following * triangles.

Test Data
Input the number: 6
Expected Output :

******
 *****
  ****
   ***
    **
     *
 */
public class StarInvertedTrianglePattern {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the number");
        int rows = scanner.nextInt();

         //outer loop
        for(int i=rows; i>=1; i--){
            // Inner loop 1: Print leading spaces
            for (int space = rows; space > i; space--) {
                System.out.print(" ");
            }

            //inner loop
            for(int j=1; j<=i;j++){
                System.out.print( " * ");
            }
            System.out.println(" ");
        }

    }
}
