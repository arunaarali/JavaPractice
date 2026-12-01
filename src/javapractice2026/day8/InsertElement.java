package javapractice2026.day8;

import java.util.Arrays;
import java.util.Scanner;

/*
9. Write a Java program to insert an element (specific position) into an array.

 */
public class InsertElement {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        int arraySize = scanner.nextInt();

        int[] array = new int[arraySize];
        System.out.print("Input array elements: ");

        for(int i =0; i<arraySize; i++){
            array[i] = scanner.nextInt();
        }
        System.out.println("array elements are: "+ Arrays.toString(array));


        System.out.print("Enter new element to be inserted: ");
        int newElement = scanner.nextInt();
        int[] newArray = new int[arraySize+1];

        System.out.print("Enter index where new element to be inserted: ");
        int index = scanner.nextInt();

        // Copy elements before the insertion index
        for (int i = 0; i < index; i++) {
            newArray[i] = array[i];
        }
        // Insert the new element
        newArray[index] = newElement;

        // Copy the remaining elements, shifted one position to the right
        for (int i = index; i < array.length; i++) {
            newArray[i + 1] = array[i];
        }

        System.out.println("updated Array "+Arrays.toString(newArray));

    }
}

