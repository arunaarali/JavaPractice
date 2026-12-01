package javapractice2026.day8;
/*
12. Write a Java program to find the duplicate values of an array of integer values.

 */
public class DuplicateIntegers {
    public static void main(String[] args) {

        int[] my_array = {1, 2, 5, 5, 6, 6, 7, 2};

        // Iterate through the elements of the array.
        for (int i = 0; i < my_array.length-1; i++) {
            for (int j = i+1; j < my_array.length; j++) {
                // Check if two elements are equal and not the same element.
                if ((my_array[i] == my_array[j]) && (i != j)) {
                    // If a duplicate is found, print the duplicate element.
                    System.out.println("Duplicate Element : " + my_array[j]);
                }
            }
        }
    }
}
