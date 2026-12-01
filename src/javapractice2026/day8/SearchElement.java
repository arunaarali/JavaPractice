package javapractice2026.day8;

/*
5. Write a Java program to test if an array contains a specific value.

 */
public class SearchElement {
    public static void main(String[] args) {
        int[] numbers = {10, 25, 30, 45, 50};
        int valueToFind = 30;

        if (contains(numbers, valueToFind)) {
            System.out.println(valueToFind + " is present in the array.");
        } else {
            System.out.println(valueToFind + " is not present in the array.");
        }
    }

    // Method to check if the array contains the target value
    public static boolean contains(int[] array, int target) {
        if (array == null) {
            return false;
        }

        for (int num : array) {
            if (num == target) {
                return true; // Value found
            }
        }
        return false; // Value not found
    }
}
