package javapractice2026.Abstract;
/*2. Write a Java program to create an abstract class Shape with abstract methods calculateArea() and calculatePerimeter().
Create subclasses Circle and Triangle that extend the Shape class and implement the respective methods to calculate the area and perimeter of each shape.
 */

abstract class Shape{
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}

class Circle extends Shape{
    private double radius;

    Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        double area = Math.PI * radius * radius;
        return area;
    }

    @Override
    public double calculatePerimeter() {
         double perimeter = 2 * Math.PI * radius;
         return perimeter;
    }
}

class Triangle extends Shape{
    private double side1;
    private double side2;
    private double side3;

    Triangle(double side1, double side2, double side3){
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
            }
    @Override
    //calculate area using haron method
    public double calculateArea() {
        double s = (side1 + side2 + side3)/2;
        double area = Math.sqrt(s* (s-side1) * (s-side2) * (s-side3));
        return area;
    }

    @Override
    public double calculatePerimeter() {
        double perimeter = side1 + side2 + side3;
        return perimeter;
    }
}

public class ShapeMain {

    public static void main(String[] args){
        Shape circle1 = new Circle(1.2);
        Shape triangle1 = new Triangle(1,2,3);

        circle1.calculateArea();
        circle1.calculatePerimeter();

        System.out.printf(" Area of the Circle is: %.2f%n",circle1.calculateArea());
        System.out.printf("Perimeter of the Circle is: %.2f%n", circle1.calculatePerimeter());

        triangle1.calculateArea();
        triangle1.calculatePerimeter();
        System.out.printf(" Area of the Triangle is: %.2f%n", triangle1.calculateArea());
        System.out.printf("Perimeter of the Triangle is: %.2f%n", triangle1.calculatePerimeter());

    }
}
