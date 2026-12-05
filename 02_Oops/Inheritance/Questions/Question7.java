package Inheritance.Questions;

// Topic: Accessing Parent Class Variables Using super Keyword

public class Question7 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();

        // Calling the child class method
        child.display();
    }
}

// Parent class
class Parent {

    String message = "This variable belongs to the Parent class.";
}

// Child class
class Child extends Parent {

    String message = "This variable belongs to the Child class.";

    void display() {

        // Accessing the child class variable
        System.out.println(message);

        // Accessing the parent class variable using super
        System.out.println(super.message);
    }
}

/*
Expected Output:

This variable belongs to the Child class.
This variable belongs to the Parent class.
*/