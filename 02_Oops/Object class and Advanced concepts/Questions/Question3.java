// Topic: Overriding the toString() Method

public class Question3 {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student);

    }
}

class Student {

    int id = 101;
    String name = "Rahul";

    // Overriding toString() to return meaningful object information.
    @Override
    public String toString() {

        return "Student ID: " + id + ", Name: " + name;

    }

}

/*
Expected Output:

Student ID: 101, Name: Rahul
*/