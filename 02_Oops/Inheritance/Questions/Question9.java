package Inheritance.Questions;

// Topic: Constructor Chaining Using super()

public class Question9 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();
    }
}

// Parent class
class Parent {

    Parent() {
        System.out.println("Parent constructor executed.");
    }
}

// Child class
class Child extends Parent {

    Child() {

        // Explicitly calling the parent constructor
        super();

        System.out.println("Child constructor executed.");
    }
}

/*
Expected Output:

Parent constructor executed.
Child constructor executed.
*/