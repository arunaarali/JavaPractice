package javapractice2026.Collections;

/*
Problem: Create Employee class and containg given below fileds
 empId,empName,gender,depName,status,salary.
  1.create the 7 objects to Employee and add all employee objects in ArrayList

  Ex: List<Employee> empList=new ArrayList();
        empList.add(new Employee(101,"Lohith","CSE","Male","active",2000);
	    empList.add(new Employee(102,"Sankar","EEE","Male","inactive",25000);
empList.add(new Employee(103,"Sankar1","EEE","Male","inactive",25000);

1.write a program to print employee details working in each department ?
2.write a program to print employees count working in each department ?
3.write a program to print active and inactive employees in the given collection ?
4.write a program to print Max/Min employee salary from given collection ?
5.write a program to print Max salary from each department ?
6.Find the How many Males and Femals from Employees?
7.what is avg salary of Male and Femal of whole department?
8.How many Males and femal from Each Department in the orgnization ?
9.Write a program display all emplyes sorting elemts based on empName ?

10.write a program print total salarys of each department?
11.write a program print total salarys of all departments?
12.write a program print avg salary of each department?
 */
public class Employee{
    int empId;
    String empName;
    String depName;
    String gender;
    String status;
    double salary;

    public Employee(int empId, String empName, String depName, String gender, String status, int salary) {
        this.empId = empId;
        this.empName = empName;
        this.depName = depName;
        this.gender = gender;
        this.status = status;
        this.salary = salary;
    }

    //getters and setters

    public int getEmpId(){
        return empId;
    }

    public void setEmpId(int empId){
        this.empId = empId;
    }

    public String getEmpName(){
        return empName;
    }

    public void setEmpName(String empName){
        this.empName = empName;
    }

    public String getDepName(){
        return depName;
    }

    public void setDepName(String depName){
        this.depName = depName;
    }

    public String getGender(){
        return gender;
    }

    public void setGender(String gender){
        this.gender = gender;
    }
    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    //toString for readable printing
    @Override
    public String toString(){
        return "Employee [empId: "+empId+ ", empName = "+empName+" , depName = "+depName+", gender = "+gender+" , status = "+status+" ,salary = "+salary+"]";
    }

}
