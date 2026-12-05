package Encapsulation.Questions;


// Topic: Encapsulation Using Controlled Access to Sensitive Employee Salary Information

public class Question14 {

    public static void main(String[] args) {

        Employee employee = new Employee("Tanisha", 50000);

        // Accessing employee details
        System.out.println("Employee Name: " + employee.getName());

        // Displaying salary through a controlled method
        employee.displaySalary("admin");

        // Attempting access without authorization
        employee.displaySalary("employee");
    }
}

class Employee {

    private String name;
    private double salary;

    // Constructor: Initializes employee details
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getter: Used to retrieve the employee name
    public String getName() {
        return name;
    }

    // Controlled access: Displays salary only for authorized users
    public void displaySalary(String role) {

        if (role.equals("admin")) {
            System.out.println("Employee Salary: " + salary);
        } else {
            System.out.println("Access Denied. You are not authorized.");
        }
    }
}

/*
Expected Output:

Employee Name: Tanisha
Employee Salary: 50000.0
Access Denied. You are not authorized.
*/