package javapractice2026.day8;
/*
17. Write a Java program to find the second largest element in an array.

 */
import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args){
        int[] arr = {10,30,35,22,18};
        int n = arr.length;

        System.out.println("Array "+(Arrays.toString(arr)));
        Arrays.sort(arr);

        System.out.println("Sorted Array: "+(Arrays.toString(arr)));

        for (int i = n-1; i >= 0; i--){
            if(arr[i-1] < arr[i]){
                System.out.println(" Second largest: "+arr[i-1]);
                break;
            }
        }

    }
}
