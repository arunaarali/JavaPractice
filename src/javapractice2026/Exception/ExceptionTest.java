package javapractice2026.Exception;
/*
1. Write a Java program that throws an exception and catch it using a try-catch block.
*/
public class ExceptionTest {
    public static void main(String[] args){
        int x = 10;
        int y = 0;
        try{
            double difference = (x/y);
            System.out.println("Difference is: "+difference);
        } catch(ArithmeticException e){
            System.out.println("Arithmatic exception: Divide by zero.");
        }
    }
}
