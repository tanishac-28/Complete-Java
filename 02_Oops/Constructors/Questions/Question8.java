package Constructors.Questions;

// Topic: Using this Keyword to Differentiate Instance Variables and Parameters

class Student {

    String name;
    int age;
    String course;

    // Constructor parameters have the same names as instance variables
    Student(String name, int age, String course) {

        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Question8 {

    public static void main(String[] args) {

        Student student = new Student("Tanisha", 18, "BCA");

        student.displayDetails();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Course: BCA
*/
