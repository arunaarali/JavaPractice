package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
6. Write a Java program to remove the third element from a array list.

 */
public class RemoveElement {

    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println("Original List: "+ListOfColors);


        ListOfColors.remove(2);
        System.out.println("New list after removing 3rd element: "+ListOfColors);
    }
}
