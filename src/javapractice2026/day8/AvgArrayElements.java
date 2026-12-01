package javapractice2026.day8;

import java.util.Scanner;
import java.util.Arrays;

/*
4. Write a Java program to calculate the average value of array elements.

 */
public class AvgArrayElements {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input array size: ");
        int arraySize = scanner.nextInt();

        System.out.println("Input an array");
        int[] array = new int[arraySize];
        double sum = 0;
        double Average = 0;

        for(int i = 0; i < arraySize; i++){
            array[i] = scanner.nextInt();
            sum = sum+array[i];

        }
        System.out.println("Input array is: "+Arrays.toString(array));
        Average = sum/arraySize;
        System.out.println("Average of an array: "+Average);


    }


}
