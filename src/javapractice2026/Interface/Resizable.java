package javapractice2026.Interface;
/*
5. Write a Java program to create an interface Resizable with methods resizeWidth(int width) and resizeHeight(int height) that allow an object to be resized.
Create a class Rectangle that implements the Resizable interface and implements the resize methods.

 */


public interface Resizable {

    void resizeWidth(int width);
    void resizeHeight(int height);

    }



   class Rectangle1 implements Resizable{
       private int width;
       private int height;

       // Constructor to initialize dimensions
       public Rectangle1(int width, int height) {
           this.width = width;
           this.height = height;
       }

       @Override
       public void resizeWidth(int width) {
           if(width > 0 ){
               this.width = width;
           }else{
               System.out.println("Width should be positive.");
           }

       }

       @Override
       public void resizeHeight(int height) {
           if(height > 0 ){
               this.height = height;
           }else{
               System.out.println("Height should be positive.");
           }

       }

       // Helper method to display current dimensions
       public void printDimensions() {
           System.out.println("Rectangle -> Width: " + width + ", Height: " + height);
       }
   }

