package javapractice2026.Inheritance;
/*
3. Write a Java program to create a class called Shape with a method called getArea().
Create a subclass called Rectangle that overrides the getArea() method to calculate the area of a rectangle.

 */
//superclass
class Shape{
    private double area;

    public double getArea(double width, double height){
        return area;
    }
}

//subclass
class Rectangle extends Shape{

    private double width;
    private double height;

    @Override
    public double getArea(double width, double height){
        return width * height;

    }
}

public class ShapeMain {

    public static void main(String[] args){
        Shape shape1 = new Shape();
        Rectangle rectangle1 = new Rectangle();


        System.out.println("Area of rectangle is: "+rectangle1.getArea(1.2, 3.5));
    }
}
