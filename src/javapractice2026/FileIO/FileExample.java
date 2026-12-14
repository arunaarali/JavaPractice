package javapractice2026.FileIO;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileExample {
    public static void main(String[] args) throws IOException {

        //Create new text file
        File myFile = new File("TestFile.txt");

        try {
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists!!");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        //Write text file
        FileWriter myFileWriter = new FileWriter("TestFile.txt");
        try{
            System.out.println("Writing the file.");
            myFileWriter.write("Files class in Java are interesting!!");
            myFileWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        //Read text file using scanner class
        //try with resource so  that scanner will close automatically
        try(Scanner sc = new Scanner(myFile)){
            while(sc.hasNextLine()){
                String data = sc.nextLine();
                System.out.println(data);
            }

        }catch (FileNotFoundException e){
            System.out.println("An error occurred");
            e.printStackTrace();
        }
/*
        //delete file
        if(myFile.delete()){
            System.out.println("File is deleted: "+myFile.getName());
        }else{
            System.out.println("Failed to delete the file");
        }
        */

    }
}

