package Inheritance.Questions;

// Topic: Upcasting and Downcasting in Inheritance

public class Question12 {

    public static void main(String[] args) {

        // Upcasting: Parent reference pointing to Child object
        Parent parent = new Child();

        parent.displayParent();

        // Downcasting: Converting Parent reference back to Child reference
        Child child = (Child) parent;

        // Accessing the child class method
        child.displayChild();
    }
}

// Parent class
class Parent {

    void displayParent() {
        System.out.println("Parent class method.");
    }
}

// Child class
class Child extends Parent {

    void displayChild() {
        System.out.println("Child class method.");
    }
}

/*
Expected Output:

Parent class method.
Child class method.
*/