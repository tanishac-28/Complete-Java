package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using Comparable based on marks in descending order.

import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {

        return Integer.compare(other.marks, this.marks);
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class ComparableDescendingSorting {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 60));
        students.add(new Student("Neha", 85));

        Collections.sort(students);

        System.out.println("Students sorted by marks in descending order:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Students sorted by marks in descending order:
Priya - 90
Neha - 85
Rahul - 75
Aman - 60

Important Notes:
1. Comparable defines natural ordering.
2. Reversing the arguments reverses the sorting order.
3. Collections.sort() calls compareTo() internally.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/