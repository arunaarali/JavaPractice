package javapractice2026.day8;

import java.util.Arrays;

/*
19. Write a Java program to add two matrices of the same size.

 */
public class AddArrays {
    public static void main(String[] args) {

        int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60, 70, 80};

        // Create an array to store the merged result
        int[] result = new int[arr1.length + arr2.length];

        // Copy elements of the first array
        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }

        // Copy elements of the second array
        for (int i = 0; i < arr2.length; i++) {
            result[arr1.length + i] = arr2[i];
        }

        System.out.println(Arrays.toString(result));
    }
}
