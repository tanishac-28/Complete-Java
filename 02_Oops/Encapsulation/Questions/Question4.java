package Encapsulation.Questions;

// Topic: Data Hiding Using Private Variables

class Student {

    // Private variables cannot be accessed directly outside this class
    private String name;
    private int age;

    // Setter: Used to set the student's name
    public void setName(String name) {
        this.name = name;
    }

    // Setter: Used to set the student's age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter: Used to retrieve the student's name
    public String getName() {
        return name;
    }

    // Getter: Used to retrieve the student's age
    public int getAge() {
        return age;
    }
}

public class Question4 {

    public static void main(String[] args) {

        Student student = new Student();

        // Accessing private variables through setter methods
        student.setName("Tanisha");
        student.setAge(18);

        // Accessing private variables through getter methods
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());

        // Direct access is not allowed:
        // student.age = 20; // Compilation error
    }
}

/*
Expected Output:

Student Name: Tanisha
Student Age: 18
*/