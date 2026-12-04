class Student {

    String name;

    // Static variable: Shared by all objects of the class.
    static String college = "Acropolis Institute";

    Student(String name) {
        this.name = name;
    }

    // Instance method.
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("College: " + college);
    }

    // Static method.
    static void displayCollege() {
        System.out.println("College: " + college);
    }
}

public class Question7 {

    public static void main(String[] args) {

        // Creating two Student objects.
        Student student1 = new Student("Tanisha");
        Student student2 = new Student("Rahul");

        // Calling instance methods.
        student1.displayDetails();

        System.out.println();

        student2.displayDetails();

        System.out.println();

        // Calling static method using class name.
        Student.displayCollege();
    }
}

/*
Expected Output:

Name: Tanisha
College: Acropolis Institute

Name: Rahul
College: Acropolis Institute

College: Acropolis Institute
*/