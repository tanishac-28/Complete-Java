package Constructors.Questions;


// Topic: Constructor Execution in Inheritance

class Parent {

    // Parent class constructor
    Parent() {
        System.out.println("Parent constructor called.");
    }
}

class Child extends Parent {

    // Child class constructor
    Child() {
        System.out.println("Child constructor called.");
    }
}

public class Question14 {

    public static void main(String[] args) {

        Child child = new Child();
    }
}

/*
Expected Output:

Parent constructor called.
Child constructor called.
*/