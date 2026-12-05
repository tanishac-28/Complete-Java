package Encapsulation.Questions;


// Topic: Encapsulation Using Read-Only Properties and Getter Methods

public class Question9 {

    public static void main(String[] args) {

        Student student = new Student("Tanisha", 18, "BCA");

        // Accessing private variables using getter methods
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Course: " + student.getCourse());

        // Direct modification is not allowed
        // student.name = "Rahul"; // Compilation error
    }
}

class Student {

    private String name;
    private int age;
    private String course;

    // Constructor: Initializes private variables
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getter: Used to retrieve the student name
    public String getName() {
        return name;
    }

    // Getter: Used to retrieve the student age
    public int getAge() {
        return age;
    }

    // Getter: Used to retrieve the student course
    public String getCourse() {
        return course;
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Course: BCA
*/