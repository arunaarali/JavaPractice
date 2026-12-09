package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
5. Write a Java program to update specific array element by given element.

 */
public class UpdateArrayElement {
    public static void main(String[] args){
        List<String> ListOfColors = new ArrayList<>();
        ListOfColors.add("Red");
        ListOfColors.add("Green");
        ListOfColors.add("Yellow");
        ListOfColors.add("Blue");

        System.out.println(ListOfColors);

        System.out.println("-----------------------");


                ListOfColors.set(2, "Pink");
                System.out.println(ListOfColors);
             }

    }




