package Constructors.Questions;

// Topic: Constructor Overloading

class Student {

    String name;
    int age;
    String course;

    // Constructor with no parameters.
    Student() {
        name = "Unknown";
        age = 0;
        course = "Not Assigned";
    }

    // Constructor with one parameter.
    Student(String studentName) {
        name = studentName;
        age = 18;
        course = "BCA";
    }

    // Constructor with three parameters.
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
        System.out.println();
    }
}

public class Question6 {

    public static void main(String[] args) {

        // Calling the no-argument constructor.
        Student student1 = new Student();

        // Calling the one-parameter constructor.
        Student student2 = new Student("Tanisha");

        // Calling the three-parameter constructor.
        Student student3 = new Student("Rahul", 20, "B.Tech");

        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}

/*
Expected Output:

Name: Unknown
Age: 0
Course: Not Assigned

Name: Tanisha
Age: 18
Course: BCA

Name: Rahul
Age: 20
Course: B.Tech
*/
