package javapractice2026.day9;
/*
30. Write a Java program to convert all the characters in a string to uppercase.

Sample Output:

Original String: The Quick BroWn FoX!
String in uppercase: THE QUICK BROWN FOX!
 */
public class ConvertAllCharsToUppercase {
    public static void main(String[] args){
        String str = "The Quick BroWn FoX!";
        String newString = str.toUpperCase();

        System.out.println("Original String: "+str);
        System.out.println("String in uppercase: "+newString);

    }
}
