package javapractice2026.SetAndQueue;

import java.util.*;

public class HashsetExample {

    public static void main(String[] args){

        HashSet<Integer> hashset1 = new HashSet<>(Arrays.asList(12,35,10,48,25));

        System.out.println("Original Hashset: "+hashset1);

        //1. Write a Java program to append the specified element to the end of a hash set.
        hashset1.add(15);

        System.out.println("Updated Hashset: "+hashset1);

        //2. Write a Java program to iterate through all elements in a hash list.
        Iterator<Integer> it = hashset1.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        //3. Write a Java program to get the number of elements in a hash set.
        int length = hashset1.size();
        System.out.println("Number of elements in a hash set: "+length);

        //4. Write a Java program to empty an hash set.

        hashset1.removeAll(hashset1);
        System.out.println(hashset1);

        //5. Write a Java program to test a hash set is empty or not.
        if(hashset1.isEmpty()) {
            System.out.println("Is hash set empty: " + true);
        }else {
            System.out.println("Not empty");
        }

        System.out.println("_____________________________________________");

        //6. Write a Java program to clone a hash set to another hash set.
        HashSet<String> hashset2 = new HashSet<>(Arrays.asList("red","blue","orange","purple"));
        System.out.println("Original Hashset: "+hashset2);
        HashSet<String> hashsetCopy = new HashSet<>(hashset2);

        System.out.println("Copied hashset: "+hashsetCopy);

        System.out.println("______________________________________");

        //7. Write a Java program to convert a hash set to an array.
        String[] array = hashset2.toArray(new String[0]);
        System.out.println("Converted from hash set to an array: " +Arrays.toString(array));

        System.out.println("______________________________________");

       //8. Write a Java program to convert a hash set to a tree set.
        TreeSet<String> treeset = new TreeSet<>(hashset2);
        System.out.println("Tree set: "+treeset);

        System.out.println("_____________________________________");

        //9. Write a Java program to convert a hash set to a List/ArrayList.
        List<String> arrayList = new ArrayList<>(hashset2);
        System.out.println("Array List: "+ arrayList);

        System.out.println("_________________________");

        //10. Write a Java program to compare two hash set.
        HashSet<Integer> hashSetA = new HashSet<>(Arrays.asList(2,3,6,8,4,8));
        HashSet<Integer> hashsetB = new HashSet<>(hashSetA);

        System.out.println("Copied hashset: "+hashsetB);

        System.out.println("___________________________");
        //11. Write a Java program to compare two sets and retain elements which are same on both sets.

        int target = 6;
        hashsetB.remove(target);

        System.out.println("Updated hash set B: "+hashsetB);

        HashSet<Integer> common = new HashSet<>(hashSetA);
        common.retainAll(hashsetB);
        System.out.println("Common elements in both hash sets: "+common);


    }
}
