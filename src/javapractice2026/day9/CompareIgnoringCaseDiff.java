package javapractice2026.day9;
/*
6. Write a Java program to compare two strings lexicographically, ignoring case differences.

Sample Output:

String 1: This is exercise 1
String 2: This is Exercise 1
"This is exercise 1" is equal to "This is Exercise 1"
 */
public class CompareIgnoringCaseDiff {
    public static void main(String[] args) {
        String givenString1 = "This is exercise 1";
        String givenString2 = "This is Exercise 1";

        System.out.println("String 1: " + givenString1);
        System.out.println("String 2: " + givenString2);

        int result = givenString1.compareToIgnoreCase(givenString2);

        if (result < 0) {
            System.out.println("\"" + givenString1 + "\" is less than " + "\"" + givenString2 + "\"");
        } else if (result == 0) {
            System.out.println("\"" + givenString1 + "\" is equal to " + "\"" + givenString2 + "\"");
        } else {
            System.out.println("\"" + givenString1 + "\" greater than " + "\"" + givenString2 + "\"");
        }

    }
}