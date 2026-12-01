package javapractice2026.day6;

import java.util.Scanner;

/*
13. Write a Java program to display the cube of the given number up to an integer.

Test Data
Input number of terms : 4
Expected Output :

Number is : 1 and cube of 1 is : 1
Number is : 2 and cube of 2 is : 8
Number is : 3 and cube of 3 is : 27
Number is : 4 and cube of 4 is : 64
 */
public class CubeOfNumber {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input number of terms : ");
        int terms = scanner.nextInt();

        for(int i=1; i<=terms;i++){
            int cubeNumber = i*i*i;
            System.out.println("Number is : "+i+ " and cube of "+i+" is : "+cubeNumber);
        }
        scanner.close();
    }
}
