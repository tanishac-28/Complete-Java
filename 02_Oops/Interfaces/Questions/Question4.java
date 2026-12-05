package Interfaces.Questions;

// Topic: Variables in an Interface

public class Question4 {

    public static void main(String[] args) {

        System.out.println("College Name: " + College.COLLEGE_NAME);

        Student student = new Student();
        student.display();

    }
}

interface College {

    // Interface variables are public, static, and final by default.
    String COLLEGE_NAME = "ABC College";

}

class Student implements College {

    public void display() {

        System.out.println("Student belongs to " + COLLEGE_NAME);

    }

}

/*
Expected Output:

College Name: ABC College
Student belongs to ABC College
*/