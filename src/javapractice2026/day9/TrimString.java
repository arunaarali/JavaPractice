package javapractice2026.day9;
/*
31. Write a Java program to trim any leading or trailing whitespace from a given string.

Sample Output:

Original String:  Java Exercises
New String: Java Exercises
 */
public class TrimString {
    public static void main(String[] args){

        String str = "  Java Exercises ";

        String newString = str.trim();

        System.out.println("New String: "+newString);
    }
}
