package javapractice2026.day5;

import java.util.Scanner;

/*
8. Write a Java program that requires the user to enter a single character from the alphabet. Print Vowel or Consonant, depending on user input. If the user input is not a letter (between a and z or A and Z), or is a string of length > 1, print an error message.

Test Data
Input an alphabet: p
Expected Output :
Input letter is Consonant
 */
public class VowelOrConsonant {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a single letter from the alphabet: ");
        String input = scanner.nextLine();

        // Check if input length is not 1 or if the character is not an English letter
        if (input.length() != 1 || !isEnglishLetter(input.charAt(0))) {
            System.out.println("Error: Please enter a single valid alphabet character (a-z or A-Z).");
        } else {
            char ch = Character.toLowerCase(input.charAt(0));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        }

        scanner.close();
    }

    // Helper method to strictly check a-z and A-Z (avoids non-English Unicode letters)
    private static boolean isEnglishLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }
}
