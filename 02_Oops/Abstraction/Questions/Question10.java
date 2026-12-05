package Abstraction.Questions;

// Topic: Abstraction Using an Abstract Employee Class

public class Question10 {

    public static void main(String[] args) {

        Employee fullTime = new FullTimeEmployee();
        Employee partTime = new PartTimeEmployee();

        System.out.println("Full-Time Employee Salary: " + fullTime.calculateSalary());

        System.out.println("Part-Time Employee Salary: " + partTime.calculateSalary());

    }
}

abstract class Employee {

    abstract double calculateSalary();

}

class FullTimeEmployee extends Employee {

    @Override
    double calculateSalary() {
        return 50000;
    }
}

class PartTimeEmployee extends Employee {

    @Override
    double calculateSalary() {
        return 20000;
    }
}

/*
Expected Output:

Full-Time Employee Salary: 50000.0
Part-Time Employee Salary: 20000.0
*/