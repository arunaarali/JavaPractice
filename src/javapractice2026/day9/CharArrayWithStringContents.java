package javapractice2026.day9;
/*
Write a Java program to create a character array containing the contents of a string.

Sample Output:

Java Exercises.
 */
public class CharArrayWithStringContents {
    public static void main(String[] args){
        String str = "Java Exercises.";

        char[] char_array = str.toCharArray();

        System.out.println(char_array);
    }
}
