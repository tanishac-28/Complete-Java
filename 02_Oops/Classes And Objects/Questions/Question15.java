// Topic: Object Initialization Using References

class Student {

    String name;
    int age;
    String course;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Question15 {

    public static void main(String[] args) {

        // Creating a Student object.
        Student student1 = new Student();

        // Creating another reference to the same object.
        Student student2 = student1;

        // Initializing object variables using the second reference.
        student2.name = "Tanisha";
        student2.age = 18;
        student2.course = "BCA";

        // Displaying details using the first reference.
        System.out.println("Accessing through student1:");
        student1.displayDetails();

        System.out.println();

        // Displaying details using the second reference.
        System.out.println("Accessing through student2:");
        student2.displayDetails();
    }
}

/*
Expected Output:

Accessing through student1:
Name: Tanisha
Age: 18
Course: BCA

Accessing through student2:
Name: Tanisha
Age: 18
Course: BCA
*/