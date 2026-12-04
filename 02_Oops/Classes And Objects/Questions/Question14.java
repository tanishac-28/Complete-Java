// Topic: Default Values of Instance Variables

class Student {

    // Instance variables without explicit initialization.
    String name;
    int age;
    double percentage;
    boolean isPassed;
    char grade;

    // Method to display default values.
    void displayDefaultValues() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Passed: " + isPassed);
        System.out.println("Grade: " + grade);
    }
}

public class Question14 {

    public static void main(String[] args) {

        // Creating a Student object.
        Student student1 = new Student();

        // Displaying default values assigned by Java.
        student1.displayDefaultValues();
    }
}

/*
Expected Output:

Name: null
Age: 0
Percentage: 0.0
Passed: false
Grade: 

*/