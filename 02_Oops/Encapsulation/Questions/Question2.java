package Encapsulation.Questions;

// Topic: Encapsulation Using Getters and Setters in Employee Class

class Employee {

    // Private instance variables
    private int employeeId;
    private String name;
    private String department;
    private double salary;

    // Setter: Used to set or modify employee ID
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // Setter: Used to set or modify employee name
    public void setName(String name) {
        this.name = name;
    }

    // Setter: Used to set or modify employee department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Setter: Used to set or modify employee salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter: Used to retrieve employee ID
    public int getEmployeeId() {
        return employeeId;
    }

    // Getter: Used to retrieve employee name
    public String getName() {
        return name;
    }

    // Getter: Used to retrieve employee department
    public String getDepartment() {
        return department;
    }

    // Getter: Used to retrieve employee salary
    public double getSalary() {
        return salary;
    }
}

public class Question2 {

    public static void main(String[] args) {

        Employee employee = new Employee();

        // Setting employee details using setter methods
        employee.setEmployeeId(101);
        employee.setName("Tanisha");
        employee.setDepartment("Development");
        employee.setSalary(50000.0);

        
        // Retrieving employee details using getter methods
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Department: " + employee.getDepartment());
        System.out.println("Salary: " + employee.getSalary());
    }
}

/*
Expected Output:

Employee ID: 101
Name: Tanisha
Department: Development
Salary: 50000.0
*/