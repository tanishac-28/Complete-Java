package Interfaces.Questions;

// Topic: Marker Interface

public class Question14 {

    public static void main(String[] args) {

        Student student = new Student();

        if (student instanceof Serializable) {
            System.out.println("Student is marked as Serializable.");
        }

    }
}

// Marker Interface: An interface with no methods or fields.
interface Serializable {

}

class Student implements Serializable {

}

/*
Expected Output:

Student is marked as Serializable.
*/