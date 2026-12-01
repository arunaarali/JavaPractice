package javapractice2026.day9;
/*
1. Write a Java program to get the character at the given index within the String.

Sample Output:

Original String = Java Exercises!
The character at position 0 is J
The character at position 10 is i
 */

import java.util.Scanner;

public class CharacterAtGivenIndex {
    public static void main(String[] args){

        String givenString = "Java Exercises!";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the index: ");
        int index = scanner.nextInt();

        System.out.println("Original String = "+givenString);


        for(int i = 0; i < givenString.length(); i++){
            if(index == i) {
                char ch = givenString.charAt(i);
                System.out.println("Character at  position "+ i+ " is "+ ch);
                break;
            }

        }
    }
}
