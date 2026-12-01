package javapractice2026.day8;

import java.util.Arrays;

/*
1. Write a Java program to sort a numeric array and a string array.
Ex: {23,3,5,2,4}  ---> 2,4,5,23
    {"Rama",Krishna"}  ...>
 */
public class SortArray {
    public static void main(String[] args) {
        // Numeric Array
        int[] numbers = {23, 3, 5, 2, 4};

        // Sort in ascending order
        Arrays.sort(numbers);
        System.out.println("Sorted Numeric Array: " + Arrays.toString(numbers));

        // String Array
        String[] names = {"Rama", "Krishna"};

        // Sort in alphabetical (lexicographical) order
        Arrays.sort(names);
        System.out.println("Sorted String Array: " + Arrays.toString(names));
    }

}
