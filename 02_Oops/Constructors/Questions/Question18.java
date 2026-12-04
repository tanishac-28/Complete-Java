package Constructors.Questions;


// Topic: Default Constructor Provided by the Compiler

class Student {

    String name;
    int age;

    // No constructor is explicitly defined

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Question18 {

    public static void main(String[] args) {

        // Compiler-provided default constructor is called
        Student student = new Student();

        student.displayDetails();
    }
}

/*
Expected Output:

Name: null
Age: 0
*/