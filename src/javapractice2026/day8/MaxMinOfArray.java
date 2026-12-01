package javapractice2026.day8;

import java.util.Arrays;
import java.util.Scanner;

/*
10. Write a Java program to find the maximum and minimum value of an array.

 */
public class MaxMinOfArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter array size: ");
        int arraySize = scanner.nextInt();

        int[] array = new int[arraySize];
        System.out.print("Enter array elements: ");

        for (int i =0; i<arraySize; i++) {
            array[i] = scanner.nextInt();

        }
        System.out.println(Arrays.toString(array));

        int max = array[0];
        int min = array[0];

        for(int n : array){
            if(n>max){
                max = n;
            }
            if(n<min){
                min = n;
            }

        }

        System.out.println("Maximum value in the array is: "+max);
        System.out.println("Mininum value in an array is: "+min);

    }
}
