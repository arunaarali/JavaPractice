package javapractice2026.day6;

import java.util.Scanner;

/*
24. Write a Java program to generate the following @'s triangle.

Test Data
Input the number: 6
Expected Output :

      @
     @@
    @@@
   @@@@
  @@@@@
 @@@@@@
 */
public class AtTrianglePattern {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the number: ");
        int rows = scanner.nextInt();

        //Outer loop to control rows
        for(int i = 1; i<=rows; i++){

            //print spaces
            for (int space = 1; space<=rows - i; space++){
                System.out.print(" ");
            }
            //print @ characters
            for(int j=1; j<=i; j++){
                System.out.print("@");
            }
            System.out.println(" ");
        }
    }
}
