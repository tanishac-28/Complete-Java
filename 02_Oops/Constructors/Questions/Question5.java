package Constructors.Questions;

// Topic: Constructor Execution During Object Creation

class Student {

    String name;

    // Constructor.
    Student() {
        System.out.println("Constructor is executing...");
        name = "Tanisha";
        System.out.println("Student object initialized.");
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
    }
}

public class Question5 {

    public static void main(String[] args) {

        System.out.println("Before object creation.");

        // Constructor executes automatically during object creation.
        Student student1 = new Student();

        System.out.println("After object creation.");

        student1.displayDetails();
    }
}

/*
Expected Output:

Before object creation.
Constructor is executing...
Student object initialized.
After object creation.
Student Name: Tanisha
*/