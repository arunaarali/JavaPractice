package javapractice2026.day8;

import java.awt.*;
import java.util.Arrays;

/*
11. Write a Java program to reverse an array of integer values.

 */
public class ReverseIntArray {

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Original array: " + Arrays.toString(numbers));

        // Swap elements from the outside moving inward
        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }

        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
