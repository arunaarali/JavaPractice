package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
4. Write a Java program to retrieve an element (at a specified index) from a given array list.

 */
public class RetrieveFromIndex {
    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println(ListOfColors);

        String firstElement = ListOfColors.get(0);
        System.out.println("first element: "+firstElement);

        String lastElement = ListOfColors.get(3);
        System.out.println("last element: "+lastElement);
    }
}
