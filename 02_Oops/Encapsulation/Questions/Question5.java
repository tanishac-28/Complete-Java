package Encapsulation.Questions;


// Topic: Encapsulation Using Getter Methods Only (Read-Only Property)

class Student {

    private String name;
    private int age;
    private String course;

    // Constructor: Used to initialize private variables
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getter: Used to retrieve the student's name
    public String getName() {
        return name;
    }

    // Getter: Used to retrieve the student's age
    public int getAge() {
        return age;
    }

    // Getter: Used to retrieve the student's course
    public String getCourse() {
        return course;
    }
}

public class Question5 {

    public static void main(String[] args) {

        Student student = new Student("Tanisha", 18, "BCA");

        // Retrieving values using getter methods
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Course: " + student.getCourse());
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
Course: BCA
*/