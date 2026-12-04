package javapractice2026.Encapsulation;
/*
4. Write a Java program to create a class called Employee with private instance variables employee_id, employee_name, and employee_salary.
Provide public getter and setter methods to access and modify the id and name variables, but provide a getter method for the salary variable that returns a formatted string.
*/

class Employee{
    // Private instance variables
    private int employee_id;
    private String employee_name;
    private double employee_salary;

    // Constructor to initialize the Employee object
    public Employee(int employee_id, String employee_name, double employee_salary) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_salary = employee_salary;
    }

    // Getter and Setter for employee_id
    public int getEmployeeId() {
        return employee_id;
    }

    public void setEmployeeId(int employee_id) {
        this.employee_id = employee_id;
    }

    // Getter and Setter for employee_name
    public String getEmployeeName() {
        return employee_name;
    }

    public void setEmployeeName(String employee_name) {
        this.employee_name = employee_name;
    }

    // Getter for employee_salary returning a formatted string
    public String getEmployeeSalary() {
        return String.format("$%,.2f", employee_salary);
    }
}
public class EmployeeMain {
    public static void main(String[] args){
        Employee employee1 = new Employee(1012, "Raj Dubey",100000);

        // Accessing initial values
        System.out.println("Employee ID: " + employee1.getEmployeeId());
        System.out.println("Employee Name: " + employee1.getEmployeeName());
        System.out.println("Salary: " + employee1.getEmployeeSalary());

        // Modifying ID and Name using setters
        employee1.setEmployeeId(1200);
        employee1.setEmployeeName("Rahul Sharma");

        System.out.println("\nUpdated Details:");
        System.out.println("Employee ID: " + employee1.getEmployeeId());
        System.out.println("Employee Name: " + employee1.getEmployeeName());
        System.out.println("Salary: " + employee1.getEmployeeSalary());
    }

    }
