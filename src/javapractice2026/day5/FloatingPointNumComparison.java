package javapractice2026.day5;

import java.util.Scanner;

/*

6. Write a Java program that reads two floating-point numbers and tests whether they are the same up to three decimal places.

Test Data
Input floating-point number: 25.586
Input floating-point another number: 25.589
Expected Output :
They are different

 */
public class FloatingPointNumComparison {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input floating-point number: ");
        double a = scanner.nextDouble();

        System.out.println("Input floating-point another number: ");
        double b = scanner.nextDouble();

        // Multiply by 1000 and cast to long to isolate up to three decimal places
        long scaledNum1 = (long) (a * 1000);
        long scaledNum2 = (long) (b * 1000);

        if (scaledNum1 == scaledNum2) {
            System.out.println("They are the same up to three decimal places");
        } else {
            System.out.println("They are different");
        }

        scanner.close();
    }
}
