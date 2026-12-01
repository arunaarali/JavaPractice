package javapractice2026.day5;

import java.util.Scanner;

/*
3. Write a Java program that takes three numbers from the user and prints the greatest number.

Test Data
Input the 1st number: 25
Input the 2nd number: 78
Input the 3rd number: 87
Expected Output :
The greatest: 87

 */
public class GreatestNumber {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input the 1st number: ");
        int a = scanner.nextInt();

        System.out.println("Input the 2nd number: ");
        int b = scanner.nextInt();

        System.out.println("Input the 3rd number: ");
        int c = scanner.nextInt();

        if(a>b && a>c){
            System.out.println("Greatest number is "+a);
        } else if(b>a && b>c){
            System.out.println("Greatest number is "+b);
        }else {
            System.out.println("Greatest number is "+c);
        }

scanner.close();
    }

}
