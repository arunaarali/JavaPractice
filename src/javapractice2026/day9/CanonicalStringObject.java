package javapractice2026.day9;
/*
20. Write a Java program to get the canonical representation of the string object.

Sample Output:

str1 == str2? false
str1 == str3? true
 */
public class CanonicalStringObject {

    public static void main(String[] args) {
        // String literal (stored in the String Pool)
        String str1 = "Java Exercises";

        // New String object (stored in the Heap memory)
        String str2 = new String("Java Exercises");

        // Canonical representation of str2 (retrieved from the String Pool)
        String str3 = str2.intern();

        // Comparing memory references
        System.out.println("str1 == str2? " + (str1 == str2));
        System.out.println("str1 == str3? " + (str1 == str3));
    }
}
