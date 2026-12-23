package Topics.Comparable_And_Comparator;

// Topic: Comparable and Comparator

// Question: Sort Student objects using Comparable based on marks in ascending order.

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

        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class ComparableNaturalSorting {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 75));
        students.add(new Student("Priya", 90));
        students.add(new Student("Aman", 60));
        students.add(new Student("Neha", 85));

        Collections.sort(students);

        System.out.println("Students sorted by marks:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Expected Output:

Students sorted by marks:
Aman - 60
Rahul - 75
Neha - 85
Priya - 90

Important Notes:
1. Student implements Comparable<Student>.
2. compareTo() defines natural ordering.
3. Collections.sort() uses compareTo().
4. Integer.compare() avoids subtraction overflow.

Time Complexity: O(n log n)
Space Complexity: O(n) auxiliary space (sorting implementation dependent).
*/