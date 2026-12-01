package javapractice2026.day9;
/*
17. Write a Java program to get the contents of a given string as a character array.

Sample Output:

The char array equals "[C@2a139a55"
 */
public class StringAsCharArray {
    public static void main(String[] args){
        String str = "String as char array";

        // Convert the String to a character array
        char[] arr = str.toCharArray();

        // Display the array's default string representation (memory reference)
        System.out.println("The char array equals \"" + arr + "\"");
    }
}
