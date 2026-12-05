// Topic: Demonstrating Anonymous Objects

class Student {

    void display() {
        System.out.println("Student object created");
    }

    void showName(String name) {
        System.out.println("Student Name: " + name);
    }
}

public class Question13 {

    public static void main(String[] args) {

        // Creating an anonymous object and calling a method.
        new Student().display();

        // Creating another anonymous object.
        new Student().showName("Rahul");

    }
}

/*
Expected Output:

Student object created
Student Name: Rahul
*/