package Encapsulation.Questions;

public class Question8 {

    public static void main(String[] args) {

        Employee employee = new Employee();

        // Setting a valid salary
        employee.setSalary(50000);

        System.out.println("Employee Salary: " + employee.getSalary());

        // Attempting to set a negative salary
        employee.setSalary(-10000);

        // Checking whether the salary was updated
        System.out.println("Employee Salary: " + employee.getSalary());
    }
}

class Employee {

    private double salary;

    // Setter: Used to set or modify salary with validation
    public void setSalary(double salary) {

        if (salary >= 0) {
            this.salary = salary;
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Invalid salary. Salary cannot be negative.");
        }
    }

    // Getter: Used to retrieve the current salary
    public double getSalary() {
        return salary;
    }
}

/*
Expected Output:

Salary updated successfully.
Employee Salary: 50000.0
Invalid salary. Salary cannot be negative.
Employee Salary: 50000.0
*/