package Inheritance.Questions;

// Topic: Multilevel Inheritance Using an Organization Management System

public class Question16 {

    public static void main(String[] args) {

        // Creating an object of Manager
        Manager manager = new Manager();

        // Calling methods from all inheritance levels
        manager.showOrganization();
        manager.showEmployee();
        manager.showManager();
    }
}

// Grandparent class
class Organization {

    void showOrganization() {
        System.out.println("Organization: Google");
    }
}

// Parent class
class Employee extends Organization {

    void showEmployee() {
        System.out.println("Employee ID: 101");
    }
}

// Child class
class Manager extends Employee {

    void showManager() {
        System.out.println("Designation: Manager");
    }
}

/*
Expected Output:

Organization: Google
Employee ID: 101
Designation: Manager
*/