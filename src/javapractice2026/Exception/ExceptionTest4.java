package javapractice2026.Exception;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/*
4. Write a Java program that reads a list of numbers from a file and throws an exception if any of the numbers are positive.

 */
public class ExceptionTest4 {

    public static void main(String[] args){

        File myFile = new File("TestFile.txt");

        try{
            Scanner sc = new Scanner((myFile));
            while(sc.hasNextInt()){
                int num = sc.nextInt();
                if(num > 0) throw new IOException("Number is positive");
            }
            System.out.println("All numbers were negative.");
            sc.close();

        }
        catch(IOException e){
            System.out.println("An error occurred");
            e.printStackTrace();
        }


    }

}
