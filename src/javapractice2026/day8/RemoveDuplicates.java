package javapractice2026.day8;

import java.util.Arrays;

/*
16. Write a Java program to remove duplicate elements from an array.

 */
public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr) {
        if (arr.length == 0) return arr;

        // Sort the array so duplicates are adjacent
        Arrays.sort(arr);

        int j = 0; // Pointer for unique elements
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        // Return only the unique portion of the array
        return Arrays.copyOf(arr, j + 1);
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 20, 30, 40, 10, 50};
        int[] result = removeDuplicates(numbers);

        System.out.println("Array without duplicates: " + Arrays.toString(result));
    }
}
