package Inheritance.Questions;

// Topic: Calling Parent Class Methods Using super Keyword

public class Question8 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();

        child.display();
    }
}

// Parent class
class Parent {

    void show() {
        System.out.println("This is the Parent class method.");
    }
}

// Child class
class Child extends Parent {

    void show() {
        System.out.println("This is the Child class method.");
    }

    void display() {

        // Calling the child class method
        show();

        // Calling the parent class method using super
        super.show();
    }
}

/*
Expected Output:

This is the Child class method.
This is the Parent class method.
*/