package javapractice2026.Polymorphism;
/*
2. Write a Java program to create a class Vehicle with a method called speedUp().
Create two subclasses Car and Bicycle. Override the speedUp() method in each subclass to increase the vehicle's speed differently.

 */

//supeclass
class Vehicle{

    public void speedUp(){
        System.out.println(" Vehicles will have different speed.");
    }

}

//subclass Car
class Car extends Vehicle{

    @Override
    public void speedUp(){
        System.out.println("Car speed is more.");
    }

}

//subclass Bicycle
class Bicycle extends Vehicle{
    @Override
    public void speedUp(){
        System.out.println("Bicycle speed is less.");
    }
}

public class VehicleMain {

    public static void main(String[] args){
        Vehicle vehicle1 = new Vehicle();
        Car car1 = new Car();
        Bicycle bicycle1 = new Bicycle();

        vehicle1.speedUp();
        car1.speedUp();
        bicycle1.speedUp();
    }
}
