package javapractice2026.day8;
/*
12. Write a Java program to find the duplicate values of an array of String values.

 */
public class DuplicateString {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "orange", "apple", "grape", "banana"};

        System.out.print("Duplicate elements: ");
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                // Use .equals() to compare String values in Java
                if (words[i].equals(words[j])) {
                    System.out.print(words[i] + " ");
                    break; // Avoid printing the same match multiple times
                }
            }
        }
    }
}
