package javapractice2026.day8;

import java.util.Arrays;

/*
18. Write a Java program to find the second smallest element in an array.

 */
public class SecondSmallest {
    public static void main(String[] args){
        int[] arr = {10,30,35,22,18};
        int n = arr.length;

        System.out.println("Array "+(Arrays.toString(arr)));
        Arrays.sort(arr);

        System.out.println("Sorted Array: "+(Arrays.toString(arr)));

        for (int i = 0; i < n; i++){
            if(arr[i] < arr[i+1]){
                System.out.println(" Second smallest: "+arr[i+1]);
                break;
            }
        }

    }
}
