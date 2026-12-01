package javapractice2026.day9;
/*
22. Write a Java program to get the length of a given string.

Sample Output:

The string length of 'example.com' is: 11
 */
public class LenthOfString {

    public static void main(String[] args){
        String str = "example.com";

        int strLength = str.length();
        System.out.println("The string length of "+"\'"+ str+"\'"+" is: "+strLength);
    }
}
