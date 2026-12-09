package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;

/*
7. Write a Java program to search an element in a array list.

 */
public class SearchElement {

    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println(ListOfColors);

        String searchColor = "Yellow";

        for(String color: ListOfColors){
            if(color.matches(searchColor)){
                System.out.println("Search Element "+searchColor+" found!!");
            }
        }
    }
}
