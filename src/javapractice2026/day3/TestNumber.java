package javapractice2026.day3;
/*
11. Write a Java program to test whether a given double/float value is a finite floating-point value or not.
 */
public class TestNumber {
    public static void main(String[] args) {
        // Testing double values
        double d1 = 13.25;
        double d2 = d1 / 0.0;      // Positive Infinity
        double d3 = 0.0 / 0.0;     // NaN

        System.out.println(d1 + " is finite: " + Double.isFinite(d1));
        System.out.println(d2 + " is finite: " + Double.isFinite(d2));
        System.out.println(d3 + " is finite: " + Double.isFinite(d3));

        System.out.println();

        // Testing float values
        float f1 = -55.85f;
        float f2 = f1 / 0.0f;      // Negative Infinity
        float f3 = Float.NaN;      // NaN

        System.out.println(f1 + " is finite: " + Float.isFinite(f1));
        System.out.println(f2 + " is finite: " + Float.isFinite(f2));
        System.out.println(f3 + " is finite: " + Float.isFinite(f3));
    }
}
