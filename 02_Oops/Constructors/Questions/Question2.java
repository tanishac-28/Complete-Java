package Constructors.Questions;

// Topic: No-Argument Constructor

class Student {

    String name;
    int age;
    String course;

    // No-argument constructor.
    Student() {
        name = "Tanisha";
        age = 18;
        course = "BCA";
    }

    // Method to display student details.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Question2 {

    public static void main(String[] args) {

        // Creating an object.
        Student student1 = new Student();

        // Calling the display method.
        student1.displayDetails();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Course: BCA
*/