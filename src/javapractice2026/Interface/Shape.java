package javapractice2026.Interface;
/*
1. Write a Java program to create an interface Shape with the getArea() method.
Create three classes Rectangle, Circle, and Triangle that implement the Shape interface. Implement the getArea() method for each of the three classes.

 */
public interface Shape {

    public double getArea();

}

 class Rectangle implements Shape{
     private double length;
     private double width;

     Rectangle(double length, double width){
         this.length = length;
         this.width = width;
     }

     @Override
     public double getArea() {
        return length * width;
     }
 }

 class Circle implements Shape{
     private double radius;

     Circle(double radius){
         this.radius = radius;
     }

     @Override
     public double getArea() {
         return Math.PI * radius * radius;
     }
 }

 class Triangle implements Shape{
     private double side1;
     private double side2;
     private double side3;

     Triangle(double side1, double side2, double side3){
         this.side1 = side1;
         this.side2 = side2;
         this.side3 = side3;
     }

     @Override
     public double getArea() {
         return (side1+side2+side3)/2;
     }
 }

