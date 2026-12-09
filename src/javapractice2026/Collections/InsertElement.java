package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
3. Write a Java program to insert an element into the array list at the first position.

 */
public class InsertElement {
    public static void main(String[] args) {
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        //Array list before inserting an element at first position
        System.out.println("Original List: "+ListOfColors);

        System.out.println("----------------------");

        ListOfColors.add(0,"Purple");
        System.out.println("Modified list: "+ListOfColors);
    }
}
