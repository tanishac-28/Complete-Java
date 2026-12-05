// Topic: Comparing Objects Using the Comparable Interface

class Student implements Comparable<Student> {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Defining natural ordering based on student IDs.
    @Override
    public int compareTo(Student other) {
        return this.id - other.id;
    }
}

public class Question14 {

    public static void main(String[] args) {

        Student s1 = new Student(103, "Rahul");
        Student s2 = new Student(101, "Aman");

        int result = s1.compareTo(s2);

        if (result < 0) {
            System.out.println("Rahul comes before Aman");
        } else if (result > 0) {
            System.out.println("Rahul comes after Aman");
        } else {
            System.out.println("Both students have the same ID");
        }

    }
}

/*
Expected Output:

Rahul comes after Aman
*/