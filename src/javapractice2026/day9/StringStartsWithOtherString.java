package javapractice2026.day9;
/*
26. Write a Java program to check whether a given string starts with the contents of another string.

Sample Output:

Red is favorite color. starts with Red? true
Orange is also my favorite color. starts with Red? false
 */
public class StringStartsWithOtherString {
    public static void main(String[] args) {
        String str1 = "Red is favorite color.";
        String str2 = "Orange is also my favorite color.";
        String prefix = "Red";

        // Check if the strings start with the specified prefix
        boolean starts1 = str1.startsWith(prefix);
        boolean starts2 = str2.startsWith(prefix);

        // Print the results
        System.out.println(str1 + " starts with " + prefix + "? " + starts1);
        System.out.println(str2 + " starts with " + prefix + "? " + starts2);
    }
}
