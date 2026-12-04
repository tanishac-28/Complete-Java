package Constructors.Questions;

// Topic: Constructor Chaining Using this()

class Student {

    String name;
    int age;
    String course;

    // No-argument constructor
    Student() {
        this("Tanisha");
        System.out.println("No-argument constructor called.");
    }

    // One-parameter constructor
    Student(String name) {
        this(name, 18);
        System.out.println("One-parameter constructor called.");
    }

    // Two-parameter constructor
    Student(String name, int age) {
        this(name, age, "BCA");
        System.out.println("Two-parameter constructor called.");
    }

    // Three-parameter constructor
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
        System.out.println("Three-parameter constructor called.");
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Question9 {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println();

        student.displayDetails();
    }
}

/*
Expected Output:

Three-parameter constructor called.
Two-parameter constructor called.
One-parameter constructor called.
No-argument constructor called.

Name: Tanisha
Age: 18
Course: BCA
*/