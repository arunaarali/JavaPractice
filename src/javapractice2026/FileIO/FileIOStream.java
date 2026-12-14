package javapractice2026.FileIO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class FileIOStream {

    public static void main(String[] args){

        //To create and write to the file
        try {
            FileOutputStream outputStream = new FileOutputStream("NewFile.txt");
            String s = "My first I/O stream file.";

            byte[] b = s.getBytes();

            outputStream.write(b);
            outputStream.close();

        }
        catch(Exception e){
            System.out.println(e);
        }

        //To read from the file
        try {
            FileInputStream inputStream = new FileInputStream("NewFile.txt");
            int i = inputStream.read(); //read the line
            System.out.println((char) i); //To read a single character

            int byteRead; //To read all characters in a file
            while((byteRead = inputStream.read()) != -1){
                System.out.println((char)byteRead);
            }
            inputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }




    }
}
