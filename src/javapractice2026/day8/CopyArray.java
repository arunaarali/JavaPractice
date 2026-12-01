package javapractice2026.day8;

import java.util.Arrays;
import java.util.Scanner;

/*
8. Write a Java program to copy an array by iterating the array.

 */
public class CopyArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int arraySize = scanner.nextInt();
        int[] array = new int[arraySize];
        int[] newArray = new int[arraySize];

        System.out.print("Enter input array: ");
        for(int i = 0; i< arraySize; i++){
            array[i] = scanner.nextInt();
            newArray[i] = array[i];

        }
        System.out.println("Input Array is: "+ Arrays.toString(array));
        System.out.println("Copied Array is: "+ Arrays.toString(newArray));


    }
}
