package javapractice2026.day9;
/*
2. Write a Java program to get the character (Unicode code point) at the given index within the String.

Sample Output:

Original String : google.com
Character(unicode point) = 51
Character(unicode point) = 101
 */

import java.util.Scanner;

public class UnicodePointAt {
    public static void main(String[] args){

        String givenString = "google.com";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the index: ");

        int index = scanner.nextInt();
        System.out.println("Original String = "+givenString);

        //char ch = givenString.charAt(i);
        int unicodeCodePoint = givenString.codePointAt(index);
        System.out.println("Character(unicode point) = "+ unicodeCodePoint);

            }

        }



