package javapractice2026.Exception;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/*
5. Write a Java program that reads a file and throws an exception if the file is empty.

 */
public class ExceptionTest5 {

    public static void main(String[] args){

        File myFile = new File("TestFile1.txt");

        try{
            Scanner sc = new Scanner(myFile);
            while(!sc.hasNextLine()){
                throw new IOException("File is empty!!");
            }
            System.out.println("File is not empty.");
            sc.close();

        }catch(IOException e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

    }

}
