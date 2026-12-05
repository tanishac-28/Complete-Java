package Encapsulation.Questions.Question16;

import Encapsulation.Questions.Question16.models.Student;

// Topic: Accessing Encapsulated Data Across Packages

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        // Setting private variables using public setter methods
        student.setName("Tanisha");
        student.setAge(18);

        // Accessing private variables using public getter methods
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());
    }
}

/*
Expected Output:

Student Name: Tanisha
Student Age: 18
*/