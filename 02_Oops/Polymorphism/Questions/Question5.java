package Polymorphism.Questions;

// Topic: Method Overriding in Inheritance

public class Question5 {

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.calculateSalary();

        Manager manager = new Manager();

        manager.calculateSalary();

    }
}

class Employee {

    void calculateSalary() {
        System.out.println("Employee salary is calculated based on basic pay.");
    }
}

class Manager extends Employee {

    // Overriding the parent class method
    @Override
    void calculateSalary() {
        System.out.println("Manager salary includes basic pay and bonus.");
    }
}

/*
Expected Output:

Employee salary is calculated based on basic pay.
Manager salary includes basic pay and bonus.
*/