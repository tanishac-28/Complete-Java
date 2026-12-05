// Topic: Demonstrating Natural Ordering and Custom Ordering

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student implements Comparable<Student> {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Natural ordering: Sort students by ID.
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }
}

public class Question16 {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(103, "Rahul"));
        students.add(new Student(101, "Aman"));
        students.add(new Student(102, "Priya"));

        // Natural ordering using Comparable.
        Collections.sort(students);

        System.out.println("Natural Ordering (By ID):");

        for (Student student : students) {
            System.out.println(student.id + " " + student.name);
        }

        // Custom ordering using Comparator.
        Collections.sort(students, new Comparator<Student>() {

            @Override
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
        });

        System.out.println("\nCustom Ordering (By Name):");

        for (Student student : students) {
            System.out.println(student.id + " " + student.name);
        }

    }
}

/*
Expected Output:

Natural Ordering (By ID):
101 Aman
102 Priya
103 Rahul

Custom Ordering (By Name):
101 Aman
102 Priya
103 Rahul
*/