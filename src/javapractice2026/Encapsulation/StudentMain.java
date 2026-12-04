package javapractice2026.Encapsulation;

import java.util.ArrayList;
import java.util.List;

/*
7. Write a Java program to create a class called Student with private instance variables student_id, student_name, and grades.
Provide public getter and setter methods to access and modify the student_id and student_name variables.
However, provide a method called addGrade() that allows adding a grade to the grades variable while performing additional validation.

 */
class Student{
    // Private instance variables
    private int student_id;
    private String student_name;
    private List<Double> grades;

    // Constructor
    public Student(int student_id, String student_name) {
        this.student_id = student_id;
        this.student_name = student_name;
        this.grades = new ArrayList<>();
    }

    // Getter and Setter for student_id
    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    // Getter and Setter for student_name
    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    // Getter for grades (returns a copy to preserve encapsulation)
    public List<Double> getGrades() {
        return new ArrayList<>(grades);
    }

    // Method to add a grade with validation (0.0 to 100.0)
    public void addGrade(double grade) {
        if (grade >= 0.0 && grade <= 100.0) {
            grades.add(grade);
            System.out.println("Added grade: " + grade);
        } else {
            System.out.println("Invalid grade (" + grade + "). Grade must be between 0.0 and 100.0.");
        }
    }

}
public class StudentMain {
    // Main method to test the Student class
    public static void main(String[] args) {
        Student student = new Student(101, "Alice Johnson");

        // Using setters and getters
        student.setStudentName("Alice M. Johnson");
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());

        // Testing addGrade with valid and invalid inputs
        student.addGrade(88.5);
        student.addGrade(94.0);
        student.addGrade(105.0); // Invalid
        student.addGrade(-5.0);  // Invalid

        // Displaying stored grades
        System.out.println("Final Grades: " + student.getGrades());
    }
}
