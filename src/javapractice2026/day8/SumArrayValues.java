package javapractice2026.day8;

import java.util.Arrays;
import java.util.Scanner;

/*
2. Write a Java program to sum values of an array.

 */
public class SumArrayValues {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input array size: ");
        int arraySize = scanner .nextInt();
        int[] array = new int[arraySize];
        int sum = 0;

        System.out.println("Input an array: ");
        for (int i = 0; i<arraySize; i++){
            array[i] = scanner.nextInt();
            sum = sum+array[i];
        }
        System.out.println("Entered array is: "+ Arrays.toString(array));
        System.out.println("Sum of the array is: "+sum);
    }
}
