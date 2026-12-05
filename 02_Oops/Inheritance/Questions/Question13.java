package Inheritance.Questions;

// Topic: Checking Object Type Using instanceof Operator

public class Question13 {

    public static void main(String[] args) {

        // Creating a Child class object
        Child child = new Child();

        // Checking whether the object belongs to Child
        System.out.println(child instanceof Child);

        // Checking whether the object belongs to Parent
        System.out.println(child instanceof Parent);

        // Checking whether the object belongs to Object
        System.out.println(child instanceof Object);
    }
}

// Parent class
class Parent {
}

// Child class inheriting Parent
class Child extends Parent {
}

/*
Expected Output:

true
true
true
*/