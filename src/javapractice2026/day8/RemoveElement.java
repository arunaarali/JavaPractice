package javapractice2026.day8;

import java.util.Arrays;

/*
7. Write a Java program to remove a specific element from an array.

 */
public class RemoveElement {
    public static void main(String[] args) {
        int[] originalArray = {10, 20, 30, 40, 50};
        int elementToRemove = 30;

        int[] updatedArray = removeElement(originalArray, elementToRemove);

        System.out.println("Original Array: " + Arrays.toString(originalArray));
        System.out.println("Updated Array:  " + Arrays.toString(updatedArray));
    }

    public static int[] removeElement(int[] arr, int target) {
        // 1. Find the index of the element to remove
        int indexToRemove = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                indexToRemove = i;
                break; // Stop at the first match
            }
        }

        // 2. If the element isn't found, return the original array unchanged
        if (indexToRemove == -1) {
            return arr;
        }

        // 3. Create a new array with size reduced by 1
        int[] newArray = new int[arr.length - 1];

        // 4. Copy elements, skipping the indexToRemove
        for (int i = 0, k = 0; i < arr.length; i++) {
            if (i == indexToRemove) {
                continue;
            }
            newArray[k++] = arr[i];
        }

        return newArray;
    }
}
