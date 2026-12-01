package javapractice2026.day9;
/*
14. Write a Java program to compare a given string to another string, ignoring case considerations.

Sample Output:

"Stephen Edwin King" equals "Walter Winchell"? false
"Stephen Edwin King" equals "stephen edwin king"? true
 */
public class TwoStringSameDataIgnoreCase {
    public static void main(String[] args){

        String str1 ="Walter Winchell";
        String str2 ="stephen edwin king";

        String strToCompare = "Stephen Edwin King";

        boolean firstCompare = str1.equalsIgnoreCase(strToCompare);
        System.out.println("\"Stephen Edwin King\""+ " equals "+ "\""+str1+"\"? "+firstCompare);

        boolean secondCompare = str2.equalsIgnoreCase(strToCompare);
        System.out.println("\"Stephen Edwin King\""+ " equals "+ "\""+str2+"\"? "+secondCompare);
    }
}
