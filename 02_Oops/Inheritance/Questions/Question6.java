package Inheritance.Questions;


// Topic: Constructor Execution in Inheritance

public class Question6 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();
    }
}

// Parent class
class Parent {

    Parent() {
        System.out.println("Parent constructor is executed.");
    }
}

// Child class
class Child extends Parent {

    Child() {
        System.out.println("Child constructor is executed.");
    }
}

/*
Expected Output:

Parent constructor is executed.
Child constructor is executed.
*/