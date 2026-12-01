package javapractice2026.day9;
/*
17. Write a Java program to get the contents of a given string as a character array.

Sample Output:

The char array equals "[C@2a139a55"
 */
public class StringToCharArray {
    public static void main(String[] args) {
        String str = "Java Exercises.";

        // Convert the String to a char array
        char[] arr = str.toCharArray();

        // Print the array reference (matches the sample output format)
        System.out.println("The char array equals \"" + arr + "\"");
    }
}

