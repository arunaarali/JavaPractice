package javapractice2026.Exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
3. Write a Java program to create a method that reads a file and throws an exception if the file is not found.

 */
public class ExceptionTest3 {

    public static void main(String[] args){

        File myFile = new File("NewFile.txt");

        try(Scanner sc = new Scanner(myFile)) {
            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                System.out.println(data);
            }
        }catch(FileNotFoundException e){
            System.out.println("An error occurred");
            e.printStackTrace();
        }
    }
}
