package javapractice2026.day9;
/*
3. Write a Java program to get the character (Unicode code point) before the specified index within the String.

Sample Output:

Original String : ramaresource.com
Character(unicode point) = 119
Character(unicode point) = 99
 */

import java.util.Scanner;

public class UnicodePointBefore {
    public static void main(String[] args){

        String givenString = "ramaresource.com";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the index: ");

        int index = scanner.nextInt();
        System.out.println("Original String = "+givenString);

        for(int i = 0; i < givenString.length(); i++) {

            // Retrieve the Unicode code point before index 1 (character 'r' at index 0)
            int unicodeCodePoint = givenString.codePointBefore(1);
            System.out.println("Character(unicode point) = " + unicodeCodePoint);
            break;
        }

    }

}
