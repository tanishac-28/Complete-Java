// Topic: Demonstrating Object References and Reference Sharing

class Student {

    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Student Name: " + name);
    }
}

public class Question17 {

    public static void main(String[] args) {

        // Creating an object and storing its reference.
        Student s1 = new Student("Rahul");

        // Sharing the same object through another reference.
        Student s2 = s1;

        System.out.println("Before Modification:");

        s1.display();
        s2.display();

        // Modifying the object using the second reference.
        s2.name = "Aman";

        System.out.println("\nAfter Modification:");

        s1.display();
        s2.display();

        // Checking whether both references point to the same object.
        System.out.println("\nAre both references pointing to the same object? "
                + (s1 == s2));

    }
}

/*
Expected Output:

Before Modification:
Student Name: Rahul
Student Name: Rahul

After Modification:
Student Name: Aman
Student Name: Aman

Are both references pointing to the same object? true
*/