package Constructors.Questions;

// Topic: User-Defined Copy Constructor

class Student {

    String name;
    int age;
    String course;

    // Parameterized constructor
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Copy constructor
    Student(Student student) {
        this.name = student.name;
        this.age = student.age;
        this.course = student.course;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }
}

public class Question10 {

    public static void main(String[] args) {

        // Creating the original object
        Student student1 = new Student("Tanisha", 18, "BCA");

        // Creating a copy of the original object
        Student student2 = new Student(student1);

        System.out.println("Original Student:");
        student1.displayDetails();

        System.out.println("Copied Student:");
        student2.displayDetails();
    }
}

/*
Expected Output:

Original Student:
Name: Tanisha
Age: 18
Course: BCA

Copied Student:
Name: Tanisha
Age: 18
Course: BCA
*/