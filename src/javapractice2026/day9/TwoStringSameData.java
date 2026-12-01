package javapractice2026.day9;
/*
13. Write a Java program to check whether two String objects contain the same data.

Sample Output:

"Stephen Edwin King" equals "Walter Winchell"? false
"Stephen Edwin King" equals "Mike Royko"? false
 */
public class TwoStringSameData {
    public static void main(String[] args){

        String str1 ="Walter Winchell";
        String str2 ="Mike Royko";

        String strToCompare = "Stephen Edwin King";

        boolean firstCompare = str1.contentEquals(strToCompare);
        System.out.println("\"Stephen Edwin King\""+ " equals "+ "\""+str1+"\"? "+firstCompare);

        boolean secondCompare = str2.contentEquals(strToCompare);
        System.out.println("\"Stephen Edwin King\""+ " equals "+ "\""+str2+"\"? "+secondCompare);
    }
}
