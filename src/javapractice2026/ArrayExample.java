package javapractice2026;

import java.util.Arrays;

public class ArrayExample {
    //array is the collection of values of same data type.

    public static void main(String[] args){
        String [] fruits ={"Apple","orange","banana"};

        fruits[0] = "pineapple";
        int num = fruits.length;
        System.out.println(fruits[0]);
        System.out.println("length of an array " +num);

        //Arrays.sort(fruits);
        Arrays.fill(fruits, "apple");

        for(int i = 0; i < num; i++){
            System.out.print(fruits[i]+ " ");
        }
        System.out.println(" ");
        for(String fruit : fruits){
            System.out.print(fruit+ " ");
        }
    }
}
