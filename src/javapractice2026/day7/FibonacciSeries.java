package javapractice2026.day7;
/*
1.write java program for Fibonacci series
Ex:
In fibonacci series, next number is the sum of previous two numbers for example 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55 etc. The first two numbers of fibonacci series are 0 and 1.
 */
public class FibonacciSeries {
    public static void main(String[] args){
        int n = 10;
        int firstNum = 0;
        int secondNum = 1;

        int nextNum = 0;

        for(int i = 0; i<=n; i++){
            System.out.print(firstNum+" , ");
            nextNum = firstNum+secondNum;
            firstNum = secondNum;
            secondNum = nextNum;

        }
    }
}
