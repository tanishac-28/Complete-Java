// Topic: Demonstrating the getClass() Method

public class Question6 {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println("Class Name: " + student.getClass().getName());

        System.out.println("Simple Class Name: " + student.getClass().getSimpleName());

        System.out.println("Parent Class: " +
                student.getClass().getSuperclass().getSimpleName());

    }
}

class Student {

}

/*
Expected Output:

Class Name: Student
Simple Class Name: Student
Parent Class: Object
*/