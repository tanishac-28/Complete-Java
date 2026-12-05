// Topic: Demonstrating the hashCode() Method

public class Question7 {

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(102);

        System.out.println("Student 1 Hash Code: " + s1.hashCode());
        System.out.println("Student 2 Hash Code: " + s2.hashCode());

    }
}

class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    // Overriding hashCode() to generate a hash code using student ID.
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

}

/*
Expected Output:

Student 1 Hash Code: 101
Student 2 Hash Code: 102
*/