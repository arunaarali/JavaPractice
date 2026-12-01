package javapractice2026.day9;

import java.util.Locale;

/*
29. Write a Java program to convert all the characters in a string to lowercase.

Sample Output:

Original String: The Quick BroWn FoX!
String in lowercase: the quick brown fox!
 */
public class ConvertAllCharsToLowercase {
    public static void main(String[] args){
        String str = "The Quick BroWn FoX!";
        String newString = str.toLowerCase();

        System.out.println("Original String: "+str);
        System.out.println("String in lowercase: "+newString);

    }
}
