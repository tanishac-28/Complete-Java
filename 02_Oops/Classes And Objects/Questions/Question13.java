// Topic: Object State Changes

class Employee {

    String name;
    String department;
    double salary;

    // Method to display employee details.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

public class Question13 {

    public static void main(String[] args) {

        // Creating an Employee object.
        Employee employee1 = new Employee();

        // Initializing object state.
        employee1.name = "Tanisha";
        employee1.department = "Development";
        employee1.salary = 30000.0;

        System.out.println("Initial Object State:");

        employee1.displayDetails();

        // Changing the object's state.
        employee1.department = "Backend Development";
        employee1.salary = 50000.0;

        System.out.println();

        System.out.println("Updated Object State:");

        employee1.displayDetails();
    }
}

/*
Expected Output:

Initial Object State:
Name: Tanisha
Department: Development
Salary: 30000.0

Updated Object State:
Name: Tanisha
Department: Backend Development
Salary: 50000.0
*/