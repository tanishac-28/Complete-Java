// Topic: Object Class as the Parent of Every Java Class

public class Question1 {

    public static void main(String[] args) {

        Student student = new Student();

        // getClass() returns the runtime class.
        System.out.println("Class Name: " + student.getClass().getSimpleName());

        // getSuperclass() returns the immediate parent class.
        System.out.println("Parent Class: " + student.getClass().getSuperclass().getSimpleName());

    }
}

class Student {

}

/*
Expected Output:

Class Name: Student
Parent Class: Object
*/