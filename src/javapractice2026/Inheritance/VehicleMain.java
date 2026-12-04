package javapractice2026.Inheritance;

/*
. Write a Java program to create a class called Vehicle with a method called drive().
   Create a subclass called Car that overrides the drive() method to print "Repairing a car".
 */

//superclass
class Vehicle {

    public void drive() {
        System.out.println("All vehicles drive");
    }
}
    //subclass
    class Car extends Vehicle{
        @Override
        public void drive(){
            System.out.println(" Repairing a car.");
        }



}
public class VehicleMain {

    public static void main(String[] args){
        Vehicle vehicle1 = new Vehicle();
        Car car1 = new Car();

        vehicle1.drive();
        car1.drive();
    }

}
