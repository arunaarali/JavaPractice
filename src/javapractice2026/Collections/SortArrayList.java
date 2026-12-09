package javapractice2026.Collections;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/*
8. Write a Java program to sort a given array list.

 */
public class SortArrayList {
    public static void main(String[] args){
        List<Integer> newList = new ArrayList<>();

        Scanner sc = new Scanner((System.in));
        System.out.println("Enter Array list size: ");
        int arrayListSize = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter array list elements: ");
        for(int i = 0; i<arrayListSize; i++){
            newList.add(sc.nextInt());
        }
        System.out.println(newList);

        Collections.sort(newList);

        System.out.println("Sorted Array List: "+newList);

        sc.close();


    }
}
