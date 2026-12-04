// Topic: Difference Between Instance Members and Static Members

class Student {

    // Instance variables: Each object has its own copy.
    String name;
    int age;

    // Static variable: Shared by all objects.
    static String college = "Acropolis Institute";

    // Instance method.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
        System.out.println();
    }

    // Static method.
    static void displayCollege() {
        System.out.println("College: " + college);
    }
}

public class Question8 {

    public static void main(String[] args) {

        // Creating first Student object.
        Student student1 = new Student();
        student1.name = "Tanisha";
        student1.age = 18;

        // Creating second Student object.
        Student student2 = new Student();
        student2.name = "Rahul";
        student2.age = 20;

        // Accessing instance members through objects.
        student1.displayDetails();
        student2.displayDetails();

        // Accessing static member using class name.
        Student.displayCollege();
    }
}

/*
Expected Output:

Name: Tanisha
Age: 18
College: Acropolis Institute

Name: Rahul
Age: 20
College: Acropolis Institute

College: Acropolis Institute
*/