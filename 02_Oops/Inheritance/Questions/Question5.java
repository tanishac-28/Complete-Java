package Inheritance.Questions;

// Topic: Accessing Parent Class Variables and Methods from a Child Class

public class Question5 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Student student = new Student();

        // Accessing the inherited parent variable
        System.out.println("Name: " + student.name);

        // Accessing the inherited parent method
        student.displayDetails();

        // Calling the child class method
        student.displayCourse();
    }
}

// Parent class
class Person {

    String name = "Tanisha";

    void displayDetails() {
        System.out.println("This is the parent class method.");
    }
}

// Child class
class Student extends Person {

    void displayCourse() {
        System.out.println("Course: BCA");
    }
}

/*
Expected Output:

Name: Tanisha
This is the parent class method.
Course: BCA
*/