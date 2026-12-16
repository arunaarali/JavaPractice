package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args){

        //create arraylist and add elements to it
        List<String> myArrayList = new ArrayList<>();
        myArrayList.add("Volvo");
        myArrayList.add("BMW");
        myArrayList.add("Honda");
        myArrayList.add("Acura");

        System.out.println(myArrayList);

        //add elements at specific position. Arraylist follows insertion order
        myArrayList.add(0, "Tesla");
        System.out.println(myArrayList);

        //Access elements in arraylist
        System.out.println(myArrayList.getFirst());
        System.out.println(myArrayList.getLast());
        System.out.println(myArrayList.get(3));

        //change element in arraylist
        myArrayList.set(3, "volvo");
        System.out.println(myArrayList);

        //arraylist size
        System.out.println(myArrayList.size());

        //to delete elemnt
        myArrayList.remove(2);
        System.out.println(myArrayList);

        //loop through arraylist
        for(int i = 0; i<myArrayList.size(); i++){
            System.out.println(myArrayList.get(i));
        }
        System.out.println("-------------------------");
        //for each loop
        for(String car:myArrayList){
            System.out.println(car);
        }

//sort an arraylist
        System.out.println("_____________________");
        Collections.sort(myArrayList);
        System.out.println("Sorted list: "+myArrayList);

        //12. Write a Java program to extract a portion of a array list.
        System.out.println("portion of arraylist: "+myArrayList.subList(1,3));

        //13. Write a Java program to compare two array lists.
        ArrayList<String> myList2 = new ArrayList<>(10);
        myList2.add("Volvo");
        myList2.add("BMW");
        myList2.add("Ford");
        myList2.add("Mazda");
        System.out.println(myList2);

        System.out.println("Array lists are not same? " +myArrayList.equals(myList2));

        System.out.println("------------------------------");
        //14. Write a Java program of swap two elements in an array list.
        Collections.swap(myList2, 1,2);
        System.out.println("Swapped elements: "+myList2);

        //15. Write a Java program to join two array lists.

        myArrayList.addAll(myList2);
        System.out.println("Merged list: " +myArrayList);

        //16. Write a Java program to clone an array list to another array list.

        myList2.addAll(myArrayList);
        System.out.println("Cloned list: "+ myList2);

        //17. Write a Java program to empty an array list.
        myArrayList.clear();
        System.out.println("List emptied!! " +myArrayList);

        //18. Write a Java program to test an array list is empty or not.
        System.out.println(("Is my list empty? "+myArrayList.isEmpty()));

        //19. Write a Java program to trim the capacity of an array list the current list size.

         myList2.trimToSize();
        System.out.println("Array list after trim to size: "+myList2);

        //20. Write a Java program to increase the size of an array list.
        System.out.println("Current size: "+myList2.size());

        myList2.ensureCapacity(14);
        myList2.add("RollsRoyce");
        myList2.add("Mazda");
        myList2.add("ford");

        System.out.println(myList2);
        System.out.println("Updated size: "+myList2.size());

        //21. Write a Java program to replace the second element of a ArrayList with the specified element.
        myList2.set(1,"Mazda");
        System.out.println(myList2);


        //22. Write a Java program to print all the elements of a ArrayList using the position of the elements.
        for(int i =0; i< myList2.size(); i++){
            System.out.println("Position "+i+": "+myList2.get(i));
        }
    }
}
