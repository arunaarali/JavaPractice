package javapractice2026.day6;

import java.util.Scanner;

/*
Write a Java program to generate the following * triangles.

Test Data
Input the number: 5
Expected Output :

*
**
***
****
*****
 */
public class StarTrianglePattern {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Input the number: ");
        int number = scanner.nextInt();

        //outer loop
        for(int i = 1; i<= number; i++){

            //inner loop
            for(int j = 1; j<=i; j++){
                System.out.print(" * ");
            }
            System.out.println(" ");

        }

    }
}
