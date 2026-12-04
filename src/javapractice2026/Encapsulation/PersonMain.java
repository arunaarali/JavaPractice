package javapractice2026.Encapsulation;
/*
1. Write a Java program to create a class called Person with private instance variables name, age. and country.
Provide public getter and setter methods to access and modify these variables.
 */
class Person{
    private String name;
    private int age;
    private String country;

    public Person(String name, int age, String country){
        this.name = name;
        this.age = age;
        this.country = country;

    }

    //getters to access the variables
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getCountry(){
        return country;
    }

    //setters to modify the values
    public void setName(String name){
          this.name = name;
    }

    public void setAge(int age){
           this.age = age;
    }
    public void setCountry(String country){
            this.country = country;
    }
}
public class PersonMain {
    public static void main(String[] args){
        Person person1 = new Person("Amanda", 27, "USA");
        Person person2 = new Person("Robby", 29, "Australia");
        Person person3 = new Person("Raj", 26, "India");

        System.out.println("Person name, age and country are: "+person1.getName()+","+person1.getAge()+","+ person1.getCountry());
        System.out.println("Person name, age and country are: "+person2.getName()+","+person2.getAge()+","+ person2.getCountry());
        System.out.println("Person name, age and country are: "+person3.getName()+","+person3.getAge()+","+ person3.getCountry());

        //modify values using setters
        person1.setName("Alexa");
        person2.setAge(32);
        person3.setCountry("USA");

        System.out.println("-------------------------------------------------------");
        System.out.println("Person name, age and country are: "+person1.getName()+","+person1.getAge()+","+ person1.getCountry());
        System.out.println("Person name, age and country are: "+person2.getName()+","+person2.getAge()+","+ person2.getCountry());
        System.out.println("Person name, age and country are: "+person3.getName()+","+person3.getAge()+","+ person3.getCountry());

    }

}
