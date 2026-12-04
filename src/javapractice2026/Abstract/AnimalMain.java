package javapractice2026.Abstract;
/*
1. Write a Java program to create an abstract class Animal with an abstract method called sound().
Create subclasses Lion and Tiger that extend the Animal class and implement the sound() method to make a specific sound for each animal.

 */
 abstract class Animal {

    public abstract void sound();
}

// Subclass Lion extending Animal
class Lion extends Animal {
    @Override
    public void sound() {
        System.out.println("Lion roars: Roar!");
    }
}

 class Tiger extends Animal{
    @Override
    public void sound() {
        System.out.println("Tiger Roars as well!!");
    }
}

public class AnimalMain{

    public static void main(String[] args) {
        Lion lion1 = new Lion();
        Tiger tiger1 = new Tiger();

        lion1.sound();
        tiger1.sound();
    }
}