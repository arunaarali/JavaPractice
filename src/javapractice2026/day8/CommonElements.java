package javapractice2026.day8;

import java.util.Scanner;

/*
15. Write a Java program to find the common elements between two arrays of integers.

 */
public class CommonElements {
        public static void main(String args[]) {

            Scanner scan = new Scanner(System.in);
            int num1[] = new int[5];
            int num2[] = new int[5];
            for (int i = 0; i < num1.length; i++) {
                num1[i] = scan.nextInt();
            }
            for (int i = 0; i < num1.length; i++) {
                System.out.print("\t" + num1[i]);
            }
            for (int i = 0; i < num2.length; i++) {
                num2[i] = scan.nextInt();
            }
            for (int i = 0; i < num2.length; i++) {
                System.out.print("\t" + num2[i]);
            }
            for (int x = 0; x < num1.length; x++) {
                for (int y = 0; y < num2.length; y++) {
                    if (num1[x] == num2[y]) {
                        System.out.println("\nCommon value is " + num1[x]);
                        System.out.println("Common element present in array 1 at location " + (x + 1) + " and array 2 at location " + (y + 1));
                    }

                }
            }

        }}


