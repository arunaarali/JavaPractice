package javapractice2026.Polymorphism;
/*
3. Write a Java program to create a base class Shape with a method called calculateArea().
Create three subclasses: Circle, Rectangle, and Triangle. Override the calculateArea() method in each subclass to calculate and return the shape's area.

 */

import static java.lang.Math.PI;

class Shape{
    private double area;

    public double calculateArea(){
        return 0.0;
    }
}

//sublclass
class Circle extends Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }
    @Override
    public double calculateArea(){
        return  Math.PI * radius * radius;
    }
}

//subclass
class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }
    @Override
    public double calculateArea(){
        return (width * height);

    }
}

class Triangle extends Shape{
    private double height;
    private double base;

    public Triangle(double height, double base){
        this.height = height;
        this.base = base;
    }
    @Override
    public double calculateArea() {
        return (height * base)/2;
    }
}

public class ShapeMain {

    public static void main(String[] args){
        Shape shape1 = new Shape();
        Rectangle rectangle1 = new Rectangle(1.2, 3.5);
        Circle circle1 = new Circle(1.2);
        Triangle triangle1 = new Triangle(1.2, 3.5);


        System.out.println("Area of rectangle is: "+rectangle1.calculateArea());
        System.out.println("Area of Circle is: "+circle1.calculateArea());
        System.out.println("Area of Triangle is: "+triangle1.calculateArea());


    }
}

