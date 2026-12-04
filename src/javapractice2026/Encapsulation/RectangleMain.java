package javapractice2026.Encapsulation;
/*
3. Write a Java program to create a class called Rectangle with private instance variables length and width.
Provide public getter and setter methods to access and modify these variables.

 */

class Rectangle{
    private double length;
    private double width;

    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }
    public Rectangle(double length, double width){
        setLength(length);
        setWidth(width);
    }

    //getter methods to access the values
    public double getLength(){
        return length;
    }

    public double getWidth(){
        return width;
    }

    //setter methods to modify values
    public void setLength(double length) {
        this.length = length;
    }
    public void setWidth(double width) {
        this.width = width;
    }
}
public class RectangleMain {
    public static void main(String[] args){
        Rectangle rectangle = new Rectangle();

        rectangle.setLength(2.5);
        rectangle.setWidth(2.3);

        System.out.println("Length of a rectangle: "+rectangle.getLength());
        System.out.println("Width of a rectangle: "+rectangle.getWidth());

    }
}
