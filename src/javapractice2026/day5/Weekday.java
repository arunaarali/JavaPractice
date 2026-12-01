package javapractice2026.day5;
import java.util.Scanner;
/*
5. Write a Java program that takes a number from the user and generates an integer between 1 and 7. It displays the weekday name.

Test Data
Input number: 3
Expected Output :
Wednesday
 */
public class Weekday {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input number: ");
        int a = scanner.nextInt();

        if(a>=1 && a<=7) {
            switch (a) {
                case 1:
                    System.out.println("Monday");
                    break;

                case 2:
                    System.out.println("Tuesday");
                    break;

                case 3:
                    System.out.println("Wednesday");
                    break;

                case 4:
                    System.out.println("Thursday");
                    break;

                case 5:
                    System.out.println("Friday");
                    break;

                case 6:
                    System.out.println("Saturday");
                    break;

                case 7:
                    System.out.println("Sunday");
                    break;
            }

            }else{
            System.out.println("Enter a valid number between 1 and 7");
        }
        scanner.close();
    }
}
