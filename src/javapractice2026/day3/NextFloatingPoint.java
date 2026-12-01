package javapractice2026.day3;
/*
15. Write a Java program to get the next floating-point adjacent to positive and negative infinity from a given floating/double number.

 */
public class NextFloatingPoint {
    public static void main(String[] args) {
        //double
        double d = 0.5;
        System.out.println("Initial double: " + d);
        System.out.println("Next double toward +Infinity: " + Math.nextUp(d));
        System.out.println("Next double toward -Infinity: " + Math.nextDown(d));

        System.out.println();

        // float
        float f = 0.5f;
        System.out.println("Initial float: " + f);
        System.out.println("Next float toward +Infinity: " + Math.nextUp(f));
        System.out.println("Next float toward -Infinity: " + Math.nextDown(f));
    }
}
