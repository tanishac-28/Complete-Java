package Encapsulation.Questions;


// Topic: Data Validation Using Setter Methods

class Student {

    private int age;

    // Setter: Sets age only if the value is valid
    public void setAge(int age) {

        if (age >= 18 && age <= 100) {
            this.age = age;
            System.out.println("Age updated successfully.");
        } else {
            System.out.println("Invalid age. Age must be between 18 and 100.");
        }
    }

    // Getter: Retrieves the student's age
    public int getAge() {
        return age;
    }
}

public class Question6 {

    public static void main(String[] args) {

        Student student = new Student();

        // Setting a valid age
        student.setAge(20);

        System.out.println("Student Age: " + student.getAge());

        System.out.println();

        // Trying to set an invalid age
        student.setAge(15);

        System.out.println("Student Age: " + student.getAge());
    }
}

/*
Expected Output:

Age updated successfully.
Student Age: 20

Invalid age. Age must be between 18 and 100.
Student Age: 20
*/