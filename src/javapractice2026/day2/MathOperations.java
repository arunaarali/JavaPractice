package javapractice2026.day2;

public class MathOperations {
    /*
    4. Write a Java program to print the results of the following operations.
Test Data:
a. -5 + 8 * 6
b. (55+9) % 9
c. 20 + -3*5 / 8
d. 5 + 15 / 3 * 2 - 8 % 3
Expected Output :
43
1
19
13
     */

    public static void main(String[] args){
        int a=-5, b=8,c=6;
        System.out.println(a+b*c);

       a = 55;
       b=9;
       System.out.println((a+b)%b);

       a=20;
       b=-3;
       c=5;
       int d=8, e=8, f=3;
       System.out.println(a+b*c/d);

       a=5;
       b=15;
       c=3;
       d=2;
        System.out.println(a+b/c*d-e%f);

    }
}
