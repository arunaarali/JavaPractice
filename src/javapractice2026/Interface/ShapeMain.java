package javapractice2026.Interface;

public class ShapeMain{

 public static void main(String[] args){
  Circle circle = new Circle(1.2);
  Rectangle rectangle = new Rectangle(1,2);
  Triangle triangle = new Triangle(1,2,3);

  System.out.printf("Area of rectangle is: %.2f%n", rectangle.getArea());
  System.out.printf("Area of circle is: %.2f%n", circle.getArea());
  System.out.printf("Area of triangle is: %.2f%n", triangle.getArea());

 }
 }
