package javapractice2026.day10;

import java.util.Scanner;

/*
4. Write a Java program to create a class called "Circle" with a radius attribute.
You can access and modify this attribute. Calculate the area and circumference of the circle.
*/
class Circle{
    private double radius;


    // constructor to initialize circle class
    public Circle(double radius){
        this.radius = radius;
    }

    //getter method to access radius
    public double getRadius(){
        return radius;
    }

    //setter method to modify radius
    public void setRadius(double radius){
        this.radius = radius;
    }

    //Method to calculate the area of circle
    public double getAreaCircle(){
        return  (Math.PI * radius * radius);
    }

    //method to calculate circumference of circle
    public double getCircumference(){
        return (2 * (Math.PI)* radius);
    }
}
public class CircleMain {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter radius of the circle: ");
        double radius = sc.nextDouble();

        Circle circle1 = new Circle(radius);

        System.out.printf("Area of circle is: %.2f%n", circle1.getAreaCircle());

        System.out.printf("Circumference of circle is equal to: %.2f%n ", circle1.getCircumference());

        // Modify the radius using the setter method
        circle1.setRadius(5.2);

        System.out.println("-------------------------------------");

        System.out.println("Modified Radius: " + circle1.getRadius());
        System.out.printf("New Area: %.2f%n", circle1.getAreaCircle());
        System.out.printf("New Circumference: %.2f%n", circle1.getCircumference());


    }
}
