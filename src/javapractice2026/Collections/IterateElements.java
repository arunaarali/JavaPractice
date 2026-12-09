package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
2. Write a Java program to iterate through all elements in a array list.

 */
public class IterateElements {
    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        for(String color: ListOfColors) {

            System.out.println(color);
        }
    }
}
