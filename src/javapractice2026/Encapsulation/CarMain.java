package javapractice2026.Encapsulation;
/*
6. Write a Java program to create a class called Car with private instance variables company_name, model_name, year, and mileage.
Provide public getter and setter methods to access and modify the company_name, model_name, and year variables. However, only provide a getter method for the mileage variable.

 */

class Car {
    // Private instance variables
    private String company_name;
    private String model_name;
    private int year;
    private double mileage;

    // Constructor to initialize the Car object (including read-only mileage)
    public Car(String company_name, String model_name, int year, double mileage) {
        this.company_name = company_name;
        this.model_name = model_name;
        this.year = year;
        this.mileage = mileage;
    }

    // Getter and Setter for company_name
    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    // Getter and Setter for model_name
    public String getModel_name() {
        return model_name;
    }

    public void setModel_name(String model_name) {
        this.model_name = model_name;
    }

    // Getter and Setter for year
    public int getYear() {
        return year;
    }

    public class CarMain {
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Getter only for mileage (read-only)
    public double getMileage() {
        return mileage;
    }
}

public class CarMain{
    public static void main(String[] args) {
        // Create a Car instance
        Car myCar = new Car("Toyota", "Camry", 2022, 15400.5);

        // Modify values using setter methods
        myCar.setCompany_name("Honda");
        myCar.setModel_name("Accord");
        myCar.setYear(2024);

        // Retrieve and print values using getter methods
        System.out.println("Company: " + myCar.getCompany_name());
        System.out.println("Model: " + myCar.getModel_name());
        System.out.println("Year: " + myCar.getYear());
        System.out.println("Mileage: " + myCar.getMileage() + " miles");
    }
}
