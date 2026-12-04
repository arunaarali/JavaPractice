package javapractice2026.day10;
/*
3. Write a Java program to create a class called "Rectangle" with width and height attributes. Calculate the area and perimeter of the rectangle.
 */

import java.util.Scanner;

class Rectangle{
  private int width;
  private int height;


     public int area(int width, int height){

      return width * height;
  }

  public int perimeter(int width,int height){

      return  2 * (width * height);
  }


 }
public class MainRectangle {
  public static void main(String[] args){

   Scanner sc = new Scanner(System.in);
   System.out.println("Enter width and height of a rectangle: ");
   int width = sc.nextInt();
   int height = sc.nextInt();

   Rectangle r1 = new Rectangle();
   int rectangleArea = r1.area(width, height);
   int rectanglePerimeter = r1.perimeter(width, height);

   System.out.println("Area: "+rectangleArea);
   System.out.println("Perimeter: "+rectanglePerimeter);
  }

}
