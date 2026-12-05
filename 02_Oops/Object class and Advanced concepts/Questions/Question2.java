// Topic: Demonstrating the toString() Method

public class Question2 {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.toString());

    }
}

class Student {

    int id = 101;
    String name = "Rahul";

}

/*
Expected Output:

Student@<hexadecimal-hash>
*/