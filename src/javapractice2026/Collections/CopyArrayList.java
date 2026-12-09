package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
9. Write a Java program to copy one array list into another.

 */
public class CopyArrayList {

    public static void main(String[] args){
        List<Integer> originalList = new ArrayList<>();
        List<Integer> copiedList = new ArrayList<>();

        Scanner sc = new Scanner((System.in));
        System.out.println("Enter Array list size: ");
        int arrayListSize = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter array list elements: ");
        for(int i = 0; i<arrayListSize; i++){
            originalList.add(sc.nextInt());
        }
        System.out.println("Original List: "+ originalList);

        copiedList.addAll(originalList);

        System.out.println("Copied List: "+copiedList);

    }
}
