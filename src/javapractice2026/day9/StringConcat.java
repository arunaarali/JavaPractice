package javapractice2026.day9;
/*
7. Write a Java program to concatenate a given string to the end of another string.

Sample Output:

String 1: PHP Exercises and
String 2: Python Exercises
The concatenated string: PHP Exercises and Python Exercises
 */
public class StringConcat {
    public static void main(String[] args){
        String givenString1 = "PHP Exercises and";
        String givenString2 = "Python Exercises";

        System.out.println("String 1: "+givenString1);
        System.out.println("String 2: "+givenString2);


        String newString = givenString1.concat(givenString2);

        System.out.println("The concatenated string: "+givenString1+" and "+givenString2);




    }
}
