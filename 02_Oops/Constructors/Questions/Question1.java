package Constructors.Questions;

// Topic: Default Constructor

class Student {

    // Default constructor provided explicitly.
    Student() {
        System.out.println("Student object created successfully.");
    }
}

public class Question1 {

    public static void main(String[] args) {

        // Creating an object.
        Student student1 = new Student();
    }
}

/*
Expected Output:

Student object created successfully.
*/