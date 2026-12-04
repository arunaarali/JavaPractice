package javapractice2026.Interface;
/*
3. Write a Java program to create an interface Flyable with a method called fly_obj().
Create three classes Spacecraft, Airplane, and Helicopter that implement the Flyable interface.
Implement the fly_obj() method for each of the three classes.

 */
public interface Flyable {

    void fly_obj();
}

class SpaceCraft implements Flyable{

    @Override
    public void fly_obj() {
        System.out.println("Spacecraft is launching into space.");

    }
}

class Airplane implements Flyable {

    @Override
    public void fly_obj() {
        System.out.println("Airplane is soaring through the clouds.");

    }
}

class Helicopter implements Flyable{

        @Override
        public void fly_obj() {
            System.out.println("Helicopter is hovering in the air.");

        }
    }

