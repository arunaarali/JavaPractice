package javapractice2026.day9;
/*
18. Write a Java program to create a unique identifier of a given string.

Sample Output:

The hash for Python Exercises. is 863132599
 */
public class UniqueIdentifierOfString {
    public static void main(String[] args) {
        // Declare and initialize a string variable.
        String str = "Python Exercises.";

        // Get the hash code for the string.
        int hash_code = str.hashCode();

        // Display the hash code.
        System.out.println("The hash for " + str + " is " + hash_code);
    }
}
