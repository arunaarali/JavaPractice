package javapractice2026.day9;
/*
Write a Java program to count a number of Unicode code points in the specified text range of a String.

Sample Output:

Original String : ramaresource.com
Codepoint count = 9
 */

public class UnicodePointCounter {
    public static void main(String[] args) {
        String str = "ramaresource.com";
        System.out.println("Original String : " + str);

        // Counts Unicode code points from index 1 (inclusive) to index 10 (exclusive)
        int count = str.codePointCount(1, 10);

        System.out.println("Codepoint count = " + count);
    }
}
