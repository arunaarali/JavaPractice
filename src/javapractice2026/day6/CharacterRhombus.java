package javapractice2026.day6;

import java.util.Scanner;

/*
26. Write a Java program to display the following character rhombus structure.

Test Data
Input the number: 7
Expected Output :


      A
     ABA
    ABCBA
   ABCDCBA
  ABCDEDCBA
 ABCDEFEDCBA
ABCDEFGFEDCBA
 ABCDEFEDCBA
  ABCDEDCBA
   ABCDCBA
    ABCBA
     ABA
      A
 */
public class CharacterRhombus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input the number: ");
        int n = scanner.nextInt();

        // Upper half of the rhombus (including the middle row)
        for (int i = 1; i <= n; i++) {
            // Print leading spaces for diamond alignment
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print ascending characters (A up to the peak letter)
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch++);
            }

            // Step back twice so we don't repeat the peak character
            ch -= 2;

            // Print descending characters back down to A
            for (int j = 1; j < i; j++) {
                System.out.print(ch--);
            }

            System.out.println();
        }

        // Lower half of the rhombus
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print ascending characters
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch++);
            }

            // Step back twice to avoid repeating the peak character
            ch -= 2;

            // Print descending characters
            for (int j = 1; j < i; j++) {
                System.out.print(ch--);
            }

            System.out.println();
        }

        scanner.close();
    }
}