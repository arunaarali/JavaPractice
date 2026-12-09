package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
1. Write a Java program to create a new array list, add some colors (string) and print out the collection.
 */
public class CreateArrayList {

    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println(ListOfColors);
    }
}
