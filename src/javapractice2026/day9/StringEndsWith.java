package javapractice2026.day9;
/*
12. Write a Java program to check whether a given string ends with the contents of another string.

Sample Output:

"Python Exercises" ends with "se"? false
"Python Exercise" ends with "se"? true
 */
public class StringEndsWith {

    public static void main(String[] args){
        String str1 = "Python Exercises";
        String str2 = "Python Exercise";

        String endString = "se";

        boolean ends1 = str1.endsWith(endString);
        System.out.println("\"Python Exercises\""+ " ends with "+"\"se\" "+ ends1);
        boolean ends2 = str1.endsWith(endString);
        System.out.println("\"Python Exercise\""+ " ends with "+"\"se\" "+ ends2);

    }


}
