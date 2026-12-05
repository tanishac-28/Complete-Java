package Encapsulation.Questions;

// Topic: Encapsulation Using Immutable Classes

public class Question13 {

    public static void main(String[] args) {

        Student student = new Student("Tanisha", 18, "BCA");

        // Accessing immutable object data using getter methods
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Course: " + student.getCourse());

        // Values cannot be modified after object creation
        // student.name = "Rahul"; // Compilation error
        // student.setAge(20);     // Compilation error: No setter exists
    }
}

final class Student {

    private final String name;
    private final int age;
    private final String course;

    // Constructor: Initializes all final variables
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