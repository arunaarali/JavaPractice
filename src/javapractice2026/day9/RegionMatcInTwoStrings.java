package javapractice2026.day9;
/*
23. Write a Java program to find whether a region in the current string matches a region in another string.

Sample Output:

str1[0 - 7] == str2[28 - 35]? true
str1[9 - 15] == str2[9 - 15]? false
 */
public class RegionMatcInTwoStrings {
    public static void main(String[] args) {
        String str1 = "Shanghai Houston Colorado Alexandria";
        String str2 = "Alexandria Colorado Houston Shanghai";

        // Check if str1[0 - 7] ("Shanghai") matches str2[28 - 35] ("Shanghai")
        // Parameters: (toffset, other, ooffset, len)
        boolean match1 = str1.regionMatches(0, str2, 28, 8);

        // Check if str1[9 - 15] ("Houston") matches str2[9 - 15] ("Colorad")
        boolean match2 = str1.regionMatches(9, str2, 9, 7);

        System.out.println("str1[0 - 7] == str2[28 - 35]? " + match1);
        System.out.println("str1[9 - 15] == str2[9 - 15]? " + match2);
    }
}
