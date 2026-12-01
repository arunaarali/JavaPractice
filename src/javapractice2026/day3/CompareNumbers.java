package javapractice2026.day3;
/*
12. Write a Java program to compare two signed and unsigned numbers.

 */
public class CompareNumbers {
    public static void main(String[] args) {
        int num1 = Integer.MIN_VALUE; // -2,147,483,648 (Signed) | 2,147,483,648 (Unsigned)
        int num2 = Integer.MAX_VALUE; //  2,147,483,647 (Signed) | 2,147,483,647 (Unsigned)

        System.out.println("Numbers: " + num1 + " and " + num2);
        System.out.println("--------------------------------------------------");

        // 1. Compare as signed numbers
        int signedResult = Integer.compare(num1, num2);
        System.out.println("Signed comparison result: " + signedResult);

        // 2. Compare as unsigned numbers
        int unsignedResult = Integer.compareUnsigned(num1, num2);
        System.out.println("Unsigned comparison result: " + unsignedResult);
    }
}
