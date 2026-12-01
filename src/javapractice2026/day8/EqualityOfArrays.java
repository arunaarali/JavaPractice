package javapractice2026.day8;

import java.util.Arrays;

/*
20. Write a Java program to test the equality of two arrays.

 */
public class EqualityOfArrays {
    public static void main(String[] args) {
        int[] array1 = {10, 20, 30, 40, 50};
        int[] array2 = {10, 20, 30, 40, 50};
        int[] array3 = {10, 20, 30, 50, 40};

        System.out.println("array1 equals array2: " + Arrays.equals(array1, array2)); // true
        System.out.println("array1 equals array3: " + Arrays.equals(array1, array3)); // false
    }
}
