package javapractice2026.Polymorphism;
/*
1. Write a Java program to create a base class Animal (Animal Family) with a method called Sound().
Create two subclasses Bird and Cat. Override the Sound() method in each subclass to make a specific sound for each animal.

 */
//superclass
class Animal{
    public void sound(){
        System.out.println("Animals make sound!!");
    }
}

//subclass Bird
class Bird extends Animal{
    @Override
    public void sound() {
        System.out.println("Bird chirps!!");
    }
}

//subclass cat
class Cat extends Animal{
    @Override
    public void sound() {
        System.out.println("Cat meows!!");
    }
}

public class AnimalMain {
    public static void main(String[] args){
        Animal animal1 = new Animal();
        Bird bird1 = new Bird();
        Cat cat1 = new Cat();

        animal1.sound();
        bird1.sound();
        cat1.sound();
    }
}
