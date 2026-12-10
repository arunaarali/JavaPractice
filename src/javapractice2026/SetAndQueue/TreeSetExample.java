package javapractice2026.SetAndQueue;

import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/*

 */
public class TreeSetExample {
    public static void main(String[] args){
        TreeSet<String> treeSet = new TreeSet<>();

        //1. Write a Java program to create a new tree set, add some colors (string) and print out the tree set.
        treeSet.add("red");
        treeSet.add("yellow");
        treeSet.add("blue");
        treeSet.add("green");

        System.out.println("Tree set: "+treeSet);
        System.out.println("___________________________________");
        //2. Write a Java program to iterate through all elements in a tree set.
        Iterator<String> it = treeSet.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        System.out.println("___________________________________");

        //3. Write a Java program to add all the elements of a specified tree set to another tree set.
        TreeSet<String> treeSet1 = new TreeSet<>();
        treeSet1.addAll(treeSet);
        System.out.println("Copied tree set: "+treeSet1);

        System.out.println("___________________________________");

        //4. Write a Java program to create a reverse order view of the elements contained in a given tree set.
        System.out.println("Reversed tree set: "+treeSet.reversed());
        System.out.println("___________________________________");

        //5. Write a Java program to get the first and last elements in a tree set.

        if(!treeSet.isEmpty()){
            String firstElement = treeSet.first();
            String lastElement = treeSet.last();

            System.out.println("First element: "+firstElement);
            System.out.println("Last element: "+lastElement);
        }

    }
}
