package Constructors.Questions;

// Topic: Parameterized Constructor

class Student {

    String name;
    int age;
    String course;

    // Parameterized constructor.
    Student(String studentName, int studentAge, String studentCourse) {
        name = studentName;
        age = studentAge;
        course = studentCourse;
    }

    // Method to display student details.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Question3 {

    public static void main(String[] args) {

        // Creating an object and passing values to the constructor.
        Student student1 = new Student("Tanisha", 18, "BCA");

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