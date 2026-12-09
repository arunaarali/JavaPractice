package javapractice2026.Collections;

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


/*
11. Write a Java program to reverse elements in a array list.
 */
public class ReverseArrayList {

    public static void main(String[] args){
        List<Integer> originalList = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        //Enter size of an array list
        System.out.println("Array Size: ");
        int arraySize = sc.nextInt();
        sc.nextLine();

        //Enter array elements
        for(int i=0; i<arraySize; i++){
            originalList.add(sc.nextInt());
        }
        System.out.println("Original List: "+originalList);

        //Reverse the array
        Collections.reverse(originalList);
        System.out.println(originalList);
        }


    }

