package javapractice2026.day8;
/*
6. Write a Java program to find the index of an array element.

 */
public class IndexOfElement {
    public static void main(String[] args){
        int[] array = {1,2,3,4,5,6};
        int arraySize = 6;
        int arrayElement = 4;

        for(int i=0; i<arraySize; i++){
            if(array[i] == arrayElement){
                System.out.println("Index of an array element is: "+i);
                break;
            }
        }

    }
}
