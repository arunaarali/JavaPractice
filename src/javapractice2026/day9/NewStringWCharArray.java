package javapractice2026.day9;


/*
11. Write a Java program to create a new String object with the contents of a character array.

Sample Output:

The book contains 234 pages.
 */
public class NewStringWCharArray {
    public static void main(String [] arg){

        // Character array with data.
        char[] arr_num = new char[] { '1', '2', '3', '4' };

        // Create a String containing the contents of arr_num
        // starting at index 1 for length 3.
        String str = String.copyValueOf(arr_num, 1,3);

        // Display the results of the new String.
        System.out.println("\nThe book contains " + str + " pages.\n");


    }
}
