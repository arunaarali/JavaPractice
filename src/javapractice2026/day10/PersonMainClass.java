package javapractice2026.day10;
/*1. Write a Java program to create a class called "Person" with a name and age attribute. Create two instances of the "Person" class, set their attributes using the constructor, and print their name and age.
 */
 class Person {
     String name;
     int age;

     //constructor
    public Person(String name, int age){
        this.name = name;
        this.age = age;

    }

    //Getter method
    public String getName(){
        return name;

    }

    public int getAge(){
          return age;
    }

 }
 public class PersonMainClass{
    public static void main(String[] args){
        Person p1 = new Person("Amanda", 26);
        Person p2 = new Person("Rob",35 );

        //Printing name and age
        System.out.println("Person 1: Name= "+p1.getName()+", Age = "+p1.getAge());

        System.out.println("Person 2: Name= "+p2.getName()+", Age = "+p2.getAge());

    }
}
