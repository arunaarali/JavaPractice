package javapractice2026.Collections;

import java.util.*;

/*

 */
public class LinkedListEXample {

    public static void main(String[] args){

        LinkedList<Integer> myList = new LinkedList(Arrays.asList(12,8,5,23,16));

        System.out.println(myList);

        //1. Write a Java program to append the specified element to the end of a linked list.

        myList.addLast(15);
        System.out.println("updated list: "+myList);

        //2. Write a Java program to iterate through all elements in a linked list.
        System.out.println("Iterated list below:");
        for(int i=0; i<myList.size(); i++){
            System.out.println(myList.get(i));
        }

//3. Write a Java program to iterate through all elements in a linked list starting at the specified position.
        Iterator it = myList.listIterator(2);

        System.out.println("Iterating list from index 2");

        while(it.hasNext()){
            System.out.println(it.next());
        }

        //4. Write a Java program to iterate a linked list in reverse order.
        Collections.sort(myList, Collections.reverseOrder());

        System.out.println("Reversed list:");
        for(int num:myList){
            System.out.println(num);
        }

        //5. Write a Java program to insert the specified element at the specified position in the linked list.

        myList.set(4, 4);
        System.out.println("Updated list: "+myList);

        //12. Write a Java program to remove a specified element from a linked list.
        int elementRemove = 4;
        boolean isRemoved = myList.remove(Integer.valueOf(elementRemove));

        System.out.println("Element removed? "+isRemoved+ "\nUpdated list: "+myList);

       //13. Write a Java program to remove first and last element from a linked list.
        myList.removeFirst();
        myList.removeLast();

        System.out.println("Removed first and last element."+ myList);

         //15. Write a Java program of swap two elements in a linked list.
         Collections.swap(myList,0,1);
        System.out.println("Swapped list: "+myList);

        //16. Write a Java program to shuffle the elements in a linked list.
         Collections.shuffle(myList);
        System.out.println("Shuffled list: "+myList);

       // 17. Write a Java program to join two linked lists.
         LinkedList<Integer> myList2 = new LinkedList<>(List.of(12,34,25,8,9));
        System.out.println("List 2:"+myList2);


        myList.addAll(myList2);
        System.out.println("New list: "+myList);

        //18. Write a Java program to clone an linked list to another linked list.
        LinkedList<Integer> myList3 = new LinkedList<>();

        myList3.addAll(myList2);
        System.out.println("List 3: "+myList3);

        //19. Write a Java program to remove and return the first element of a linked list.
         int removedNum = myList3.pop();
        System.out.println("Removed First element: "+removedNum);
        System.out.println("List after first num removed: "+myList3);

        //20. Write a Java program to retrieve but does not remove, the first element of a linked list.
        System.out.println("First element of list 3: "+myList3.getFirst());

        //21. Write a Java program to retrieve but does not remove, the last element of a linked list.
        System.out.println("Last element of list 3: "+myList3.getLast());

        //22. Write a Java program to check if a particular element exists in a linked list.
        int target = 8;

        if(myList3.contains(target)){
            System.out.println("Target element "+target+" exists!!");
        }


        //23. Write a Java program to convert a linked list to array list.
        ArrayList<Integer> arrayList = new ArrayList<>(myList3);
        System.out.println("Linked list converted to array list: "+arrayList);

        //24. Write a Java program to compare two linked lists.
        boolean isEqual = myList2.equals(myList3);

        System.out.println("Are lists equal: "+isEqual);

        //26. Write a Java program to replace an element in a linked list.

        myList3.set(2,45);
        System.out.println("Updated list 3: "+myList3);
        //14. Write a Java program to remove all the elements from a linked list.

        myList.clear();
        System.out.println("List emptied: "+myList);

        //25. Write a Java program to test an linked list is empty or not.
        if(myList.isEmpty()){
            System.out.println("List 1 is emptied");
        }
        else {
            System.out.println("List 1 is not empty");
        }








    }

}
