package javapractice2026.day3;

import java.math.BigInteger;

/*
14. Write a Java program to extract the primitive type value from a given BigInteger value.
A primitive type is predefined by the language and is named by a reserved keyword. Primitive values do not share state with other primitive values. The eight primitive data types supported by the Java programming language are byte, short, int, long, float, double, Boolean and char.
BigInteger() translates the sign-magnitude representation of a BigInteger into a BigInteger. The sign is represented as an integer signum value: -1 for negative, 0 for zero, or 1 for positive. The magnitude is a byte array in big-endian byte-order: the most significant byte is in the zeroth element. A zero-length magnitude array is permissible, and will result in a BigInteger value of 0, whether signum is -1, 0 or 1.
 */
public class ExtractPrimValue {
    public static void main(String[] args) {
        // Initialize a BigInteger value
        BigInteger bigIntVal = new BigInteger("123456789");

        // Extract primitive numeric types
        byte byteVal = bigIntVal.byteValue();
        short shortVal = bigIntVal.shortValue();
        int intVal = bigIntVal.intValue();
        long longVal = bigIntVal.longValue();
        float floatVal = bigIntVal.floatValue();
        double doubleVal = bigIntVal.doubleValue();

        // Display the extracted primitive values
        System.out.println("Original BigInteger: " + bigIntVal);
        System.out.println("Extracted byte value: " + byteVal);
        System.out.println("Extracted short value: " + shortVal);
        System.out.println("Extracted int value: " + intVal);
        System.out.println("Extracted long value: " + longVal);
        System.out.println("Extracted float value: " + floatVal);
        System.out.println("Extracted double value: " + doubleVal);
    }
}
