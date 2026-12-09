package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/*
10. Write a Java program to shuffle elements in a array list.

 */
public class ShuffleElements {

    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println("Original list: " +ListOfColors);

        Collections.shuffle(ListOfColors);

        System.out.println("Shuffled List: "+ListOfColors);

    }
}
