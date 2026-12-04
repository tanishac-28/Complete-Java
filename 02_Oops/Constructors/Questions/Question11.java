package Constructors.Questions;

// Topic: Execution Order of Constructors

class Student {

    String name;

    // Constructor
    Student() {
        System.out.println("Constructor 1: Student object created.");
        name = "Tanisha";
    }

    // Method
    void displayDetails() {
        System.out.println("Student Name: " + name);
    }
}

class College {

    // Constructor
    College() {
        System.out.println("Constructor 2: College object created.");
    }
}

public class Question11 {

    public static void main(String[] args) {

        System.out.println("Program started.");

        Student student = new Student();

        College college = new College();

        System.out.println("Both objects created.");

        student.displayDetails();

        System.out.println("Program ended.");
    }
}

/*
Expected Output:

Program started.
Constructor 1: Student object created.
Constructor 2: College object created.
Both objects created.
Student Name: Tanisha
Program ended.
*/