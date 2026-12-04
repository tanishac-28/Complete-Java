class Employee {

    int employeeId;
    String name;
    String department;
    double salary;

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

        // Creating an object of Employee class.
        Employee employee1 = new Employee();

        // Assigning values to instance variables.
        employee1.employeeId = 101;
        employee1.name = "Tanisha";
        employee1.department = "Software Development";
        employee1.salary = 50000.0;

        // Calling the display method.
        employee1.displayDetails();
    }
}

/*
Expected Output:

Employee ID: 101
Name: Tanisha
Department: Software Development
Salary: 50000.0
*/