package Topics;

// Topic: Exception Handling in Method Overriding
// Question 10:
// Write a Java program to demonstrate exception handling
// rules when a child class overrides a parent class method.
//
// Requirements:
// 1. Create a parent class named Parent.
// 2. Define display() with IOException using throws.
// 3. Create a Child class extending Parent.
// 4. Override the display() method.
// 5. Declare a narrower checked exception: FileNotFoundException.
// 6. Handle the exception in main() using try-catch.
// 7. Display a message from the overridden method.

import java.io.IOException;
import java.io.FileNotFoundException;

class Parent {

    void display() throws IOException {
        System.out.println("Parent class display() method.");
    }
}

class Child extends Parent {

    @Override
    void display() throws FileNotFoundException {
        System.out.println("Child class display() method executed.");
    }
}

public class Question10 {

    public static void main(String[] args) {

        Child obj = new Child();

        try {
            obj.display();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}

/*
Expected Output:
Child class display() method executed.
*/