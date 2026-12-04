package javapractice2026.Interface;

public class ResizableMain {
    public static void main(String[] args){
        Rectangle1 rectangle1 = new Rectangle1(1,2);

        System.out.println("Initial width and height values");
        rectangle1.printDimensions();

        rectangle1.resizeWidth(10);
        rectangle1.resizeHeight(20);

        System.out.println("Modified values");
        rectangle1.printDimensions();


    }
}
