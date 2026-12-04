package Constructors.Questions;

// Topic: Parameterized Constructor

class Employee {

    int employeeId;
    String name;
    String department;
    double salary;

    // Parameterized constructor.
    Employee(int id, String employeeName, String employeeDepartment, double employeeSalary) {
        employeeId = id;
        name = employeeName;
        department = employeeDepartment;
        salary = employeeSalary;
    }

    // Method to display employee details.
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

public class Question4 {

    public static void main(String[] args) {

        // Creating an Employee object using a parameterized constructor.
        Employee employee1 = new Employee(101, "Tanisha", "Development", 50000.0);

        // Displaying employee details.
        employee1.displayDetails();
    }
}

/*
Expected Output:

Employee ID: 101
Name: Tanisha
Department: Development
Salary: 50000.0
*/