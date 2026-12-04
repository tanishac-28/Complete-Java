package Constructors.Questions;


// Topic: Private Constructor

class Student {

    String name;

    // Private constructor
    private Student() {
        name = "Tanisha";
        System.out.println("Private constructor called.");
    }

    // Static factory method to create an object
    static Student createStudent() {
        return new Student();
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Student Name: " + name);
    }
}

public class Question13 {

    public static void main(String[] args) {

        // Object created using the static factory method
        Student student = Student.createStudent();

        student.displayDetails();
    }
}

/*
Expected Output:

Private constructor called.
Student Name: Tanisha
*/