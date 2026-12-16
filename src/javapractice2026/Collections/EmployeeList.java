package javapractice2026.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeList {
    public static void main(String[] args){
        List<Employee> empList = new ArrayList<>(7);
        empList.add(new Employee(101,"Lohith","CSE","Male","active",2000));
        empList.add(new Employee(102,"Sankar","EEE","Male","inactive",25000));
        empList.add(new Employee(103,"Sankar1","EEE","Male","inactive",25000));
        empList.add(new Employee(104, "Ananya", "IT", "Female", "active", 45000));
        empList.add(new Employee(105, "Priya", "ECE", "Female", "active", 32000));
        empList.add(new Employee(106, "Vikram", "MECH", "Male", "active", 28000));
        empList.add(new Employee(107, "Divya", "CSE", "Female", "inactive", 50000));

        //print all employees
        for(Employee employee:empList) {
            System.out.println(employee);
        }

        // 1. Print employee details working in each department
        System.out.println("--- 1. Employees in Each Department ---");
        Map<String, List<Employee>> empByDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepName));
        empByDept.forEach((dept, list) -> {
            System.out.println(dept + ":");
            list.forEach(e -> System.out.println("  " + e));
        });

    }
}
