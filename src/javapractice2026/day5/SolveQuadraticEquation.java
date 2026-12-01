package javapractice2026.day5;

import java.util.Scanner;

/*
2. Write a Java program to solve quadratic equations (use if, else if and else).

Test Data
Input a: 1
Input b: 5
Input c: 1
Expected Output :
The roots are -0.20871215252208009 and -4.7912878474779195
 */
public class SolveQuadraticEquation {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //Quadratic equation , ax^2 + bx + c = 0
        System.out.println("Input a: ");
        double a = scanner.nextDouble();

        System.out.println("Input b: ");
        double b = scanner.nextDouble();

        System.out.println("Input c: ");
        double c = scanner.nextDouble();

        /*
        Discriminant shows how many real solutions exist
        Greater than 0 : two distinct real solutions.
        Equal to 0: one real solution (a repeated root).
        Less than 0 no real solutions (two complex solutions)
         */
        double discriminant = (b*b) - (4*a*c);

        if(discriminant > 0){
            double root1 = (-b + Math.sqrt(discriminant))/(2*a);
            double root2 = (-b-Math.sqrt(discriminant))/(2*a);
            System.out.println("The roots are "+root1+ " and " +root2);
        } else if(discriminant == 0){
            double root = -b/(2*a);
            System.out.println("The root is "+root);
        } else {
            double realPart = -b/(2*a);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
            System.out.println("The roots are: \""+ realPart+ "+"+imaginaryPart+"i\" and \"" + realPart+ " - "+imaginaryPart+ "i\"");
        }


scanner.close();



    }
}
