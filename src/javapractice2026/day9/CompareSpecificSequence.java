package javapractice2026.day9;
/*
9. Write a Java program to compare a given string to the specified character sequence.

Sample Output:

Comparing example.com and example.com: true
Comparing Example.com and example.com: false
 */
public class CompareSpecificSequence {
    public static void main(String[] args) {
        String str1 = "example.com";
        String str2 = "Example.com";
        CharSequence charSeq = "example.com";

        // Compare str1 with charSeq
        boolean result1 = str1.contentEquals(charSeq);
        System.out.println("Comparing " + str1 + " and " + charSeq + ": " + result1);

        // Compare str2 with charSeq
        boolean result2 = str2.contentEquals(charSeq);
        System.out.println("Comparing " + str2 + " and " + charSeq + ": " + result2);
    }
}
