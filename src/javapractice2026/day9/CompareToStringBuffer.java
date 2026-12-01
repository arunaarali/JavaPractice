package javapractice2026.day9;
/*
10. Write a Java program to compare a given string to the specified string buffer.

Sample Output:

Comparing example.com and example.com: true
Comparing Example.com and example.com: false
 */
public class CompareToStringBuffer {
    public static void main(String[] args) {
        String str1 = "example.com";
        String str2 = "Example.com";

        // Create a StringBuffer object
        StringBuffer strBuffer = new StringBuffer("example.com");

        // Compare str1 with strBuffer
        boolean result1 = str1.contentEquals(strBuffer);
        System.out.println("Comparing " + str1 + " and " + strBuffer + ": " + result1);

        // Compare str2 with strBuffer
        boolean result2 = str2.contentEquals(strBuffer);
        System.out.println("Comparing " + str2 + " and " + strBuffer + ": " + result2);
    }
}
