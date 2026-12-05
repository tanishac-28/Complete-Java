package Inheritance.Questions;

// Topic: Basic Inheritance Using Parent and Child Classes

public class Question1 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();

        // Calling the inherited parent class method
        child.displayParent();

        // Calling the child class method
        child.displayChild();
    }
}

// Parent class
class Parent {

    void displayParent() {
        System.out.println("This is the Parent class.");
    }
}

// Child class inheriting Parent
class Child extends Parent {

    void displayChild() {
        System.out.println("This is the Child class.");
    }
}

/*
Expected Output:

This is the Parent class.
This is the Child class.
*/