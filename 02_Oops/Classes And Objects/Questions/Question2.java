class Student {

    String name;
    int age;
    String course;

    // Method to display student details.
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }

    // Method to display student activity.
    void study() {
        System.out.println(name + " is studying Java.");
    }
}

public class Question2 {

    public static void main(String[] args) {

        // Creating an object of Student class.
        Student student1 = new Student();

        // Assigning values to instance variables.
        student1.name = "Tanisha";
        student1.age = 18;
        student1.course = "BCA";

        // Calling instance methods.
        student1.displayDetails();
        student1.study();
    }
}

/*
Expected Output:

Student Name: Tanisha
Age: 18
Course: BCA
Tanisha is studying Java.
*/