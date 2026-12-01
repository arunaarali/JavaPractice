package javapractice2026.day9;

import java.nio.charset.StandardCharsets;

/*
16. Write a Java program to get the contents of a given string as a byte array.

Sample Output:

The new String equals This is a sample String.
 */
public class StringAsByteArray {
    public static void main(String[] args){
        String str = "This is a sample String.";

        // Convert the String into a byte array using UTF-8 encoding
        byte[] byteArray = str.getBytes(StandardCharsets.UTF_8);

        // Create a new String from the byte array to verify the contents
        String newStr = new String(byteArray, StandardCharsets.UTF_8);

        // Display the result
        System.out.println("The new String equals " + newStr);
    }
}
