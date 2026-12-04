package javapractice2026.Inheritance;
/*
Write a Java program to create a class called Animal with a method called makeSound().
   Create a subclass called Cat that overrides the makeSound() method to bark.
 */
//superclass
class Animal{

    public void makeSound(){
        System.out.println("Animal makes a sound!!");
    }
}

//subclass
class Cat extends Animal{
    @Override
    public void makeSound() {
        System.out.println("The cat meows...");
    }
}

public class AnimalMain {
    public static void main(String[] args){
        Animal animal1 = new Animal();
        Cat cat1 = new Cat();

        animal1.makeSound();
        cat1.makeSound();


    }
}
