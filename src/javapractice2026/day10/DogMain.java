package javapractice2026.day10;
/*
2. Write a Java program to create a class called "Dog" with a name and breed attribute. Create two instances of the "Dog" class,
set their attributes using the constructor and modify the attributes using the setter methods and print the updated values.
 */

 class Dog{
     private String name;
     private String breed;

     //constructor to initialize the dog class
     public Dog(String name, String breed){
         this.name = name;
         this.breed = breed;
     }

     public String getDogName(){
         return name;
     }

     public String getBreed(){
         return breed;
     }

     public void setDogName(String name){
         this.name = name;
     }

     public void setBreed(String breed){
          this.breed = breed;
     }


 }


public class DogMain {
     public static void main(){

         Dog d1 = new Dog("Rocky","Germen shepherd");
         Dog d2 = new Dog("Spot","Pomeranian ");
         System.out.println("Original values: ");
         System.out.println("Dog 1: Name= "+d1.getDogName()+" Breed = "+d1.getBreed());
         System.out.println("Dog 2: Name= "+d2.getDogName()+" Breed = "+d2.getBreed());

         //using setter method to modify values
         d1.setDogName("Charlie");
         d1.setBreed("Australan Shepherd");

         d2.setDogName("Johny");
         d2.setBreed("Golden Retriever");

         //modified output
         System.out.println("------------------------------------");
         System.out.println("updated values: ");
         System.out.println("Dog 1: Name= "+d1.getDogName()+" Breed = "+d1.getBreed());
         System.out.println("Dog 2: Name= "+d2.getDogName()+" Breed = "+d2.getBreed());

     }
}
