package Constructors.Questions;


// Topic: Calling Parent Class Constructor Using super()

class Parent {

    String name;

    // Parent class constructor
    Parent(String name) {
        this.name = name;
        System.out.println("Parent constructor called.");
        System.out.println("Parent Name: " + name);
    }
}

class Child extends Parent {

    int age;

    // Child class constructor
    Child(String name, int age) {

        // Calling parent class constructor
        super(name);

        this.age = age;

        System.out.println("Child constructor called.");
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Question15 {

    public static void main(String[] args) {

        Child child = new Child("Tanisha", 18);

        System.out.println();

        child.displayDetails();
    }
}

/*
Expected Output:

Parent constructor called.
Parent Name: Tanisha
Child constructor called.

Name: Tanisha
Age: 18
*/