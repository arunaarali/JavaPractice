package javapractice2026.day9;
/*
19. Write a Java program to get the index of all the characters of the alphabet.

Sample Output:

a  b c  d e  f  g h i  j
=========================
36 10 7 40 2 16 42 1 6 20

k  l  m  n  o  p q  r  s  t
===========================
8 35 22 14 12 23 4 11 24 31

u  v  w  x  y  z
================
5 27 13 18 38 37
Sample string of all alphabet: "The quick brown fox jumps over the lazy dog."

 */
public class IndexOfAlphabetCharacters {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog.";

        printGroup(str, 'a', 'j', "=========================");
        System.out.println();
        printGroup(str, 'k', 't', "===========================");
        System.out.println();
        printGroup(str, 'u', 'z', "================");
    }

    private static void printGroup(String str, char start, char end, String divider) {
        StringBuilder letters = new StringBuilder();
        StringBuilder indices = new StringBuilder();

        for (char ch = start; ch <= end; ch++) {
            letters.append(ch).append(" ");
            indices.append(str.indexOf(ch)).append(" ");
        }

        System.out.println(letters.toString().trim());
        System.out.println(divider);
        System.out.println(indices.toString().trim());
    }
}
