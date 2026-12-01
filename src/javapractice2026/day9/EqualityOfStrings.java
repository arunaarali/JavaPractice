package javapractice2026.day9;
/*
5. Write a Java program to compare two strings lexicographically. Two strings are lexicographically equal if they are the same length and contain the same characters in the same positions.

Sample Output:

String 1: This is Exercise 1
String 2: This is Exercise 2
"This is Exercise 1" is less than "This is Exercise 2"
 */

public class EqualityOfStrings {

    public static void main(String[] args){
        String givenString1 = "This is Exercise 1";
        String givenString2 = "This is Exercise 2";

        System.out.println("String 1: "+givenString1);
        System.out.println("String 2: "+givenString2);

        int result = givenString1.compareTo(givenString2);

        if(result < 0){
            System.out.println("\""+givenString1+"\" is less than " +"\""+givenString2+"\"");
        }
        else if(result == 0){
            System.out.println("\""+givenString1+"\" is equal to " +"\""+givenString2+"\"");
        }
        else {
            System.out.println("\""+givenString1+"\" greater than " +"\""+givenString2+"\"");
        }



    }
}
