// Topic: Anonymous Object Creation

class Student {

    String name;

    void displayDetails() {
        System.out.println("Student Name: " + name);
    }
}

public class Question10 {

    public static void main(String[] args) {

        // Creating and using an anonymous object.
        new Student().displayDetails();

        // Assigning a value using an anonymous object is not possible
        // through a separate reference.
        System.out.println("Anonymous object created successfully.");
    }
}

/*
Expected Output:

Student Name: null
Anonymous object created successfully.
*/