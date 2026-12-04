package javapractice2026.Encapsulation;
/*
5. Write a Java program to create a class called Circle with a private instance variable radius.
Provide public getter and setter methods to access and modify the radius variable.
However, provide two methods called calculateArea() and calculatePerimeter() that return the calculated area and perimeter based on the current radius value.

 */
class Circle{
    private double radius;

    //constructor(default and parameterised to initialize the Circle object
    public Circle() {
        this.radius = 0.0;
    }

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius(){
        return radius;
    }

    // Public setter method with basic validation
    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius cannot be negative.");
        }
    }

    // Method to calculate area: π * r²
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate perimeter (circumference): 2 * π * r
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }





}
public class CircleMain {
    public static void main(String[] args){
        Circle circle1 = new Circle(1.5);

        //access radius.
        System.out.println("Current radius: "+circle1.getRadius());
        System.out.printf("Area: %.2f%n", circle1.calculateArea());
        System.out.printf("Perimeter: %.2f%n", circle1.calculatePerimeter());

        System.out.println("--------------------------------------------------");
        //modify radius
        circle1.setRadius(2.0);
        // Access radius and display calculated values
        System.out.println("modified radius: " + circle1.getRadius());
        System.out.printf("Area: %.2f%n", circle1.calculateArea());
        System.out.printf("Perimeter: %.2f%n", circle1.calculatePerimeter());


    }
}
